package cat.sapalomera.escalada.persistence.h2;

import cat.sapalomera.escalada.model.entity.Restriction;
import cat.sapalomera.escalada.persistence.dao.RestrictionDAO;
import org.jdbi.v3.core.Jdbi;

import java.util.List;
import java.util.Optional;

public class RestrictionDAOH2 implements RestrictionDAO {
    private final Jdbi jdbi;

    public RestrictionDAOH2(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    @Override
    public Long save(Restriction restriction) {
        return jdbi.withHandle(handle -> handle.createUpdate("""
                    insert into RESTRICTIONS (
                        DESCRIPTION,
                        START_DATE,
                        END_DATE,
                        SECTOR_ID,
                        ROUTE_ID
                    )
                    values (
                        :description,
                        :startDate,
                        :endDate,
                        :sectorId,
                        :routeId
                    )
                """)
                .bindBean(restriction)
                .executeAndReturnGeneratedKeys()
                .mapTo(Long.class)
                .one());
    }

    @Override
    public void update(Restriction restriction) {
        jdbi.useHandle(handle -> handle.createUpdate("""
                    update RESTRICTIONS
                    set
                        DESCRIPTION = :description,
                        START_DATE = :startDate,
                        END_DATE = :endDate,
                        SECTOR_ID = :sectorId,
                        ROUTE_ID = :routeId
                    where ID = :id
                """)
                .bindBean(restriction)
                .execute());
    }

    @Override
    public void delete(Restriction restriction) {
        jdbi.useHandle(handle -> handle.createUpdate("""
                    delete from RESTRICTIONS
                    where ID = :id
                """)
                .bind("id", restriction.getId())
                .execute());
    }

    @Override
    public Optional<Restriction> findById(Long id) {
        return jdbi.withHandle(handle -> handle.createQuery("""
                    select *
                    from RESTRICTIONS
                    where ID = :id
                """)
                .bind("id", id)
                .mapToBean(Restriction.class)
                .findOne());
    }

    @Override
    public List<Restriction> findAll() {
        return jdbi.withHandle(handle -> handle.createQuery("""
                    select *
                    from RESTRICTIONS
                """)
                .mapToBean(Restriction.class)
                .list());
    }

    @Override
    public List<Restriction> findAllBySector(Long sectorId) {
        return jdbi.withHandle(handle -> handle.createQuery("""
                    select *
                    from RESTRICTIONS
                    where SECTOR_ID = :sectorId
                """)
                .bind("sectorId", sectorId)
                .mapToBean(Restriction.class)
                .list());
    }

    @Override
    public List<Restriction> findAllByRoute(Long routeId) {
        return jdbi.withHandle(handle -> handle.createQuery("""
                    select *
                    from RESTRICTIONS
                    where ROUTE_ID = :routeId
                """)
                .bind("routeId", routeId)
                .mapToBean(Restriction.class)
                .list());
    }
}
