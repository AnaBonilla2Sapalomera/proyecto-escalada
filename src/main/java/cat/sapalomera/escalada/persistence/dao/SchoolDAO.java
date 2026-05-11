package cat.sapalomera.escalada.persistence.dao;

import cat.sapalomera.escalada.model.entity.School;
import cat.sapalomera.escalada.model.entity.SchoolRestrictionResult;

import java.util.List;

public interface SchoolDAO extends DAO<School, Long> {
    List<SchoolRestrictionResult> findAllWithActiveRestrictions();

    List<School> search(String query);
}
