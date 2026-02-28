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
        if(Nome == null || Nome.isEmpty() || CPF == null || CPF.length() != 11 || DataNasc == null || DataNasc.isEmpty()){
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

    public void editarLivro(int Escolha, String livroNomeBusca, String novoValor){
        Livro L = bibliotecaRepo.buscaLivroPorNome(livroNomeBusca);

        if(L == null){
            System.out.println("LIVRO NÃO ENCONTRADO. . .\n");
            return;
        }

        switch (Escolha){
            case 1:
                L.setNome(novoValor);
                System.out.println("Novo nome inserido no Livro.");
                break;

            case 2:
                L.setGenero(novoValor);
                System.out.println("Novo genero inserido no Livro.");
                break;

            case 3:
                L.setPrecoEmprestimo(Double.parseDouble(novoValor));
                System.out.println("Novo preco de emprestimo inserido no Livro.");
                break;

            default:
                System.out.println("Invalido, tente escolher do 1 ao 3. . .");
        }
    }

    public void editarCliente(int Escolha, String cpfClienteBusca, String novoValor){
        Cliente Cl = bibliotecaRepo.buscaClientePorCpf(cpfClienteBusca);

        if(Cl == null){
            System.out.println("CLIENTE NÃO ENCONTRADO. . .\n");
            return;
        }

        switch (Escolha){
            case 1:
                Cl.setNome(novoValor);
                System.out.println("Novo nome inserido no Cliente.");
                break;

            case 2:
                Cl.setCpf(novoValor);
                System.out.println("Novo CPF inserido no Cliente.");
                break;

            case 3:
                Cl.setDataNascimento(novoValor);
                System.out.println("Nova data de nascimento inserida no cliente.");
                break;

            default:
                System.out.println("Invalido, tente escolher do 1 ao 3. . .");
        }
    }

    public void editarFuncionario(int Escolha, String cpfFuncionarioBusca, String novoValor){
        Funcionario Fnc = bibliotecaRepo.buscaFuncionarioPorCpf(cpfFuncionarioBusca);

        if(Fnc == null){
            System.out.println("FUNCIONARIO NÃO ENCONTRADO. . .\n");
            return;
        }

        switch (Escolha){
            case 1:
                Fnc.setNome(novoValor);
                System.out.println("Novo nome inserido no funcionario.");
                break;

            case 2:
                Fnc.setCpf(novoValor);
                System.out.println("Novo CPF inserido no funcionario.");
                break;

            case 3:
                Fnc.setDataNascimento(novoValor);
                System.out.println("Nova data de nascimento inserida no funcionario.");
                break;

            case 4:
                Fnc.setCargo(novoValor);
                System.out.println("Novo cargo modificado no funcionario.");
                break;

            case 5:
                Fnc.setSalario(Double.parseDouble(novoValor));
                System.out.println("Novo salario no funcionario.");
                break;

            default:
                System.out.println("Invalido, tente escolher do 1 ao 5. . .");
        }
    }

    public boolean deletarLivro(String NomeLivro) {
        if (NomeLivro == null || NomeLivro.isEmpty()) {
            System.out.println("Nome do livro inválido para exclusão!");
            return false;
        }
        return bibliotecaRepo.excluirLivroPorNome(NomeLivro);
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

    public boolean deletarTudo(){
         System.out.println("Limpando base de dados. . .");

         return bibliotecaRepo.deletarTudo();
    }
}
