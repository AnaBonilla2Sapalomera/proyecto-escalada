package cat.sapalomera.escalada.persistence.h2;

import cat.sapalomera.escalada.model.entity.Sector;
import cat.sapalomera.escalada.persistence.dao.SectorDAO;
import org.jdbi.v3.core.Jdbi;

import java.util.List;
import java.util.Optional;

public class SectorDAOH2 implements SectorDAO {
    private final Jdbi jdbi;

    public SectorDAOH2(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    @Override
    public Long save(Sector sector) {
        return jdbi.withHandle(handle -> handle.createUpdate("""
                    insert into SECTORS (
                        NAME,
                        LATITUDE,
                        LONGITUDE,
                        ACCESS_INSTRUCTIONS,
                        POPULARITY,
                        TERRAIN_TYPE,
                        SCHOOL_ID
                    )
                    values (
                        :name,
                        :latitude,
                        :longitude,
                        :accessInstructions,
                        :popularity,
                        :terrainType,
                        :schoolId
                    )
                """)
                .bindBean(sector)
                .executeAndReturnGeneratedKeys()
                .mapTo(Long.class)
                .one());
    }

    @Override
    public void update(Sector sector) {
        jdbi.useHandle(handle -> handle.createUpdate("""
                    update SECTORS
                    set
                        NAME = :name,
                        LATITUDE = :latitude,
                        LONGITUDE = :longitude,
                        ACCESS_INSTRUCTIONS = :accessInstructions,
                        POPULARITY = :popularity,
                        TERRAIN_TYPE = :terrainType,
                        SCHOOL_ID = :schoolId
                    where ID = :id
                """)
                .bindBean(sector)
                .execute());
    }

    @Override
    public void delete(Sector sector) {
        jdbi.useHandle(handle -> handle.createUpdate("""
                    delete from SECTORS
                    where ID = :id
                """)
                .bind("id", sector.getId())
                .execute());
    }

    @Override
    public Optional<Sector> findById(Long id) {
        return jdbi.withHandle(handle -> handle.createQuery("""
                    select *
                    from SECTORS
                    where ID = :id
                """)
                .bind("id", id)
                .mapToBean(Sector.class)
                .findOne());
    }

    @Override
    public List<Sector> findAll() {
        return jdbi.withHandle(handle -> handle.createQuery("""
                    select *
                    from SECTORS
                """)
                .mapToBean(Sector.class)
                .list());
    }

    @Override
    public List<Sector> findAllBySchool(Long schoolId) {
        return jdbi.withHandle(handle -> handle.createQuery("""
                    select *
                    from SECTORS
                    where SCHOOL_ID = :schoolId
                """)
                .bind("schoolId", schoolId)
                .mapToBean(Sector.class)
                .list());
    }

    @Override
    public List<Sector> search(String query) {
        return jdbi.withHandle(handle -> handle.createQuery("""
                    select *
                    from SECTORS
                    where NAME LIKE :query
                """)
                .bind("query", "%" + query + "%")
                .mapToBean(Sector.class)
                .list());
    }

    @Override
    public List<Sector> findWithMinAvailableRoutes(int minRoutes) {
        return jdbi.withHandle(handle -> handle.createQuery("""
                    select s.*
                    from SECTORS s
                    join ROUTES r ON r.SECTOR_ID = s.ID
                    where r.STATUS = 'suitable'
                    group by s.ID
                    having COUNT(r.ID) > :minRoutes
                """)
                .bind("minRoutes", minRoutes)
                .mapToBean(Sector.class)
                .list());
    }
}
