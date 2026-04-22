package cat.sapalomera.models.dao;

import cat.sapalomera.models.Climber;
import org.jdbi.v3.core.Jdbi;

import java.util.List;
import java.util.Optional;

public class ClimberDAO implements DAO<Climber, Long> {
    private final Jdbi jdbi;

    public ClimberDAO(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    @Override
    public void save(Climber climber) {
        jdbi.useHandle(handle ->
            handle.createUpdate("""
                insert into CLIMBERS (
                    FULL_NAME,
                    NICKNAME,
                    BIRTH_DATE,
                    PREFERRED_STYLE
                )
                values (
                    :fullName,
                    :nickname,
                    :birthDate,
                    :preferredStyle
                )
            """)
            .bindBean(climber)
            .execute()
        );
    }

    @Override
    public void update(Climber climber) {
        jdbi.useHandle(handle ->
            handle.createUpdate("""
                update CLIMBERS
                set
                    FULL_NAME = :fullName,
                    NICKNAME = :nickname,
                    BIRTH_DATE = :birthDate,
                    PREFERRED_STYLE = :preferredStyle
                where ID = :id
            """)
            .bindBean(climber)
            .execute()
        );
    }

    @Override
    public void delete(Climber climber) {
        jdbi.useHandle(handle ->
            handle.createUpdate("""
                delete from CLIMBERS
                where ID = :id
            """)
            .bind("id", climber.getId())
            .execute()
        );
    }

    @Override
    public Optional<Climber> findById(Long id) {
        return jdbi.withHandle(handle ->
            handle.createQuery("""
                select *
                from CLIMBERS
                where ID = :id
            """)
            .bind("id", id)
            .mapToBean(Climber.class)
            .findOne()
        );
    }

    @Override
    public List<Climber> findAll() {
        return jdbi.withHandle(handle ->
            handle.createQuery("""
                select *
                from CLIMBERS
            """)
            .mapToBean(Climber.class)
            .list()
        );
    }
}
