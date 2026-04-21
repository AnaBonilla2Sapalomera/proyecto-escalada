package cat.sapalomera.models.dao;

import java.util.List;
import java.util.Optional;

public interface DAO<T, I> {
    void save(T obj);

    void update(T obj);

    void delete(T obj);

    Optional<T> findById(I id);

    List<T> findAll();

}
