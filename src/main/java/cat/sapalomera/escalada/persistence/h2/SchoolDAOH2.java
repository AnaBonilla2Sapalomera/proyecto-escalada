package cat.sapalomera.escalada.persistence.h2;

import cat.sapalomera.escalada.model.entity.School;
import cat.sapalomera.escalada.model.entity.SchoolRestrictionResult;
import cat.sapalomera.escalada.persistence.dao.SchoolDAO;
import org.jdbi.v3.core.Jdbi;

import java.util.List;
import java.util.Optional;

public class SchoolDAOH2 implements SchoolDAO {
    private final Jdbi jdbi;

    public SchoolDAOH2(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    @Override
    public Long save(School school) {
        return jdbi.withHandle(handle -> handle.createUpdate("""
                    insert into SCHOOLS (
                        NAME,
                        LOCATION,
                        ACCESS_INSTRUCTIONS,
                        POPULARITY
                    )
                    values (
                        :name,
                        :location,
                        :accessInstructions,
                        :popularity
                    )
                """)
                .bindBean(school)
                .executeAndReturnGeneratedKeys()
                .mapTo(Long.class)
                .one());
    }

    @Override
    public void update(School school) {
        jdbi.useHandle(handle -> handle.createUpdate("""
                    update SCHOOLS
                    set
                        NAME = :name,
                        LOCATION = :location,
                        ACCESS_INSTRUCTIONS = :accessInstructions,
                        POPULARITY = :popularity
                    where ID = :id
                """)
                .bindBean(school)
                .execute());
    }

    @Override
    public void delete(School school) {
        jdbi.useHandle(handle -> handle.createUpdate("""
                    delete from SCHOOLS
                    where ID = :id
                """)
                .bind("id", school.getId())
                .execute());
    }

    @Override
    public Optional<School> findById(Long id) {
        return jdbi.withHandle(handle -> handle.createQuery("""
                    select *
                    from SCHOOLS
                    where ID = :id
                """)
                .bind("id", id)
                .mapToBean(School.class)
                .findOne());
    }

    @Override
    public List<School> findAll() {
        return jdbi.withHandle(handle -> handle.createQuery("""
                    select *
                    from SCHOOLS
                """)
                .mapToBean(School.class)
                .list());
    }

    @Override
    public List<SchoolRestrictionResult> findAllWithActiveRestrictions() {
        return jdbi.withHandle(handle -> handle.createQuery("""
                    select s.NAME as schoolName,
                           res.DESCRIPTION as restrictionDescription,
                           res.START_DATE as startDate, res.END_DATE as endDate
                    from SCHOOLS s
                    join SECTORS sec on sec.SCHOOL_ID = s.ID
                    left join RESTRICTIONS res on res.SECTOR_ID = sec.ID
                    where CURRENT_DATE between res.START_DATE and res.END_DATE
                    union
                    select s.NAME as schoolName,
                           res.DESCRIPTION as restrictionDescription,
                           res.START_DATE as startDate, res.END_DATE as endDate
                    from SCHOOLS s
                    join SECTORS sec on sec.SCHOOL_ID = s.ID
                    join ROUTES r on r.SECTOR_ID = sec.ID
                    join RESTRICTIONS res on res.ROUTE_ID = r.ID
                    where CURRENT_DATE between res.START_DATE and res.END_DATE
                """)
                .mapToBean(SchoolRestrictionResult.class)
                .list());
    }

    @Override
    public List<School> search(String query) {
        return jdbi.withHandle(handle -> handle.createQuery("""
                    select *
                    from SCHOOLS
                    where NAME LIKE :query
                       or LOCATION LIKE :query
                """)
                .bind("query", "%" + query + "%")
                .mapToBean(School.class)
                .list());
    }
}
