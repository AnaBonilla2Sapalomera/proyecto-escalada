package cat.sapalomera.models.dao;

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
    public void save(School obj) {

    }

    @Override
    public void update(School obj) {

    }

    @Override
    public void delete(School obj) {

    }

    @Override
    public Optional<School> findById(Long id) {
        return Optional.empty();
    }


    @Override
    public List<School> findAll() {
        return List.of();
    }
}
