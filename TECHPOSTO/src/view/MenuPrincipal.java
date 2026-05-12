package TECHPOSTO.src.view;

import javax.swing.*;

public class MenuPrincipal extends JFrame {

    private JButton btnProdutos;
    private JButton btnVendas;
    private JButton btnSair;
    private JButton btnRelatorio;

    public MenuPrincipal() {

        setTitle("Sistema Comercial");

        setSize(400, 300);

        setLayout(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel titulo = new JLabel("MENU PRINCIPAL");

        titulo.setBounds(120, 30, 200, 30);

        add(titulo);

        // BOTÃO PRODUTOS
        btnProdutos = new JButton("Produtos");

        btnProdutos.setBounds(100, 80, 180, 40);

        add(btnProdutos);

        // BOTÃO VENDAS
        btnVendas = new JButton("Vendas");

        btnVendas.setBounds(100, 140, 180, 40);

        add(btnVendas);

        btnRelatorio = new JButton("Relatórios");

btnRelatorio.setBounds(100, 200, 180, 40);

add(btnRelatorio);

        // BOTÃO SAIR
        btnSair = new JButton("Sair");

        btnSair.setBounds(100, 260, 180, 40);
        add(btnSair);

        // ABRIR TELA PRODUTOS
        btnProdutos.addActionListener(e -> {

            new TelaProduto();
        });

        // ABRIR TELA VENDAS
        btnVendas.addActionListener(e -> {

            new TelaVenda();
        });
        // ABRIR TELA RELA
        btnRelatorio.addActionListener(e -> {

            new TelaRelatorio();
        });

        // SAIR
        btnSair.addActionListener(e -> {

            System.exit(0);
        });

        setLocationRelativeTo(null);

        setVisible(true);
    }
}