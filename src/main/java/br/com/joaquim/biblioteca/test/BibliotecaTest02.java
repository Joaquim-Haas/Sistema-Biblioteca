package br.com.joaquim.biblioteca.test;

import br.com.joaquim.biblioteca.domain.Cliente;
import br.com.joaquim.biblioteca.domain.Funcionario;
import br.com.joaquim.biblioteca.domain.Livro;
import br.com.joaquim.biblioteca.repository.BibliotecaRepository;

import java.util.Scanner;

public class BibliotecaTest02 {
    public static void main(String[] args) {
        //teste para cadastro
        Scanner scan = new Scanner(System.in);

        BibliotecaRepository BibliotecaRepo = new BibliotecaRepository();

        int escolha = 0;

        do{
            System.out.println("=-=-| SISTEMA DE BIBLIOTECA |-=-=");
            System.out.println("O que deseja fazer?");
            System.out.println("4 - Adicionar Livro");
            System.out.println("5 - Adicionar Cliente");
            System.out.println("6 - Adicionar Funcionario");
            System.out.println("111 - Sair");
            escolha = scan.nextInt();

            switch (escolha){
                case 4:
                    cadastrarLivro(scan, BibliotecaRepo);
                    break;

                case 5:
                    cadastrarCliente(scan, BibliotecaRepo);
                    break;

                case 6:
                    cadastrarFuncionario(scan, BibliotecaRepo);
                    break;
                case 111:
                    System.out.println("\n");
                    break;

                default :
                    System.out.println("Invalido, tente novamente. . .");
            }

        }while(escolha != 111);

        System.out.println("Adeus, obrigado por usar o sistema. . .");
        scan.close();
    }

    private static void cadastrarLivro(Scanner Scan, BibliotecaRepository BibliotecaRepo){
        System.out.println("=-= CADASTRO DE LIVRO =-=");
        Scan.nextLine();

        System.out.println("Digite o nome do livro: ");
        String nomeLivro = Scan.nextLine();

        System.out.println("Digite o gênero do livro: ");
        String generoLivro = Scan.nextLine();

        System.out.println("Preço do empréstimo: ");
        double precoLivro = Scan.nextDouble();

        Livro livro = new Livro(nomeLivro, generoLivro, precoLivro);
        BibliotecaRepo.salvarLivro(livro);
    }

    private static void cadastrarCliente(Scanner Scan, BibliotecaRepository BibliotecaRepo){
        System.out.println("=-= CADASTRO DE CLIENTE =-=");
        Scan.nextLine();

        System.out.println("Digite o nome do Cliente: ");
        String nomeCliente = Scan.nextLine();

        System.out.println("Digite o CPF do Cliente: ");
        String CpfCliente = Scan.nextLine();

        System.out.println("Data de nascimento do cliente (xx/xx/xxxx): ");
        String dataNascCliente = Scan.nextLine();

        Cliente cliente = new Cliente(nomeCliente, CpfCliente, dataNascCliente);
        BibliotecaRepo.salvarCliente(cliente);
    }

    private static void cadastrarFuncionario(Scanner Scan, BibliotecaRepository BibliotecaRepo){
        System.out.println("=-= CADASTRO DE FUNCIONARIO =-=");
        Scan.nextLine();

        System.out.println("Digite o nome do Funcionario: ");
        String nomeFunc = Scan.nextLine();

        System.out.println("Digite o CPF do Funcionario: ");
        String cpfFunc = Scan.nextLine();

        System.out.println("Data de nascimento do funcionario (xx/xx/xxxx): ");
        String dataNascFunc = Scan.nextLine();

        System.out.println("Digite o cargo do funcionario: ");
        String cargoFunc = Scan.nextLine();

        System.out.println("Digite o salario do funcionario em R$: ");
        double salarioFunc = Scan.nextDouble();

        Funcionario funcionario = new Funcionario(nomeFunc, cpfFunc, dataNascFunc, cargoFunc, salarioFunc);
        BibliotecaRepo.salvarFuncionario(funcionario);
    }
}
