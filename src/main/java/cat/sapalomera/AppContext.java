package cat.sapalomera;

import cat.sapalomera.models.dao.ClimberDAO;
import cat.sapalomera.models.dao.RouteDAO;
import cat.sapalomera.models.dao.SchoolDAO;
import cat.sapalomera.models.dao.SectorDAO;
import cat.sapalomera.models.dao.h2.ClimberDAOH2;
import cat.sapalomera.models.dao.h2.RouteDAOH2;
import cat.sapalomera.models.dao.h2.SchoolDAOH2;
import cat.sapalomera.models.dao.h2.SectorDAOH2;
import org.jdbi.v3.core.Jdbi;

public class AppContext {
    public final ClimberDAO climberDao;
    public final RouteDAO routeDao;
    public final SchoolDAO schoolDao;
    public final SectorDAO sectorDao;

    public AppContext(Jdbi jdbi) {
        this.climberDao = new ClimberDAOH2(jdbi);
        this.routeDao = new RouteDAOH2(jdbi);
        this.schoolDao = new SchoolDAOH2(jdbi);
        this.sectorDao = new SectorDAOH2(jdbi);
    }
}
