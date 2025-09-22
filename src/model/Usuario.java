
package model;

import java.time.LocalDate;


public class Usuario {
    private int id;
    private String nome;
    private String cpf;
    private LocalDate nascimento;

    public Usuario( String nome, String cpf, LocalDate nascimento) {
        
        
        this.nome = nome;
        this.cpf = cpf;
        this.nascimento = nascimento;
    }

    /*public int getId() {
        return id;
    }*/

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public LocalDate getNascimento() {
        return nascimento;
    }

   /* public void setId(int id) {
        this.id = id;
    }*/

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

   public void setNascimento(LocalDate nascimento) {
        this.nascimento = nascimento;
    }
    
    
}
