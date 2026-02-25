package br.com.joaquim.biblioteca.domain;

public abstract class Pessoa {

    private String nome;
    private String cpf;
    private String dataNascimento;

    public Pessoa(String Nome, String CPF, String DataNascimento){
        this.nome = Nome;
        this.cpf = CPF;
        this.dataNascimento = DataNascimento;
    }

    public void imprimir(){
        System.out.println("Nome: " + this.nome);
        System.out.println("CPF: " + this.cpf);
        System.out.println("Data de Nascimento: " + this.dataNascimento);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(String dataNascimento) {
        this.dataNascimento = dataNascimento;
    }
}
