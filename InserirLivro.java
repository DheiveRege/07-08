/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProjetoLivro.BANCO;

import java.sql.Connection;
import java.sql.PreparedStatement;

/**
 *
 * @author DHEIVERODRIGUESFUCK
 */
public class InserirLivro {

    public static void inserLivro(Connection conexao, String titulo, String autor) {
        String sql = "INSERT INTO clientes (nome, email) VALUES (?, ?)";

        try (PreparedStatement pstm = conexao.prepareStatement(sql)) {
            pstm.setString(1, titulo);
            pstm.setString(2, autor);
            pstm.executeUpdate();
            System.out.println("Cliente inserido com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro ao inserir cliente1");
        }
    }

}
