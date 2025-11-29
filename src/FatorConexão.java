import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class FatorConexão { //FatorConexão = serve pra criar conexões com o banco de dados ----------------- //

    private static String URL;
    private static String USER;
    private static String PASS;                                                                            //

    static {
        //este codigo abaixo procura o arquivo db.properties dentro do classpath (normalmente fica dentro do resources)
        // se o arquivo nao existir da erro
        try (InputStream file = FatorConexão.class.getClassLoader().getResourceAsStream("db.properties")) {

            if (file == null) {                                                                             //
                throw new RuntimeException("Arquivo db.properties não encontrado no classpath");
            }

            Properties props = new Properties();                                                            //
            props.load(file);
            //O codigo abaixo armazena as informaçoes da conexão, apos ler o arquivo o código deixa as variaveis prontas
            URL = props.getProperty("db.url");
            USER = props.getProperty("db.user");
            PASS = props.getProperty("db.pass");
                                                                                                            //
        } catch (IOException e) {
            throw new RuntimeException("Erro ao carregar db.properties", e);
        }
    }                                                                                                        //
         //-----------------//---------------------//-------------------//-------------------------//
    //o codigo abaixo cria a conexão com o bando de dados
    public static Connection getConnection() {                                //
        try {
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao conectar ao banco.", e);        //
        }
    }
}
      //-------------------//------------------------//-------------------------//

