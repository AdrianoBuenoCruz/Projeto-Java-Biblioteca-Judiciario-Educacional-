/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ferramentas;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBD {
    private static Connection conexao = null;

    private ConexaoBD() {}

    public static Connection getConexao() throws Exception {
        try {
            if (conexao == null || conexao.isClosed()) {
                String driver = "org.postgresql.Driver";
                String url = "jdbc:postgresql://localhost:5432/biblioteca";
                String user = "postgres";
                String password = "123";

                // Carregar o driver
                Class.forName(driver);
                // Estabelecer conexão
                conexao = DriverManager.getConnection(url, user, password);
                System.out.println("Conexão estabelecida com sucesso!");
            }
        } catch (ClassNotFoundException e) {
            throw new Exception("Erro ao carregar o driver do banco: " + e.getMessage());
        } catch (SQLException e) {
            throw new Exception("Erro ao conectar ao banco de dados: " + e.getMessage());
        }
        return conexao;
    }
}