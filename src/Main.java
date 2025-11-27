import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try (Connection conexao = ConexaoDB.conectar()) {
            ProdutoDAO produtoDAO = new ProdutoDAO(conexao);


            // Produto produto1 = new Produto("notebook", new BigDecimal("2499.99"), 25, "em estoque");
            // Produto produto2 = new Produto("celular", new BigDecimal("2499.99"), 12, "em estoque");
            // Produto produto3 = new Produto("tablet", new BigDecimal("2499.99"), 0, "esgotado");

            Produto produto3 = produtoDAO.consultarPorId(12);
            Produto produto2 = produtoDAO.consultarPorId(11);

            produto3.setQuantidade(produto3.getQuantidade() + 5);
            produto3.setStatus("em estoque");
            produto3.setPreco(new BigDecimal("1799.99"));
            produtoDAO.atualizar(12, produto3);

            produto2.setPreco(new BigDecimal("1499.99"));
            produtoDAO.atualizar(11, produto2);

            List<Produto> produtos = produtoDAO.consultarTodos();
            for (Produto p : produtos) {
                System.out.println(p);
            }
        } catch (SQLException e) {
            System.err.println("Erro: " + e.getMessage());
            e.printStackTrace();
        }
    }


}
