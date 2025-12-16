/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProjetoLivro.BANCO;

import java.sql.Connection;
import java.sql.Statement;


public class CriarTabela {

    public static void criarTabelaLivro(Connection conexao) {
        String sql = "CREATE TABLE IF NOT EXISTS clientes("
                + "id INTEGER PRIMARY KEY AUTOINCREMENt,"
                + "titulo TEXT NOT NULL,"
                + "autor TEXT NOT NULL)";

        try (Statement stmt = conexao.createStatement()) {
            stmt.execute(sql);
            System.out.println("Tabela cliente criada ou já existente.");
        } catch (Exception error) {
            System.out.println("Erro ao criar tabela: " + error.getMessage());
        }
    }
}
