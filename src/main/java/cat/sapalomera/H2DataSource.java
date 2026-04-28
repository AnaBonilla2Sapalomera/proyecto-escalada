package cat.sapalomera;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.jdbi.v3.core.Jdbi;

public class H2DataSource {
    private static final HikariDataSource dataSource;

    static {
        var config = new HikariConfig();
        config.setJdbcUrl("jdbc:h2:./data/escalada");
        config.setDriverClassName("org.h2.Driver");
        config.addDataSourceProperty("cachePrepStmts", "true");
        config.addDataSourceProperty("prepStmtCacheSize", "250");
        config.addDataSourceProperty("prepStmtCacheSqlLimit", "2048");
        dataSource = new HikariDataSource(config);
    }

    public static Jdbi createConnection() {
        return Jdbi.create(dataSource);
    }

    public static void closeConnection() {
        dataSource.close();
    }
}
