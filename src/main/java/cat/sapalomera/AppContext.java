package cat.sapalomera;

import cat.sapalomera.models.dao.ClimberDAO;
import cat.sapalomera.models.dao.RouteDAO;
import cat.sapalomera.models.dao.SchoolDAO;
import cat.sapalomera.models.dao.SectorDAO;
import org.jdbi.v3.core.Jdbi;

public class AppContext {
    public final ClimberDAO climberDao;
    public final RouteDAO routeDao;
    public final SchoolDAO schoolDao;
    public final SectorDAO sectorDao;

    public AppContext(Jdbi jdbi) {
        this.climberDao = new ClimberDAO(jdbi);
        this.schoolDao = new SchoolDAO(jdbi);
        this.routeDao = new RouteDAO(jdbi);
        this.sectorDao = new SectorDAO(jdbi);
    }
}