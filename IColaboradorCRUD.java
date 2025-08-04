/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package modelos;
import java.util.ArrayList;
/**
 *
 * @author ejmcc
 */
import java.util.ArrayList;

public interface IColaboradorCRUD {
    void incluir(Colaborador colaborador) throws Exception;
     void alterar(Colaborador colaborador) throws Exception;
    void excluir (Colaborador colaborador) throws Exception;
    ArrayList<Colaborador> obterListaDeColaboradores() throws Exception;




}
