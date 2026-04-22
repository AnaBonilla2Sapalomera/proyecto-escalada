package cat.sapalomera.models.dao;

import cat.sapalomera.models.Sector;
import org.jdbi.v3.core.Jdbi;

import java.util.List;
import java.util.Optional;

public class SectorDAO implements DAO<Sector, Long> {
    private final Jdbi jdbi;

    public SectorDAO(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    @Override
    public void save(Sector sector) {
        jdbi.useHandle(handle ->
            handle.createUpdate("""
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
            .execute()
        );
    }

    @Override
    public void update(Sector sector) {
        jdbi.useHandle(handle ->
            handle.createUpdate("""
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
            .execute()
        );
    }

    @Override
    public void delete(Sector sector) {
        jdbi.useHandle(handle ->
            handle.createUpdate("""
                delete from SECTORS
                where ID = :id
            """)
            .bind("id", sector.getId())
            .execute()
        );
    }

    @Override
    public Optional<Sector> findById(Long id) {
        return jdbi.withHandle(handle ->
            handle.createQuery("""
                select *
                from SECTORS
                where ID = :id
            """)
            .bind("id", id)
            .mapToBean(Sector.class)
            .findOne()
        );
    }

    @Override
    public List<Sector> findAll() {
        return jdbi.withHandle(handle ->
            handle.createQuery("""
                select *
                from SECTORS
            """)
            .mapToBean(Sector.class)
            .list()
        );
    }
}
