package br.com.joaquim.biblioteca.service;

import br.com.joaquim.biblioteca.domain.Cliente;
import br.com.joaquim.biblioteca.domain.Funcionario;
import br.com.joaquim.biblioteca.domain.Livro;
import br.com.joaquim.biblioteca.repository.BibliotecaRepository;

public class BibliotecaService {

    private BibliotecaRepository bibliotecaRepo;

     public BibliotecaService(BibliotecaRepository repository) {
         this.bibliotecaRepo = repository;
     }

    public void listarLivros() {
        bibliotecaRepo.listarLivros();
    }

    public void listarClientes() {
        bibliotecaRepo.listarClientes();
    }

    public void listarFuncionarios() {
        bibliotecaRepo.listarFuncionarios();
    }

    public void cadastrarLivro(String Nome, String Genero, double precoEmprestimo){
        if(Nome == null || Nome.isEmpty() || Genero == null || Genero.isEmpty()){
            System.out.println("Livro invalido, tente inserir as informações novamente. . . ");
            return;
        }

        Livro livro = new Livro(Nome, Genero, precoEmprestimo);
        bibliotecaRepo.salvarLivro(livro);
    }

    public void cadastrarCliente(String Nome, String CPF, String DataNasc){
        if(Nome == null || Nome.isEmpty() || CPF == null || CPF.isEmpty() || CPF.length() < 11 || DataNasc == null || DataNasc.isEmpty()){
            System.out.println("Cliente invalido, tente inserir as informações novamente. . . ");
            return;
        }

        Cliente cliente = new Cliente(Nome, CPF, DataNasc);
        bibliotecaRepo.salvarCliente(cliente);
    }

    public void cadastrarFuncionario(String Nome, String CPF, String DataNasc, String Cargo, double Salario){
        if(Nome == null || Nome.isEmpty() || CPF == null || CPF.isEmpty() || DataNasc == null || DataNasc.isEmpty() || Cargo == null || Cargo.isEmpty() || Salario == 0){
            System.out.println("Funcionario invalido, tente inserir as informações novamente. . . ");
            return;
        }

        Funcionario funcionario = new Funcionario(Nome, CPF, DataNasc, Cargo, Salario);
        bibliotecaRepo.salvarFuncionario(funcionario);
    }

    public boolean deletarCliente(String Cpf) {
        if (Cpf == null || Cpf.length() < 11) {
            System.out.println("CPF inválido para exclusão!");
            return false;
        }
        return bibliotecaRepo.excluirClientePorCpf(Cpf);
    }

    public boolean deletarFuncionario(String Cpf) {
        if (Cpf == null || Cpf.length() < 11) {
            System.out.println("CPF inválido para exclusão!");
            return false;
        }
        return bibliotecaRepo.excluirFuncionarioPorCpf(Cpf);
    }

    public boolean deletarLivro(String NomeLivro) {
        if (NomeLivro == null || NomeLivro.isEmpty()) {
            System.out.println("Nome do livro inválido para exclusão!");
            return false;
        }
        return bibliotecaRepo.excluirLivroPorNome(NomeLivro);
    }
}
