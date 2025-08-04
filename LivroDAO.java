package persistencia;

import ferramentas.ConexaoBD;
import modelos.Livros;

import java.sql.*;
import java.util.ArrayList;

public class LivroDAO {

    // Adicionar um livro ao banco de dados
    public void incluir(Livros livro) throws Exception {
        String sql = "INSERT INTO livros (titulo, autor, editora, exemplar, edicao, ano_publicacao, area_adiv) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = ConexaoBD.getConexao();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, livro.getTitulo());
            stmt.setString(2, livro.getAutor());
            stmt.setString(3, livro.getEditora());
            stmt.setString(4, livro.getExemplar());
            stmt.setInt(5, livro.getEdicao());
            stmt.setInt(6, livro.getAnoPublicacao());
            stmt.setString(7, livro.getAreaAdiv());

            int linhasAfetadas = stmt.executeUpdate();
            if (linhasAfetadas > 0) {
                System.out.println("Livro inserido com sucesso!");
            } else {
                throw new Exception("Erro ao incluir o livro: Nenhum registro foi inserido.");
            }
        } catch (SQLException e) {
            throw new Exception("Erro ao incluir livro: " + e.getMessage(), e);
        }
    }

    // Alterar os dados de um livro
    public void alterar(Livros livro) throws Exception {
        String sql = "UPDATE livros SET titulo = ?, autor = ?, editora = ?, edicao = ?, " +
                     "ano_publicacao = ?, area_adiv = ? WHERE exemplar = ?";
        try (Connection con = ConexaoBD.getConexao();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, livro.getTitulo());
            stmt.setString(2, livro.getAutor());
            stmt.setString(3, livro.getEditora());
            stmt.setInt(4, livro.getEdicao());
            stmt.setInt(5, livro.getAnoPublicacao());
            stmt.setString(6, livro.getAreaAdiv());
            stmt.setString(7, livro.getExemplar());

            int linhasAfetadas = stmt.executeUpdate();
            if (linhasAfetadas > 0) {
                System.out.println("Livro atualizado com sucesso!");
            } else {
                throw new Exception("Erro ao atualizar o livro: Nenhum registro foi modificado.");
            }
        } catch (SQLException e) {
            throw new Exception("Erro ao alterar livro: " + e.getMessage(), e);
        }
    }

    // Excluir um livro do banco de dados
    public void excluir(String exemplar) throws Exception {
        String sql = "DELETE FROM livros WHERE exemplar = ?";
        try (Connection con = ConexaoBD.getConexao();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, exemplar);

            int linhasAfetadas = stmt.executeUpdate();
            if (linhasAfetadas > 0) {
                System.out.println("Livro excluído com sucesso!");
            } else {
                throw new Exception("Erro ao excluir o livro: Nenhum registro foi encontrado para exclusão.");
            }
        } catch (SQLException e) {
            throw new Exception("Erro ao excluir livro: " + e.getMessage(), e);
        }
    }

    // Obter lista de todos os livros no banco de dados
    public ArrayList<Livros> obterListaDeLivros() throws Exception {
        String sql = "SELECT * FROM livros";
        ArrayList<Livros> lista = new ArrayList<>();

        try (Connection con = ConexaoBD.getConexao();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Livros livro = new Livros(
                        rs.getString("titulo"),
                        rs.getString("autor"),
                        rs.getString("editora"),
                        rs.getString("exemplar"),
                        rs.getInt("edicao"),
                        rs.getInt("ano_publicacao"),
                        rs.getString("area_adiv")
                );
                lista.add(livro); // Corrigido o uso da variável correta
            }
        } catch (SQLException e) {
            throw new Exception("Erro ao obter lista de livros: " + e.getMessage(), e);
        }
        return lista;
    }
}