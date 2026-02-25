package br.com.joaquim.biblioteca.test;


import br.com.joaquim.biblioteca.domain.Cliente;
import br.com.joaquim.biblioteca.domain.Funcionario;
import br.com.joaquim.biblioteca.domain.Livro;
import br.com.joaquim.biblioteca.domain.Pessoa;

public class BibliotecaTest01 {
    public static void main(String[] args) {
        //teste para as classes Funcionario e Cliente.
        Pessoa f1 = new Funcionario("Joaquim", "059.595.343-41", "17/06/2005", "Desenvolvedor", 3128);
        Pessoa c1 = new Cliente("Pedro", "192.548.908-49", "28/02/2005");

        f1.imprimir();
        c1.imprimir();

        Livro livro = new Livro("Fire force", "Manga", 19);
        System.out.println(livro.toString());
    }
}
