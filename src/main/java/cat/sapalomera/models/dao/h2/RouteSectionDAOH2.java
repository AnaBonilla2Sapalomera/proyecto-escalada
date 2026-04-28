package cat.sapalomera.models.dao.h2;

import cat.sapalomera.models.RouteSection;
import cat.sapalomera.models.dao.RouteSectionDAO;
import org.jdbi.v3.core.Jdbi;

import java.util.List;
import java.util.Optional;

public class RouteSectionDAOH2 implements RouteSectionDAO {
    private final Jdbi jdbi;

    public RouteSectionDAOH2(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    @Override
    public void save(RouteSection section) {
        jdbi.withHandle(handle ->
            handle.createUpdate("""
                insert into ROUTE_SECTIONS (
                    SECTION_INDEX,
                    LENGTH,
                    ORIENTATION,
                    ANCHOR,
                    ROCK_TYPE,
                    ROUTE_ID
                )
                values (
                    :sectionIndex,
                    :length,
                    :orientation,
                    :anchor,
                    :rockType,
                    :routeId
                )
            """)
            .bindBean(section)
            .execute()
        );
    }

    @Override
    public void update(RouteSection section) {
        jdbi.useHandle(handle ->
            handle.createUpdate("""
                update ROUTE_SECTIONS
                set
                    SECTION_INDEX = :sectionIndex,
                    LENGTH = :length,
                    ORIENTATION = :orientation,
                    ANCHOR = :anchor,
                    ROCK_TYPE = :rockType,
                    ROUTE_ID = :routeId
                where ID = :id
            """)
            .bindBean(section)
            .execute()
        );
    }

    @Override
    public void delete(RouteSection section) {
        jdbi.useHandle(handle ->
            handle.createUpdate("""
                delete from ROUTE_SECTIONS
                where ID = :id
            """)
            .bind("id", section.getId())
            .execute()
        );
    }

    @Override
    public Optional<RouteSection> findById(Long id) {
        return jdbi.withHandle(handle ->
            handle.createQuery("""
                select *
                from ROUTE_SECTIONS
                where ID = :id
            """)
            .bind("id", id)
            .mapToBean(RouteSection.class)
            .findOne()
        );
    }

    @Override
    public List<RouteSection> findAll() {
        return jdbi.withHandle(handle ->
            handle.createQuery("""
                select *
                from ROUTE_SECTIONS
            """)
            .mapToBean(RouteSection.class)
            .list()
        );
    }
}
