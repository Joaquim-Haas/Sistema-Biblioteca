package br.com.joaquim.biblioteca.test;

import br.com.joaquim.biblioteca.domain.Cliente;
import br.com.joaquim.biblioteca.domain.Funcionario;
import br.com.joaquim.biblioteca.domain.Livro;
import br.com.joaquim.biblioteca.repository.BibliotecaRepository;

public class BibliotecaTest03 {
    public static void main(String[] args) {
        //teste para listar
        BibliotecaRepository BibliotecaRepo = new BibliotecaRepository();

        BibliotecaRepo.listarLivros();
        BibliotecaRepo.listarClientes();
        BibliotecaRepo.listarFuncionarios();

        Funcionario funcionario = new Funcionario("Roronoa Zoro", "59235493-49", "10/03/2001", "Espadachim", 9850.50);
        BibliotecaRepo.salvarFuncionario(funcionario);

        Cliente cliente = new Cliente("Spike Spiegel", "645.124.231-49", "10/08/1981");
        BibliotecaRepo.salvarCliente(cliente);

        Livro livro = new Livro("Fire Force", "Ação, SCI-FI", 45);
        BibliotecaRepo.salvarLivro(livro);

        BibliotecaRepo.listarLivros();
        BibliotecaRepo.listarClientes();
        BibliotecaRepo.listarFuncionarios();
    }
}
