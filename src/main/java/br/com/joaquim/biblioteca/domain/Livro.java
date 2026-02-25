package br.com.joaquim.biblioteca.domain;

public class Livro {
    private String nome;
    private String genero;
    private double precoEmprestimo;

    public Livro(String Nome, String Genero, double PrecoEmprestimo){
        this.nome = Nome;
        this.genero = Genero;
        this.precoEmprestimo = PrecoEmprestimo;
    }

    public void imprimir(){
        System.out.println("Nome: " + this.nome);
        System.out.println("Genero: " + this.genero);
        System.out.println("Preco empréstimo: R$" + this.precoEmprestimo);
        System.out.println("\n");
    }

    @Override
    public String toString() {
        return "Livro{" +
                "nome='" + nome + '\'' +
                ", genero='" + genero + '\'' +
                ", precoEmprestimo=" + precoEmprestimo +
                '}';
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public double getPrecoEmprestimo() {
        return precoEmprestimo;
    }

    public void setPrecoEmprestimo(double precoEmprestimo) {
        this.precoEmprestimo = precoEmprestimo;
    }
}
