package TECHPOSTO.src.view;

import dao.UsuarioDAO;

import javax.swing.*;

import java.awt.*;

public class TelaLogin extends JFrame {

    private JTextField txtLogin;

    private JPasswordField txtSenha;

    private JButton btnEntrar;

    public TelaLogin() {

        setTitle("Login - PostoTech");

        setSize(350, 200);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new GridLayout(3, 2, 10, 10));

        // LOGIN
        add(new JLabel("Login:"));

        txtLogin = new JTextField();

        add(txtLogin);

        // SENHA
        add(new JLabel("Senha:"));

        txtSenha = new JPasswordField();

        add(txtSenha);

        // BOTÃO
        btnEntrar = new JButton("Entrar");

        add(new JLabel(""));

        add(btnEntrar);

        // EVENTO LOGIN
        btnEntrar.addActionListener(e -> logar());

        setLocationRelativeTo(null);

        setVisible(true);
    }

    // MÉTODO LOGIN
    private void logar() {

        String login =
                txtLogin.getText();

        String senha =
                new String(txtSenha.getPassword());

        UsuarioDAO dao =
                new UsuarioDAO();

        String perfil =
                dao.autenticar(login, senha);

        // LOGIN CORRETO
        if (perfil != null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Bem-vindo! Perfil: " + perfil
            );

            // ADMIN
            if (perfil.equals("ADM")) {

                new MenuPrincipal();

            } else {

                // FRENTISTA
                new TelaVenda();
            }

            dispose();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Usuário ou senha incorretos!"
            );
        }
    }
}