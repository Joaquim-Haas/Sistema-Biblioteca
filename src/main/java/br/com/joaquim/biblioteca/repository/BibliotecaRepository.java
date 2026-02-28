package br.com.joaquim.biblioteca.repository;

import br.com.joaquim.biblioteca.domain.Cliente;
import br.com.joaquim.biblioteca.domain.Funcionario;
import br.com.joaquim.biblioteca.domain.Livro;

public class BibliotecaRepository { //Sistema que adiciona,edita e exclui com tudo pronto vindo direto da main

    private Funcionario[] funcionarios = new Funcionario[10];
    private Cliente[] clientes = new Cliente[50];
    private Livro[] livros = new Livro[100];

    private int funcCont = 0;
    private int clieCont = 0;
    private int livroCont = 0;

    public void listarLivros(){
        if(livroCont == 0){
            System.out.println("Não há livros para listar. . .");
            System.out.println(" ");
            return;
        }
        else{
            for(int i = 0; i < livroCont; i++){
                livros[i].imprimir();
            }
        }
    }

    public void listarClientes(){
        if(clieCont == 0){
            System.out.println("Não há clientes para listar. . .");
            System.out.println(" ");
            return;
        }
        else{
            for(int i = 0; i < clieCont; i++){
                clientes[i].imprimir();
            }
        }
    }

    public void listarFuncionarios(){
        if(funcCont == 0){
            System.out.println("Não há funcionários para listar. . .");
            System.out.println(" ");
            return;
        }
        else{
            for(int i = 0; i < funcCont; i++){
                funcionarios[i].imprimir();
            }
        }
    }

    public void salvarFuncionario(Funcionario Func){
        if(funcCont < funcionarios.length){
           funcionarios[funcCont] = Func;
           funcCont++;
            System.out.println("Funcionario : " + Func.getNome() + " inserido no Sistema. . .\n");
        }
        else{
            System.out.println("ERRO, Banco de dados de funcionarios cheio (passou do limite de funcionarios)");
        }
    }

    public void salvarCliente(Cliente Client){
        if(clieCont < clientes.length){
            clientes[clieCont] = Client;
            clieCont++;
            System.out.println("Cliente: " + Client.getNome() + " inserido no Sistema. . .\n");
        }
        else{
            System.out.println("ERRO, Banco de dados de clientes cheio (passou do limite de clientes)");
        }
    }

    public void salvarLivro(Livro livro){
        if(livroCont < livros.length){
            livros[livroCont] = livro;
            livroCont++;
            System.out.println("Livro: " + livro.getNome() + " inserido no Sistema. . .\n");
        }
        else{
            System.out.println("ERRO, Banco de dados de livros cheio (passou do limite de livros)");
        }
    }

    public boolean excluirFuncionarioPorCpf(String CPF){
        for(int i = 0; i < funcCont; i++){ //remoção por deslocamento de funcionario
            if(funcionarios[i].getCpf().equals(CPF)){
                for(int j = i; j < funcCont - 1; j++){
                    funcionarios[j] = funcionarios[j+1];
                }
                funcionarios[funcCont - 1] = null;
                funcCont--;

                return true;
            }
        }
        return false;
    }

    public boolean excluirClientePorCpf(String CPF){
        for(int i = 0; i < clieCont; i++){ //remoção por deslocamento de clciente
            if(clientes[i].getCpf().equals(CPF)){
                for(int j = i; j < clieCont - 1; j++){
                    clientes[j] = clientes[j+1];
                }
                clientes[clieCont - 1] = null;
                clieCont--;

                return true;
            }
        }
        return false;
    }

    public boolean excluirLivroPorNome(String Nome){
        for(int i = 0; i < livroCont; i++){ //remoção por deslocamento de clciente
            if(livros[i].getNome().equals(Nome)){
                for(int j = i; j < livroCont - 1; j++){
                    livros[j] = livros[j+1];
                }
                livros[livroCont - 1] = null;
                livroCont--;

                return true;
            }
        }
        return false;
    }

    public boolean deletarTudo(){
        this.livros = new Livro[100];
        this.clientes = new Cliente[50];
        this.funcionarios = new Funcionario[10];

        this.livroCont = 0;
        this.clieCont = 0;
        this.funcCont = 0;

        return true;
    }

    public Livro buscaLivroPorNome(String buscaLivro){
        for(int i = 0; i < livroCont; i++){
            if(livros[i].getNome().equals(buscaLivro)){
                return livros[i];
            }
        }
        return null;
    }

    public Cliente buscaClientePorCpf(String buscaClienteCpf){
        for(int i = 0; i < clieCont; i++){
            if(clientes[i].getCpf().equals(buscaClienteCpf)){
                return clientes[i];
            }
        }
        return null;
    }

    public Funcionario buscaFuncionarioPorCpf(String buscaFuncCpf){
        for(int i = 0; i < funcCont; i++){
            if(funcionarios[i].getCpf().equals(buscaFuncCpf)){
                return funcionarios[i];
            }
        }
        return null;
    }
}
