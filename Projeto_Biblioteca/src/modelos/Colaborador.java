/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modelos;

/**
 *
 * @author wo775
 */
public class Colaborador {

   
    private String nomeCompleto = "";
    private String email = "";
    private String cpf = "";
    private String telefone = "";
    private String matricula = "";
    private String endereco = "";
private String cargo ="";
  private String status="";  

// Construtor vazio
    public Colaborador() {
    }

    // Construtor com parâmetros
   public Colaborador(String nomeCompleto, String email, String cpf, String telefone, String matricula, String endereco,String cargo,String status) {
    this.nomeCompleto = nomeCompleto;
    this.email = email;
    this.cpf = cpf;
    this.telefone = telefone;
    this.matricula = matricula;
    this.endereco = endereco;
this.cargo= cargo;
  this.status= status; 
   
   }


// Método getNome atualizado

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    public void setNomeCompleto(String nomeCompleto) {
        this.nomeCompleto = nomeCompleto;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Colaborador{" + "nomeCompleto=" + nomeCompleto + ", email=" + email + ", cpf=" + cpf + ", telefone=" + telefone + ", matricula=" + matricula + ", endereco=" + endereco + ", cargo=" + cargo + ", status=" + status + '}';
    }

    
    }

   
   





