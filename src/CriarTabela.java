import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class CriarTabela    {
    public static void criarTabela(){
        try (Connection conexao = ConexaoDB.conectar();
        Statement stmt = conexao.createStatement()) {

            String comandoSQL = "CREATE TABLE produto ("+
            "id_produto SERIAL PRIMARY KEY," +
            "nome VARCHAR(150) NOT NULL," +
            "preco NUMERIC(10,2) NOT NULL," +
            "quantidade INTEGER NOT NULL," +
            "status VARCHAR(20) NOT NULL" +
                    ");";

            System.out.println(comandoSQL);

            stmt.execute(comandoSQL);

            System.out.println("Tabela 'produto' criada com sucesso!");
        } catch (SQLException e) {
            System.err.println("Erro ao criar tabela: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
