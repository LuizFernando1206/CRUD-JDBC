import javax.xml.transform.Result;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {
    private final Connection CONEXAO_DB;

    public ProdutoDAO(Connection conexao){
        this.CONEXAO_DB = conexao;
    }

    public void inserirProduto(Produto produto) {
        String sql = "INSERT INTO produto(nome, preco, quantidade, status) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = CONEXAO_DB.prepareStatement(sql)){
            stmt.setString(1, produto.getNome());
            stmt.setBigDecimal(2, produto.getPreco());
            stmt.setInt(3, produto.getQuantidade());
            stmt.setString(4, produto.getStatus());
            stmt.executeUpdate();
        } catch (SQLException e){
            System.err.println("Erro ao inserir produto: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void deletarTudo(){
        String sql = "DELETE FROM produto";
        try(PreparedStatement stmt = CONEXAO_DB.prepareStatement(sql)){
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Erro ao deletar todos: " + e.getMessage());
            e.printStackTrace();
        }
    }


    public void deletarProdutoPorId(int id_produto){
        String sql = "DELETE FROM produto WHERE id_produto = ?";
        try(PreparedStatement stmt = CONEXAO_DB.prepareStatement(sql)) {
            stmt.setInt(1, id_produto);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Erro ao deletar produto: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public List<Produto> consultarTodos(){
        String sql = "SELECT * FROM produto";
        List<Produto> produtos = new ArrayList<>();

        try(PreparedStatement stmt = CONEXAO_DB.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Produto p = new Produto();
                p.setId_produto(rs.getInt("id_produto"));
                p.setNome(rs.getString("nome"));
                p.setPreco(rs.getBigDecimal("preco"));
                p.setQuantidade(rs.getInt("quantidade"));
                p.setStatus(rs.getString("status"));
                produtos.add(p);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao consultar todos: " + e.getMessage());
            e.printStackTrace();
        }
        return produtos;
    }

    public Produto consultarPorId(int id_produto) {
        String sql = "SELECT * FROM produto WHERE id_produto = ?";
        try (PreparedStatement stmt = CONEXAO_DB.prepareStatement(sql)){
            stmt.setInt(1, id_produto);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()){
                    Produto p = new Produto();
                    p.setId_produto(rs.getInt("id_produto"));
                    p.setNome(rs.getString("nome"));
                    p.setPreco(rs.getBigDecimal("preco"));
                    p.setQuantidade(rs.getInt("quantidade"));
                    p.setStatus(rs.getString("status"));
                    return p;
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao consultar item por id: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    public void atualizar(int id_produto, Produto produto) {
        String sql = "UPDATE produto SET nome = ?, preco = ?, quantidade = ?, status = ? WHERE id_produto = ?";

        try (PreparedStatement stmt = CONEXAO_DB.prepareStatement(sql)) {
            stmt.setString(1, produto.getNome());
            stmt.setBigDecimal(2, produto.getPreco());
            stmt.setInt(3, produto.getQuantidade());
            stmt.setString(4, produto.getStatus());
            stmt.setInt(5, id_produto);

            int linhasAtualizadas = stmt.executeUpdate();
            if (linhasAtualizadas > 0) {
                System.out.println("Produto atualizado com sucesso!");
            } else {
                System.out.println("Produto não encontrado.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

}
