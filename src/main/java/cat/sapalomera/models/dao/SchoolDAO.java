package cat.sapalomera.models.dao;

import cat.sapalomera.models.Climber;
import cat.sapalomera.models.School;
import org.jdbi.v3.core.Jdbi;

import java.util.List;
import java.util.Optional;

public class SchoolDAO implements DAO<School, Long>{
    private final Jdbi jdbi;

    public SchoolDAO(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    @Override
    public void save(School school) {
        jdbi.useHandle(handle -> handle.createUpdate("""
                    INSERT INTO SCHOOLS (NAME, LOCATION, ACCESS_INSTRUCTIONS, POPULARITY)
                    VALUES (:name, :location, :accessInstructions, :popularity)
                """).bindBean(school).execute());
    }

    @Override
    public void update(School school) {
        jdbi.useHandle(handle -> handle.createUpdate("""
                    UPDATE SCHOOLS
                    SET  NAME = :name, LOCATION = :location,
                        ACCESS_INSTRUCTIONS = :accessInstructions, POPULARITY = :popularity
                    WHERE id = :id
                """).bindBean(school).execute());
    }

    @Override
    public void delete(School school) {
        jdbi.useHandle(handle -> handle.createUpdate("DELETE FROM SCHOOLS WHERE id = :id").bind("id", school.getId()).execute());
    }

    @Override
    public Optional<School> findById(Long id) {
        return jdbi.withHandle(handle -> handle.createQuery("SELECT * FROM SCHOOLS WHERE id = :id").bind("id", id).mapToBean(School.class).findOne());
    }

    @Override
    public List<School> findAll() {
        return jdbi.withHandle(handle -> handle.createQuery("SELECT * FROM SCHOOLS").mapToBean(School.class).list());
    }
}
