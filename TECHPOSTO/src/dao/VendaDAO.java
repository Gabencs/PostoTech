package TECHPOSTO.src.dao;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.ItemVenda;
import model.RelatorioItemVenda;
import model.RelatorioVenda;
import model.Venda;

public class VendaDAO {

    private final String URL =
            "jdbc:mysql://localhost:3306/posto";

    private final String USER = "root";

    private final String PASSWORD = "Luiz21112007";

    // SALVAR VENDA
    public void salvarVenda(
            Venda venda,
            List<ItemVenda> itens
    ) {

        try {

            Connection conn =
                    DriverManager.getConnection(
                            URL,
                            USER,
                            PASSWORD
                    );

            // INSERT VENDA
            String sqlVenda =
                    "INSERT INTO vendas (data_venda, valor_total) VALUES (NOW(), ?)";

            PreparedStatement stmtVenda =
                    conn.prepareStatement(
                            sqlVenda,
                            Statement.RETURN_GENERATED_KEYS
                    );

            stmtVenda.setDouble(
                    1,
                    venda.getValorTotal()
            );

            stmtVenda.executeUpdate();

            ResultSet rs =
                    stmtVenda.getGeneratedKeys();

            int vendaId = 0;

            if (rs.next()) {

                vendaId = rs.getInt(1);
            }

            // INSERT ITENS
            String sqlItem =
                    "INSERT INTO itens_venda (venda_id, produto_id, quantidade, subtotal) VALUES (?, ?, ?, ?)";

            PreparedStatement stmtItem =
                    conn.prepareStatement(sqlItem);

            // UPDATE ESTOQUE
            String sqlEstoque =
                    "UPDATE produtos SET estoque_qtd = estoque_qtd - ? WHERE id = ?";

            PreparedStatement stmtEstoque =
                    conn.prepareStatement(sqlEstoque);

            for (ItemVenda item : itens) {

                stmtItem.setInt(1, vendaId);

                stmtItem.setInt(
                        2,
                        item.getProduto().getId()
                );

                stmtItem.setInt(
                        3,
                        item.getQuantidade()
                );

                stmtItem.setDouble(
                        4,
                        item.getSubtotal()
                );

                stmtItem.executeUpdate();

                // BAIXAR ESTOQUE
                stmtEstoque.setInt(
                        1,
                        item.getQuantidade()
                );

                stmtEstoque.setInt(
                        2,
                        item.getProduto().getId()
                );

                stmtEstoque.executeUpdate();
            }

            rs.close();

            stmtVenda.close();

            stmtItem.close();

            stmtEstoque.close();

            conn.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // RELATÓRIO DE VENDAS
    public List<RelatorioVenda> listarVendas() {

        List<RelatorioVenda> lista =
                new ArrayList<>();

        String sql =
                "SELECT * FROM vendas ORDER BY id DESC";

        try {

            Connection conn =
                    DriverManager.getConnection(
                            URL,
                            USER,
                            PASSWORD
                    );

            PreparedStatement stmt =
                    conn.prepareStatement(sql);

            ResultSet rs =
                    stmt.executeQuery();

            while (rs.next()) {

                RelatorioVenda relatorio =
                        new RelatorioVenda();

                relatorio.setId(
                        rs.getInt("id")
                );

                relatorio.setData(
                        rs.getString("data_venda")
                );

                relatorio.setTotal(
                        rs.getDouble("valor_total")
                );

                lista.add(relatorio);
            }

            rs.close();

            stmt.close();

            conn.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return lista;
    }
    // RELATÓRIO COMPLETO
public List<RelatorioItemVenda> listarItensVenda() {

    List<RelatorioItemVenda> lista =
            new ArrayList<>();

    String sql =
            "SELECT " +
            "v.id AS venda_id, " +
            "p.descricao AS produto, " +
            "i.quantidade, " +
            "i.subtotal " +
            "FROM itens_venda i " +
            "INNER JOIN vendas v ON i.venda_id = v.id " +
            "INNER JOIN produtos p ON i.produto_id = p.id " +
            "ORDER BY v.id DESC";

    try {

        Connection conn =
                DriverManager.getConnection(
                        URL,
                        USER,
                        PASSWORD
                );

        PreparedStatement stmt =
                conn.prepareStatement(sql);

        ResultSet rs =
                stmt.executeQuery();

        while (rs.next()) {

            RelatorioItemVenda relatorio =
                    new RelatorioItemVenda();

            relatorio.setVendaId(
                    rs.getInt("venda_id")
            );

            relatorio.setProduto(
                    rs.getString("produto")
            );

            relatorio.setQuantidade(
                    rs.getInt("quantidade")
            );

            relatorio.setSubtotal(
                    rs.getDouble("subtotal")
            );

            lista.add(relatorio);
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