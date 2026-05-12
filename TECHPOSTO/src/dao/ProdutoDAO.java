package TECHPOSTO.src.dao;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Produto;

public class ProdutoDAO {

    private final String URL = "jdbc:mysql://localhost:3306/posto";

    private final String USER = "root";

    private final String PASSWORD = "Luiz21112007";

    // SALVAR PRODUTO
    public void salvar(Produto produto) {

        String sql =
                "INSERT INTO produtos (descricao, preco_unitario, estoque_qtd) VALUES (?, ?, ?)";

        try {

            Connection conn =
                    DriverManager.getConnection(URL, USER, PASSWORD);

            PreparedStatement stmt =
                    conn.prepareStatement(sql);

            stmt.setString(1, produto.getDescricao());

            stmt.setDouble(2,
                    produto.getPrecoUnitario());

            stmt.setInt(3,
                    produto.getEstoqueQtd());

            stmt.executeUpdate();

            stmt.close();

            conn.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // LISTAR PRODUTOS
    public List<Produto> listarProdutos() {

        List<Produto> lista = new ArrayList<>();

        String sql = "SELECT * FROM produtos";

        try {

            Connection conn =
                    DriverManager.getConnection(URL, USER, PASSWORD);

            PreparedStatement stmt =
                    conn.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                Produto produto = new Produto();

                produto.setId(rs.getInt("id"));

                produto.setDescricao(
                        rs.getString("descricao"));

                produto.setPrecoUnitario(
                        rs.getDouble("preco_unitario"));

                produto.setEstoqueQtd(
                        rs.getInt("estoque_qtd"));

                lista.add(produto);
            }

            rs.close();

            stmt.close();

            conn.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return lista;
    }

    // ATUALIZAR PRODUTO
    public void atualizar(Produto produto) {

        String sql =
                "UPDATE produtos SET descricao = ?, preco_unitario = ?, estoque_qtd = ? WHERE id = ?";

        try {

            Connection conn =
                    DriverManager.getConnection(URL, USER, PASSWORD);

            PreparedStatement stmt =
                    conn.prepareStatement(sql);

            stmt.setString(1,
                    produto.getDescricao());

            stmt.setDouble(2,
                    produto.getPrecoUnitario());

            stmt.setInt(3,
                    produto.getEstoqueQtd());

            stmt.setInt(4,
                    produto.getId());

            stmt.executeUpdate();

            stmt.close();

            conn.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // EXCLUIR PRODUTO
    public void excluir(int id) {

        String sql =
                "DELETE FROM produtos WHERE id = ?";

        try {

            Connection conn =
                    DriverManager.getConnection(URL, USER, PASSWORD);

            PreparedStatement stmt =
                    conn.prepareStatement(sql);

            stmt.setInt(1, id);

            stmt.executeUpdate();

            stmt.close();

            conn.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // PESQUISAR PRODUTOS
    public List<Produto> pesquisarProdutos(String descricao) {

        List<Produto> lista = new ArrayList<>();

        String sql =
                "SELECT * FROM produtos WHERE descricao LIKE ?";

        try {

            Connection conn =
                    DriverManager.getConnection(URL, USER, PASSWORD);

            PreparedStatement stmt =
                    conn.prepareStatement(sql);

            stmt.setString(1,
                    "%" + descricao + "%");

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                Produto produto = new Produto();

                produto.setId(rs.getInt("id"));

                produto.setDescricao(
                        rs.getString("descricao"));

                produto.setPrecoUnitario(
                        rs.getDouble("preco_unitario"));

                produto.setEstoqueQtd(
                        rs.getInt("estoque_qtd"));

                lista.add(produto);
            }

            rs.close();

            stmt.close();

            conn.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return lista;
    }
}