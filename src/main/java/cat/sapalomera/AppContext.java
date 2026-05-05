package cat.sapalomera;

import cat.sapalomera.models.dao.*;
import cat.sapalomera.models.dao.h2.*;
import org.jdbi.v3.core.Jdbi;

public class AppContext {
    public final ClimberDAO climberDao;
    public final RouteDAO routeDao;
    public final RoutePitchDAO routePitchDao;
    public final SchoolDAO schoolDao;
    public final SectorDAO sectorDao;

    public AppContext(Jdbi jdbi) {
        this.climberDao = new ClimberDAOH2(jdbi);
        this.routeDao = new RouteDAOH2(jdbi);
        this.routePitchDao = new RoutePitchDAOH2(jdbi);
        this.schoolDao = new SchoolDAOH2(jdbi);
        this.sectorDao = new SectorDAOH2(jdbi);
    }
}
