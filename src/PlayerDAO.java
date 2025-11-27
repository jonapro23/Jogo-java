import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PlayerDAO {

    public void save(Player p) {
        String sql = "INSERT INTO player(nome, x, y, hp) VALUES (?, ?, ?, ?)";

        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement stmt = c.prepareStatement(sql)) {

            stmt.setString(1, p.getName());
            stmt.setDouble(2, p.getX());
            stmt.setDouble(3, p.getY());
            stmt.setInt(4, p.getHp());

            stmt.executeUpdate();
            System.out.println("voce andou!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Player load(int id) {
        String sql = "SELECT * FROM player WHERE id = ?";

        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement stmt = c.prepareStatement(sql)) {

            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String name = rs.getString("nome");
                int x = rs.getInt("x");
                int y = rs.getInt("y");
                int hp = rs.getInt("hp");

                return new Player(name, hp, x, y, 32, 150);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}






