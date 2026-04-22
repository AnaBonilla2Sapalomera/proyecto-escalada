package cat.sapalomera.models.dao;

import cat.sapalomera.models.School;
import org.jdbi.v3.core.Jdbi;

import java.util.List;
import java.util.Optional;

public class SchoolDAO implements DAO<School, Long> {
    private final Jdbi jdbi;

    public SchoolDAO(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    @Override
    public void save(School school) {
        jdbi.useHandle(handle ->
            handle.createUpdate("""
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
            .execute()
        );
    }

    @Override
    public void update(School school) {
        jdbi.useHandle(handle ->
            handle.createUpdate("""
                update SCHOOLS
                set
                    NAME = :name,
                    LOCATION = :location,
                    ACCESS_INSTRUCTIONS = :accessInstructions,
                    POPULARITY = :popularity
                where ID = :id
            """)
            .bindBean(school)
            .execute()
        );
    }

    @Override
    public void delete(School school) {
        jdbi.useHandle(handle ->
            handle.createUpdate("""
                delete from SCHOOLS
                where ID = :id
            """)
            .bind("id", school.getId())
            .execute()
        );
    }

    @Override
    public Optional<School> findById(Long id) {
        return jdbi.withHandle(handle ->
            handle.createQuery("""
                select *
                from SCHOOLS
                where ID = :id
            """)
            .bind("id", id)
            .mapToBean(School.class)
            .findOne()
        );
    }

    @Override
    public List<School> findAll() {
        return jdbi.withHandle(handle ->
            handle.createQuery("""
                select *
                from SCHOOLS
            """)
            .mapToBean(School.class)
            .list()
        );
    }
}
