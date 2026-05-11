package cat.sapalomera.persistence.h2;

import cat.sapalomera.model.entity.Route;
import cat.sapalomera.model.entity.RouteDifficultyRangeResult;
import cat.sapalomera.model.entity.RouteLengthResult;
import cat.sapalomera.model.enums.RouteStatus;
import cat.sapalomera.persistence.dao.RouteDAO;
import org.jdbi.v3.core.Jdbi;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class RouteDAOH2 implements RouteDAO {
    private final Jdbi jdbi;

    public RouteDAOH2(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    @Override
    public Long save(Route route) {
        return jdbi.withHandle(handle -> handle.createUpdate("""
                    insert into ROUTES (
                        NAME,
                        ROUTE_TYPE,
                        DIFFICULTY,
                        STATUS,
                        REOPENING_DATE,
                        SECTOR_ID,
                        CREATOR_ID
                    )
                    values (
                        :name,
                        :routeType,
                        :difficulty,
                        :status,
                        :reopeningDate,
                        :sectorId,
                        :creatorId
                    )
                """)
                .bindBean(route)
                .executeAndReturnGeneratedKeys()
                .mapTo(Long.class)
                .one());
    }

    @Override
    public void update(Route route) {
        jdbi.useHandle(handle -> handle.createUpdate("""
                    update ROUTES
                    set
                        NAME = :name,
                        ROUTE_TYPE = :routeType,
                        DIFFICULTY = :difficulty,
                        STATUS = :status,
                        REOPENING_DATE = :reopeningDate,
                        SECTOR_ID = :sectorId,
                        CREATOR_ID = :creatorId
                    where ID = :id
                """)
                .bindBean(route)
                .execute());
    }

    @Override
    public void delete(Route route) {
        jdbi.useHandle(handle -> handle.createUpdate("""
                    delete from ROUTES
                    where ID = :id
                """)
                .bind("id", route.getId())
                .execute());
    }

    @Override
    public Optional<Route> findById(Long id) {
        return jdbi.withHandle(handle -> handle.createQuery("""
                    select *
                    from ROUTES
                    where ID = :id
                """)
                .bind("id", id)
                .mapToBean(Route.class)
                .findOne());
    }

    @Override
    public List<Route> findAll() {
        return jdbi.withHandle(handle -> handle.createQuery("""
                    select *
                    from ROUTES
                """)
                .mapToBean(Route.class)
                .list());
    }

    @Override
    public List<Route> search(String query) {
        return jdbi.withHandle(handle -> handle.createQuery("""
                    select *
                    from ROUTES
                    where NAME LIKE :query
                """)
                .bind("query", "%" + query + "%")
                .mapToBean(Route.class)
                .list());
    }

    @Override
    public List<Route> findAllByStatus(RouteStatus status) {
        return jdbi.withHandle(handle -> handle.createQuery("""
                    select *
                    from ROUTES
                    where STATUS = :status
                """)
                .bind("status", status)
                .mapToBean(Route.class)
                .list());
    }

    @Override
    public List<Route> findAllBySector(Long sectorId) {
        return jdbi.withHandle(handle -> handle.createQuery("""
                    select *
                    from ROUTES
                    where SECTOR_ID = :sectorId
                """)
                .bind("sectorId", sectorId)
                .mapToBean(Route.class)
                .list());
    }

    @Override
    public List<Route> findAllByCreator(Long climberId) {
        return jdbi.withHandle(handle -> handle.createQuery("""
                    select *
                    from ROUTES
                    where CREATOR_ID = :creatorId
                """)
                .bind("creatorId", climberId)
                .mapToBean(Route.class)
                .list());
    }

    @Override
    public List<RouteDifficultyRangeResult> findByDifficultyRange(int minDifficulty, int maxDifficulty) {
        return jdbi.withHandle(handle -> handle.createQuery("""
                    select
                        r.NAME as route_name,
                        r.DIFFICULTY as difficulty,
                        s.NAME as sector_name,
                        sch.NAME as school_name
                    from ROUTES r
                    join SECTORS s on r.SECTOR_ID = s.ID
                    join SCHOOLS sch on s.SCHOOL_ID = sch.ID
                    where r.DIFFICULTY_VALUE >= :minDifficultyValue and r.DIFFICULTY_VALUE <= :maxDifficultyValue
                """)
                .bind("minDifficultyValue", minDifficulty)
                .bind("maxDifficultyValue", maxDifficulty)
                .mapToBean(RouteDifficultyRangeResult.class)
                .list());
    }

    @Override
    public List<RouteLengthResult> findLongestOfSchool(Long schoolId) {
        return jdbi.withHandle(handle -> handle.createQuery("""
                    select
                        r.NAME as route_name,
                        SUM(rp.LENGTH) as total_length,
                        s.NAME as sector_name
                    from ROUTES r
                    join ROUTE_PITCH rp on r.ID = rp.ROUTE_ID
                    join SECTORS s on r.SECTOR_ID = s.ID
                    where s.SCHOOL_ID = :schoolId
                    group by r.ID, r.NAME, s.NAME
                    order by total_length desc
                """)
                .bind("schoolId", schoolId)
                .mapToBean(RouteLengthResult.class)
                .list());
    }

    @Override
    public List<Route> findRecentlySuitable(LocalDate since) {
        return jdbi.withHandle(handle -> handle.createQuery("""
                    select distinct r.*
                    from ROUTES r
                    where r.STATUS = 'suitable'
                        and r.REOPENING_DATE between :since and CURRENT_DATE
                """)
                .bind("since", since)
                .mapToBean(Route.class)
                .list());
    }

    @Override
    public List<Route> findAllFutureRoutes() {
        return jdbi.withHandle(handle -> handle.createQuery("""
                    select r.*
                    from ROUTES r
                    join SECTORS s on s.ID = r.SECTOR_ID
                    where r.STATUS != 'suitable' and r.REOPENING_DATE > CURRENT_DATE
                """)
                .mapToBean(Route.class)
                .list());
    }
}
