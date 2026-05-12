package TECHPOSTO.src.view;

import dao.VendaDAO;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.RelatorioItemVenda;

public class TelaRelatorio extends JFrame {

    private JTable tabela;

    private DefaultTableModel modelo;

    public TelaRelatorio() {

        setTitle("Relatório Completo");

        setSize(700, 400);

        setLayout(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        modelo = new DefaultTableModel();

        modelo.addColumn("Venda");
        modelo.addColumn("Produto");
        modelo.addColumn("Quantidade");
        modelo.addColumn("Subtotal");

        tabela = new JTable(modelo);

        JScrollPane scroll =
                new JScrollPane(tabela);

        scroll.setBounds(20, 20, 640, 300);

        add(scroll);

        carregarTabela();

        setLocationRelativeTo(null);

        setVisible(true);
    }

    private void carregarTabela() {

        modelo.setRowCount(0);

        VendaDAO dao = new VendaDAO();

        List<RelatorioItemVenda> lista =
                dao.listarItensVenda();

        for (RelatorioItemVenda r : lista) {

            modelo.addRow(new Object[]{

                    r.getVendaId(),
                    r.getProduto(),
                    r.getQuantidade(),
                    r.getSubtotal()
            });
        }
    }
}