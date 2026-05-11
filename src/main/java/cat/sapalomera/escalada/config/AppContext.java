package cat.sapalomera.escalada.config;

import cat.sapalomera.escalada.persistence.dao.*;
import cat.sapalomera.escalada.persistence.h2.*;
import lombok.Getter;
import org.jdbi.v3.core.Jdbi;
import org.jline.terminal.Terminal;

public class AppContext {
    @Getter
    private final Jdbi jdbi;
    @Getter
    private final Terminal terminal;

    public final ClimberDAO climberDao;
    public final RouteDAO routeDao;
    public final RoutePitchDAO routePitchDao;
    public final SchoolDAO schoolDao;
    public final SectorDAO sectorDao;
    public final RestrictionDAO restrictionDao;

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
}
