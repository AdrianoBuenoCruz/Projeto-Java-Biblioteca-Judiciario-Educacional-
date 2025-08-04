/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package modelos;
import java.util.ArrayList;

public interface ICadastroLivrosCRUD {
    ArrayList<Livros> obterListaDeLivros() throws Exception;
    void incluir(Livros livro) throws Exception;
    void alterar(Livros livro) throws Exception;
}

