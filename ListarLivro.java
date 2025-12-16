
package ProjetoLivro.BANCO;

import ProjetoLivro.Livro;
import java.sql.*;
import java.util.ArrayList;

public class ListarLivro {

    public static ArrayList<Livro> listarLivro(Connection conexao) {

        ArrayList<Livro> livros = new ArrayList<>();
        String sql = "SELECT * FROM livros";

        try (Statement stmt = conexao.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Livro livro = new Livro(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("autor")
                );
                livros.add(livro);
            }

        } catch (SQLException error) {
            System.err.println("Erro ao listar livros: " + error.getMessage());
        }

        return livros;
    }
}
