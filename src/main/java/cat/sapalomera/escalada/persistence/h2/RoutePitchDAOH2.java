package cat.sapalomera.escalada.persistence.h2;

import cat.sapalomera.escalada.model.entity.RoutePitch;
import cat.sapalomera.escalada.persistence.dao.RoutePitchDAO;
import org.jdbi.v3.core.Jdbi;

import java.util.List;
import java.util.Optional;

public class RoutePitchDAOH2 implements RoutePitchDAO {
    private final Jdbi jdbi;

    public RoutePitchDAOH2(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    @Override
    public Long save(RoutePitch pitch) {
        return jdbi.withHandle(handle -> handle.createUpdate("""
                    insert into ROUTE_PITCH (
                        PITCH_INDEX,
                        LENGTH,
                        ORIENTATION,
                        ANCHOR,
                        ROCK_TYPE,
                        ROUTE_ID
                    )
                    values (
                        :pitchIndex,
                        :length,
                        :orientation,
                        :anchor,
                        :rockType,
                        :routeId
                    )
                """)
                .bindBean(pitch)
                .executeAndReturnGeneratedKeys()
                .mapTo(Long.class)
                .one());
    }

    @Override
    public void update(RoutePitch pitch) {
        jdbi.useHandle(handle -> handle.createUpdate("""
                    update ROUTE_PITCH
                    set
                        PITCH_INDEX = :pitchIndex,
                        LENGTH = :length,
                        ORIENTATION = :orientation,
                        ANCHOR = :anchor,
                        ROCK_TYPE = :rockType,
                        ROUTE_ID = :routeId
                    where ID = :id
                """)
                .bindBean(pitch)
                .execute());
    }

    @Override
    public void delete(RoutePitch pitch) {
        jdbi.useHandle(handle -> handle.createUpdate("""
                    delete from ROUTE_PITCH
                    where ID = :id
                """)
                .bind("id", pitch.getId())
                .execute());
    }

    @Override
    public Optional<RoutePitch> findById(Long id) {
        return jdbi.withHandle(handle -> handle.createQuery("""
                    select *
                    from ROUTE_PITCH
                    where ID = :id
                """)
                .bind("id", id)
                .mapToBean(RoutePitch.class)
                .findOne());
    }

    @Override
    public List<RoutePitch> findAll() {
        return jdbi.withHandle(handle -> handle.createQuery("""
                    select *
                    from ROUTE_PITCH
                """)
                .mapToBean(RoutePitch.class)
                .list());
    }

    @Override
    public List<RoutePitch> findAllByRoute(long routeId) {
        return jdbi.withHandle(handle -> handle.createQuery("""
                    select *
                    from ROUTE_PITCH
                    where ROUTE_ID = :routeId
                    order by PITCH_INDEX
                """)
                .bind("routeId", routeId)
                .mapToBean(RoutePitch.class)
                .list());
    }
}
