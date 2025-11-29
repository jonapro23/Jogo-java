import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
public class JogadorDAO {
    public void save(Jogador p) { //prepara o comando sql para inserir um novo jogador na tabela player
        String sql = "INSERT INTO player(nome, x, y, hp,steps) VALUES (?, ?, ?, ?)"; //
        try (Connection c = FatorConexão.getConnection();   //Abre uma conexão com o banco usando FatorConexão.getConnection()
             PreparedStatement stmt = c.prepareStatement(sql)) {            //

            stmt.setString(1, p.getName());
            stmt.setDouble(2, p.getX());
            stmt.setDouble(3, p.getY());           //Define os valores nos placeholders ? do SQL:
                                                                //EX:Nome do jogador
            //                                                      Posição X
            //                                                      Posição Y
            //                                                      Vida (hp)
            stmt.setInt(4, p.getHp());

            stmt.executeUpdate();
            System.out.println("ola");  //Executa a inserção no banco.
        } catch (Exception e) {  //Captura qualquer erro de banco de dados e imprime no console.
            e.printStackTrace();
        }
    }

    public void atualizarPassos(int id, int passos, double x, double y) { //Prepara um comando SQL para atualizar os passos e a posição do jogador no banco.
        String sql = "UPDATE player SET passos = ?, x = ?, y = ?, atualizado_em = CURRENT_TIMESTAMP WHERE id = ?"; //CURRENT_TIMESTAMP atualiza a coluna atualizado_em para a hora atual.

        try (Connection c = FatorConexão.getConnection();
             PreparedStatement stmt = c.prepareStatement(sql)) {

            stmt.setInt(1, passos);
            stmt.setDouble(2, x);         //substitui os ? do SQL pelos valores passados:
            stmt.setDouble(3, y);          //passos → número de passos do jogador
            stmt.setInt(4, id);
                                                        //x → posição X atual

                                                         //y → posição Y atual

                                                  //id → identifica qual jogador atualizar


            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace(); //Captura erros, como conexão falha ou ID inexistente.
        }
    }
//                           //                    //

    public Jogador load(int id) { //Prepara um comando SQL para buscar os dados de um jogador pelo id.
        String sql = "SELECT * FROM player WHERE id = ?";

        try (Connection c = FatorConexão.getConnection(); //Define o id no SQL, executa a consulta (executeQuery) e guarda o resultado em ResultSet
             PreparedStatement stmt = c.prepareStatement(sql)) {

            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String name = rs.getString("nome"); //Lê os valores da primeira linha retornada:
                                                               // nome, x, y, hp
                int x = rs.getInt("x");
                int y = rs.getInt("y");
                int hp = rs.getInt("hp");

                return new Jogador(name, hp, x, y, 32, 150);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }                              //Se ocorrer erro ou não encontrar o jogador, retorna null

        return null;
    }
}