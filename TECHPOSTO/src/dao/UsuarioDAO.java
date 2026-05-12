package TECHPOSTO.src.dao;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UsuarioDAO {

    private final String URL =
            "jdbc:mysql://localhost:3306/posto";

    private final String USER = "root";

    private final String PASSWORD = "Luiz21112007";

    // AUTENTICAR USUÁRIO
    public String autenticar(String login, String senha) {

        String sql =
                "SELECT perfil FROM usuarios WHERE login = ? AND senha = ?";

        try {

            Connection conn =
                    DriverManager.getConnection(
                            URL,
                            USER,
                            PASSWORD
                    );

            PreparedStatement stmt =
                    conn.prepareStatement(sql);

            stmt.setString(1, login);

            stmt.setString(2, senha);

            ResultSet rs =
                    stmt.executeQuery();

            if (rs.next()) {

                return rs.getString("perfil");
            }

            rs.close();

            stmt.close();

            conn.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }
}

