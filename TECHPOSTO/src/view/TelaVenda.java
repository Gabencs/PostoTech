package TECHPOSTO.src.view;

import dao.ProdutoDAO;
import dao.VendaDAO;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.ItemVenda;
import model.Produto;
import model.Venda;

public class TelaVenda extends JFrame {

    private JComboBox<String> comboProdutos;

    private JTextField txtQuantidade;

    private JButton btnAdicionar;
    private JButton btnFinalizar;

    private JTable tabela;

    private DefaultTableModel modelo;

    private JLabel lblTotal;

    private List<Produto> produtos;

    private List<ItemVenda> itensVenda;

    private double total = 0;

    public TelaVenda() {

        setTitle("Sistema de Vendas");

        setSize(700, 500);

        setLayout(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        produtos = new ProdutoDAO().listarProdutos();

        itensVenda = new ArrayList<>();

        JLabel lblProduto = new JLabel("Produto:");
        lblProduto.setBounds(20, 20, 100, 25);
        add(lblProduto);

        comboProdutos = new JComboBox<>();

        for (Produto p : produtos) {
            comboProdutos.addItem(p.getDescricao());
        }

        comboProdutos.setBounds(100, 20, 200, 25);
        add(comboProdutos);

        JLabel lblQuantidade = new JLabel("Quantidade:");
        lblQuantidade.setBounds(320, 20, 100, 25);
        add(lblQuantidade);

        txtQuantidade = new JTextField();
        txtQuantidade.setBounds(420, 20, 100, 25);
        add(txtQuantidade);

        btnAdicionar = new JButton("Adicionar");
        btnAdicionar.setBounds(540, 20, 120, 25);
        add(btnAdicionar);

        modelo = new DefaultTableModel();

        modelo.addColumn("Produto");
        modelo.addColumn("Quantidade");
        modelo.addColumn("Subtotal");

        tabela = new JTable(modelo);

        JScrollPane scroll = new JScrollPane(tabela);

        scroll.setBounds(20, 80, 640, 250);

        add(scroll);

        lblTotal = new JLabel("Total: R$ 0.00");
        lblTotal.setBounds(20, 350, 200, 30);
        add(lblTotal);

        btnFinalizar = new JButton("Finalizar Venda");
        btnFinalizar.setBounds(500, 350, 160, 40);
        add(btnFinalizar);

        // ADICIONAR ITEM
        btnAdicionar.addActionListener(e -> {

            int indice = comboProdutos.getSelectedIndex();

            Produto produto = produtos.get(indice);

            int quantidade =
                    Integer.parseInt(txtQuantidade.getText());

            double subtotal =
                    produto.getPrecoUnitario() * quantidade;

            ItemVenda item = new ItemVenda();

            item.setProduto(produto);
            item.setQuantidade(quantidade);
            item.setSubtotal(subtotal);

            itensVenda.add(item);

            modelo.addRow(new Object[]{

                    produto.getDescricao(),
                    quantidade,
                    subtotal
            });

            total += subtotal;

            lblTotal.setText("Total: R$ " + total);

            txtQuantidade.setText("");
        });

        // FINALIZAR VENDA
        btnFinalizar.addActionListener(e -> {

            Venda venda = new Venda();

            venda.setDataVenda(new Date());

            venda.setValorTotal(total);

            VendaDAO dao = new VendaDAO();

            dao.salvarVenda(venda, itensVenda);

            JOptionPane.showMessageDialog(
                    null,
                    "Venda realizada com sucesso!"
            );

            dispose();

            new TelaVenda();
        });

        setLocationRelativeTo(null);

        setVisible(true);
    }
}