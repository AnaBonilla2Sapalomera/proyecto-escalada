package cat.sapalomera.persistence.dao;

import cat.sapalomera.model.entity.School;
import cat.sapalomera.model.entity.SchoolRestrictionResult;

import java.util.List;

public interface SchoolDAO extends DAO<School, Long> {
    List<SchoolRestrictionResult> findAllWithActiveRestrictions();

    List<School> search(String query);
}
