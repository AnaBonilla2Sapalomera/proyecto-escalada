package cat.sapalomera.config;

import cat.sapalomera.persistence.dao.*;
import cat.sapalomera.persistence.h2.*;
import org.jdbi.v3.core.Jdbi;
import org.jline.terminal.Terminal;

public class AppContext {
    public final ClimberDAO climberDao;
    public final RouteDAO routeDao;
    public final RoutePitchDAO routePitchDao;
    public final SchoolDAO schoolDao;
    public final SectorDAO sectorDao;
    public final RestrictionDAO restrictionDao;
    private final Jdbi jdbi;
    private final Terminal terminal;

    public AppContext(Jdbi jdbi, Terminal terminal) {
        this.jdbi = jdbi;
        this.terminal = terminal;
        this.climberDao = new ClimberDAOH2(jdbi);
        this.routeDao = new RouteDAOH2(jdbi);
        this.routePitchDao = new RoutePitchDAOH2(jdbi);
        this.schoolDao = new SchoolDAOH2(jdbi);
        this.sectorDao = new SectorDAOH2(jdbi);
        this.restrictionDao = new RestrictionDAOH2(jdbi);
    }

    public Jdbi getJdbi() {
        return jdbi;
    }

    public Terminal getTerminal() {
        return terminal;
    }
}
