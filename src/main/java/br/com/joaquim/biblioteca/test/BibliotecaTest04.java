package br.com.joaquim.biblioteca.test;

import br.com.joaquim.biblioteca.domain.Cliente;
import br.com.joaquim.biblioteca.domain.Funcionario;
import br.com.joaquim.biblioteca.domain.Livro;
import br.com.joaquim.biblioteca.repository.BibliotecaRepository;

public class BibliotecaTest04 {
    public static void main(String[] args) {
        //teste para remover
        BibliotecaRepository BibliotecaRepo = new BibliotecaRepository();

        Funcionario funcionario = new Funcionario("Roronoa Zoro", "65923549349", "10/03/2001", "Espadachim", 9850.50);
        BibliotecaRepo.salvarFuncionario(funcionario);

        Cliente cliente = new Cliente("Spike Spiegel", "64512423149", "10/08/1981");
        BibliotecaRepo.salvarCliente(cliente);

        Livro livro = new Livro("Fire Force", "Ação, SCI-FI", 45);
        BibliotecaRepo.salvarLivro(livro);

        BibliotecaRepo.listarLivros();
        BibliotecaRepo.listarClientes();
        BibliotecaRepo.listarFuncionarios();

        System.out.println("------------------------------------");

        BibliotecaRepo.excluirFuncionarioPorCpf("45346453656546454");
        BibliotecaRepo.excluirFuncionarioPorCpf("55923549349"); //CPF do Zoro - Funcionario

        BibliotecaRepo.excluirClientePorCpf("645124367149789");
        BibliotecaRepo.excluirClientePorCpf("64512423149"); //CPF do Spike Spiegel - Cliente

        BibliotecaRepo.excluirLivroPorNome("Fire fghhfghfgForce");
        BibliotecaRepo.excluirLivroPorNome("Fire Force"); //Livro a ser excluido - Livro

        BibliotecaRepo.listarLivros();
        BibliotecaRepo.listarClientes();
        BibliotecaRepo.listarFuncionarios();

    }

}
