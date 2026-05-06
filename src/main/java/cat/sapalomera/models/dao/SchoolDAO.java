package cat.sapalomera.models.dao;

import cat.sapalomera.models.School;

import java.util.List;

public interface SchoolDAO extends DAO<School, Long> {
    List<School> search(String query);
}
