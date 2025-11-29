import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class TestConnection {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/game";
        String user = "root";
        String pass = "";

        try {
            Connection conn = DriverManager.getConnection(url, user, pass);
            System.out.println(" Conectado no banco MySQL com sucesso!");
            conn.close();
        } catch (SQLException e) {
            System.out.println(" ERRO ao tentar conectar conectar:");
            e.printStackTrace();
        }
    }
}

