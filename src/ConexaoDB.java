import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoDB {
    private static final String URL_JDBC_PADRAO = "jdbc:postgresql://localhost:5432/meu_banco";

    public static Connection conectar(){
        try {
            String usuario = System.getenv("DB_USER");
            String senha = System.getenv("DB_PASSWORD");

            if (usuario == null || senha == null) {
                System.err.println("Erro: Variáveis de ambiente DB_USER ou DB_PASSWORD não configuradas");
            return null;
        }
            return DriverManager.getConnection(URL_JDBC_PADRAO, usuario, senha);
        } catch (SQLException e){
            System.err.println("Erro ao conectar ao banco de dados: " + e.getMessage());
            return null;
        }
    }
}
