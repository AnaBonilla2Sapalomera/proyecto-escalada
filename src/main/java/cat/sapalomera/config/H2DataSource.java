package cat.sapalomera.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.jdbi.v3.core.Jdbi;
import org.jdbi.v3.core.locator.ClasspathSqlLocator;

public class H2DataSource {
    private static final HikariDataSource dataSource;
    private static final Jdbi jdbi;

    static {
        var config = new HikariConfig();

        config.setJdbcUrl("jdbc:h2:./data/escalada");
        config.setDriverClassName("org.h2.Driver");

        config.addDataSourceProperty("cachePrepStmts", "true");
        config.addDataSourceProperty("prepStmtCacheSize", "250");
        config.addDataSourceProperty("prepStmtCacheSqlLimit", "2048");

        dataSource = new HikariDataSource(config);
        jdbi = Jdbi.create(dataSource);

        // Inicializar esquema
        initializeDb();
    }

    private static void initializeDb() {
        var initSql = ClasspathSqlLocator.create().getResource("init-db.sql");
        jdbi.useHandle(handle -> handle.execute(initSql));
    }

    public static void seedDb() {
        var seedSql = ClasspathSqlLocator.create().getResource("seed-db.sql");
        jdbi.useHandle(handle -> handle.execute(seedSql));
    }

    public static Jdbi getJdbi() {
        return jdbi;
    }

    public static void close() {
        dataSource.close();
    }
}
