import java.sql.Connection;
import java.sql.Statement;

public class DatabaseSetup {
    public static void createTables() {
        String sql = """
        CREATE TABLE IF NOT EXISTS player (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            name TEXT,
            x INTEGER,
            y INTEGER,
            hp INTEGER
        );
        """;

        try (Connection c = ConnectionFactory.getConnection();
             Statement s = c.createStatement()) {

            s.execute(sql);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}




