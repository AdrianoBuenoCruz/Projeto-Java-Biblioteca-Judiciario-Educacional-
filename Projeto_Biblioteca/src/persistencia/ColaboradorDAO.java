/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;


import ferramentas.ConexaoBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import modelos.Colaborador;
import modelos.IColaboradorCRUD;

public class ColaboradorDAO implements IColaboradorCRUD {

    @Override
    public void incluir(Colaborador colaborador) throws Exception {
        String sql = "INSERT INTO colaboradores (nome_completo, email, cpf, telefone, matricula, cargo, status, endereco) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = ConexaoBD.getConexao();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, colaborador.getNomeCompleto());
            stmt.setString(2, colaborador.getEmail());
            stmt.setString(3, colaborador.getCpf());
            stmt.setString(4, colaborador.getTelefone());
            stmt.setString(5, colaborador.getMatricula());
            stmt.setString(6, colaborador.getEndereco());
            stmt.setString(7, colaborador.getCargo());
           stmt.setString(8, colaborador.getStatus());

            stmt.executeUpdate();
        } catch (Exception e) {
            throw new Exception("Erro ao incluir colaborador: " + e.getMessage());
        }
    }

    @Override
    public void alterar(Colaborador colaborador) throws Exception {
        String sql = "UPDATE colaboradores SET nome_completo = ?, email = ?, cpf = ?, telefone = ?, endereco = ?, cargo = ?, status = ? " +
                     "WHERE matricula = ?";
        try (Connection con = ConexaoBD.getConexao();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, colaborador.getNomeCompleto());
            stmt.setString(2, colaborador.getEmail());
            stmt.setString(3, colaborador.getCpf());
            stmt.setString(4, colaborador.getTelefone());
            stmt.setString(5, colaborador.getEndereco());
            stmt.setString(6, colaborador.getCargo());
            stmt.setString(7, colaborador.getStatus());
            stmt.setString(8, colaborador.getMatricula());

            stmt.executeUpdate();
        } catch (Exception e) {
            throw new Exception("Erro ao alterar colaborador: " + e.getMessage());
        }
    }

    @Override
    public void excluir(Colaborador colaborador) throws Exception {
        String sql = "DELETE FROM colaboradores WHERE matricula = ?";
        try (Connection con = ConexaoBD.getConexao();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, colaborador.getMatricula());
            stmt.executeUpdate();
        } catch (Exception e) {
            throw new Exception("Erro ao excluir colaborador: " + e.getMessage());
        }
    }

    @Override
    public ArrayList<Colaborador> obterListaDeColaboradores() throws Exception {
        String sql = "SELECT * FROM colaboradores";
        ArrayList<Colaborador> lista = new ArrayList<>();

        try (Connection con = ConexaoBD.getConexao();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Colaborador colaborador = new Colaborador(
                        rs.getString("nome_completo"),
                        rs.getString("email"),
                        rs.getString("cpf"),
                        rs.getString("telefone"),
                        rs.getString("matricula"),
                        rs.getString("endereco"),
                        rs.getString("cargo"),
                        rs.getString("status")
                );
                lista.add(colaborador);
            }
        } catch (Exception e) {
            throw new Exception("Erro ao obter lista de colaboradores: " + e.getMessage());
        }
        return lista;
    }
}