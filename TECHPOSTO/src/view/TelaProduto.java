package TECHPOSTO.src.view;

import dao.ProdutoDAO;
import model.Produto;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.util.List;

public class TelaProduto extends JFrame {

    private JTextField txtId;
    private JTextField txtDescricao;
    private JTextField txtPreco;
    private JTextField txtEstoque;
    private JTextField txtPesquisar;

    private JButton btnSalvar;
    private JButton btnAtualizar;
    private JButton btnExcluir;
    private JButton btnPesquisar;

    private JTable tabela;

    private DefaultTableModel modelo;

    public TelaProduto() {

        setTitle("Cadastro de Produtos");

        setSize(800, 500);

        setLayout(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // ID
        JLabel lblId = new JLabel("ID:");
        lblId.setBounds(20, 20, 100, 25);
        add(lblId);

        txtId = new JTextField();
        txtId.setBounds(120, 20, 100, 25);
        txtId.setEditable(false);
        add(txtId);

        // DESCRIÇÃO
        JLabel lblDescricao = new JLabel("Descrição:");
        lblDescricao.setBounds(20, 60, 100, 25);
        add(lblDescricao);

        txtDescricao = new JTextField();
        txtDescricao.setBounds(120, 60, 200, 25);
        add(txtDescricao);

        // PREÇO
        JLabel lblPreco = new JLabel("Preço:");
        lblPreco.setBounds(20, 100, 100, 25);
        add(lblPreco);

        txtPreco = new JTextField();
        txtPreco.setBounds(120, 100, 200, 25);
        add(txtPreco);

        // ESTOQUE
        JLabel lblEstoque = new JLabel("Estoque:");
        lblEstoque.setBounds(20, 140, 100, 25);
        add(lblEstoque);

        txtEstoque = new JTextField();
        txtEstoque.setBounds(120, 140, 200, 25);
        add(txtEstoque);

        // PESQUISAR
        JLabel lblPesquisar = new JLabel("Pesquisar:");
        lblPesquisar.setBounds(400, 20, 100, 25);
        add(lblPesquisar);

        txtPesquisar = new JTextField();
        txtPesquisar.setBounds(480, 20, 180, 25);
        add(txtPesquisar);

        btnPesquisar = new JButton("Buscar");
        btnPesquisar.setBounds(670, 20, 90, 25);
        add(btnPesquisar);

        // BOTÃO SALVAR
        btnSalvar = new JButton("Salvar");
        btnSalvar.setBounds(20, 200, 120, 35);
        add(btnSalvar);

        // BOTÃO ATUALIZAR
        btnAtualizar = new JButton("Atualizar");
        btnAtualizar.setBounds(160, 200, 120, 35);
        add(btnAtualizar);

        // BOTÃO EXCLUIR
        btnExcluir = new JButton("Excluir");
        btnExcluir.setBounds(300, 200, 120, 35);
        add(btnExcluir);

        // TABELA
        modelo = new DefaultTableModel();

        modelo.addColumn("ID");
        modelo.addColumn("Descrição");
        modelo.addColumn("Preço");
        modelo.addColumn("Estoque");

        tabela = new JTable(modelo);

        JScrollPane scroll = new JScrollPane(tabela);

        scroll.setBounds(20, 270, 740, 150);

        add(scroll);

        carregarTabela();

        // SALVAR
        btnSalvar.addActionListener(e -> {

            // VALIDAÇÃO DESCRIÇÃO
            if (txtDescricao.getText().isEmpty()) {
        
                JOptionPane.showMessageDialog(
                        null,
                        "Digite a descrição!"
                );
        
                return;
            }
        
            try {
        
                double preco =
                        Double.parseDouble(txtPreco.getText());
        
                int estoque =
                        Integer.parseInt(txtEstoque.getText());
        
                // VALIDAÇÃO NEGATIVA
                if (preco < 0 || estoque < 0) {
        
                    JOptionPane.showMessageDialog(
                            null,
                            "Preço e estoque não podem ser negativos!"
                    );
        
                    return;
                }
        
                Produto produto = new Produto();
        
                produto.setDescricao(
                        txtDescricao.getText()
                );
        
                produto.setPrecoUnitario(preco);
        
                produto.setEstoqueQtd(estoque);
        
                ProdutoDAO dao = new ProdutoDAO();
        
                dao.salvar(produto);
        
                JOptionPane.showMessageDialog(
                        null,
                        "Produto salvo!"
                );
        
                limparCampos();
        
                carregarTabela();
        
            } catch (NumberFormatException ex) {
        
                JOptionPane.showMessageDialog(
                        null,
                        "Preço ou estoque inválido!"
                );
            }
        });

        // ATUALIZAR
        btnAtualizar.addActionListener(e -> {

            if (txtDescricao.getText().isEmpty()) {
        
                JOptionPane.showMessageDialog(
                        null,
                        "Digite a descrição!"
                );
        
                return;
            }
        
            try {
        
                double preco =
                        Double.parseDouble(txtPreco.getText());
        
                int estoque =
                        Integer.parseInt(txtEstoque.getText());
        
                if (preco < 0 || estoque < 0) {
        
                    JOptionPane.showMessageDialog(
                            null,
                            "Preço e estoque não podem ser negativos!"
                    );
        
                    return;
                }
        
                Produto produto = new Produto();
        
                produto.setId(
                        Integer.parseInt(txtId.getText())
                );
        
                produto.setDescricao(
                        txtDescricao.getText()
                );
        
                produto.setPrecoUnitario(preco);
        
                produto.setEstoqueQtd(estoque);
        
                ProdutoDAO dao = new ProdutoDAO();
        
                dao.atualizar(produto);
        
                JOptionPane.showMessageDialog(
                        null,
                        "Produto atualizado!"
                );
        
                limparCampos();
        
                carregarTabela();
        
            } catch (NumberFormatException ex) {
        
                JOptionPane.showMessageDialog(
                        null,
                        "Preço ou estoque inválido!"
                );
            }
        });

        // EXCLUIR
        btnExcluir.addActionListener(e -> {

            int id =
                    Integer.parseInt(txtId.getText());

            ProdutoDAO dao = new ProdutoDAO();

            dao.excluir(id);

            JOptionPane.showMessageDialog(
                    null,
                    "Produto excluído!"
            );

            limparCampos();

            carregarTabela();
        });

        // PESQUISAR
        btnPesquisar.addActionListener(e -> {

            modelo.setRowCount(0);

            ProdutoDAO dao = new ProdutoDAO();

            List<Produto> lista =
                    dao.pesquisarProdutos(
                            txtPesquisar.getText()
                    );

            for (Produto p : lista) {

                modelo.addRow(new Object[]{

                        p.getId(),
                        p.getDescricao(),
                        p.getPrecoUnitario(),
                        p.getEstoqueQtd()
                });
            }
        });

        // CLICAR NA TABELA
        tabela.getSelectionModel().addListSelectionListener(e -> {

            int linha = tabela.getSelectedRow();

            if (linha != -1) {

                txtId.setText(
                        tabela.getValueAt(linha, 0).toString()
                );

                txtDescricao.setText(
                        tabela.getValueAt(linha, 1).toString()
                );

                txtPreco.setText(
                        tabela.getValueAt(linha, 2).toString()
                );

                txtEstoque.setText(
                        tabela.getValueAt(linha, 3).toString()
                );
            }
        });

        setLocationRelativeTo(null);

        setVisible(true);
    }

    // CARREGAR TABELA
    private void carregarTabela() {

        modelo.setRowCount(0);

        ProdutoDAO dao = new ProdutoDAO();

        List<Produto> lista = dao.listarProdutos();

        for (Produto p : lista) {

            modelo.addRow(new Object[]{

                    p.getId(),
                    p.getDescricao(),
                    p.getPrecoUnitario(),
                    p.getEstoqueQtd()
            });
        }
    }

    // LIMPAR CAMPOS
    private void limparCampos() {

        txtId.setText("");
        txtDescricao.setText("");
        txtPreco.setText("");
        txtEstoque.setText("");
    }
}