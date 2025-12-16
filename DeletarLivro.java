/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProjetoLivro.BANCO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *
 * @author DHEIVERODRIGUESFUCK
 */
public class DeletarLivro {
    
    public static void deletarLivro(Connection conexao, int id) throws SQLException {
        String sql = "DELETE FROM clientes WHERE id = ?";

        try (PreparedStatement pstmt = conexao.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int linhasDeletadas = pstmt.executeUpdate();

            if (linhasDeletadas == 0) {

                System.out.println("Cliente não encontrado!");
            } else {
                System.err.println("Cliente deletado com sucesso!");
            }
        } catch (SQLException error) {
            System.err.println("Error " + error.getMessage());
        }
    }
}

