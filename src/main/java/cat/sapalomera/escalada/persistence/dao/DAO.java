package cat.sapalomera.escalada.persistence.dao;

import java.util.List;
import java.util.Optional;

public interface DAO<T, I> {
    I save(T entity);

    void update(T entity);

    void delete(T entity);

    Optional<T> findById(I id);

    List<T> findAll();
}
