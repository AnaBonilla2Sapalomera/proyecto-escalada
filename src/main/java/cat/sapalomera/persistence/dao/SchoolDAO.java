package cat.sapalomera.persistence.dao;

import cat.sapalomera.model.entity.School;

import java.util.List;

public interface SchoolDAO extends DAO<School, Long> {
    List<School> findAllWithActiveRestrictions();

    List<School> search(String query);
}
