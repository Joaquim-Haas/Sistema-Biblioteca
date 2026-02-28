package br.com.joaquim.biblioteca.app;

import br.com.joaquim.biblioteca.repository.BibliotecaRepository;
import br.com.joaquim.biblioteca.service.BibliotecaService;

import java.util.Scanner;

public class SistemaBiblioteca {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        BibliotecaRepository bibliotecaRepo = new BibliotecaRepository();
        BibliotecaService service = new BibliotecaService(bibliotecaRepo);

        int escolha = 0;

        do{
            System.out.println("=-=-| SISTEMA DE BIBLIOTECA |-=-=");
            System.out.println("O que deseja fazer?");
            System.out.println("1 - Listar Livros");
            System.out.println("2 - Listar Clientes");
            System.out.println("3 - Listar Funcionarios");
            System.out.println("4 - Adicionar Livro");
            System.out.println("5 - Adicionar Cliente");
            System.out.println("6 - Adicionar Funcionario");
            System.out.println("7 - Editar Livro");
            System.out.println("8 - Editar Cliente");
            System.out.println("9 - Editar Funcionario");
            System.out.println("10 - Excluir Livro");
            System.out.println("11 - Excluir Cliente");
            System.out.println("12 - Excluir Funcionarios");
            System.out.println("13 - Excluir tudo");
            System.out.println("111 - Sair");
            escolha = scan.nextInt();

            switch (escolha){
                case 1:
                    service.listarLivros();
                    break;

                case 2:
                    service.listarClientes();
                    break;

                case 3:
                    service.listarFuncionarios();
                    break;

                case 4:
                    cadastrarLivro(scan, service);
                    break;

                case 5:
                    cadastrarCliente(scan, service);
                    break;

                case 6:
                    cadastrarFuncionario(scan, service);
                    break;

                case 7:
                    editarLivro(scan, service);
                    break;

                case 8:
                    editarCliente(scan, service);
                    break;

                case 9:
                    editarFuncionario(scan, service);
                    break;

                case 10:
                    deletarLivro(scan, service);
                    break;

                case 11:
                    deletarCliente(scan, service);
                    break;

                case 12:
                    deletarFuncionario(scan, service);
                    break;

                case 13:
                    deletarTudo(scan, service); //terminar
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

    private static void cadastrarLivro(Scanner Scan, BibliotecaService Service){
        System.out.println("=-= CADASTRO DE LIVRO =-=");
        Scan.nextLine();

        System.out.println("Digite o nome do livro: ");
        String nomeLivro = Scan.nextLine();

        System.out.println("Digite o gênero do livro: ");
        String generoLivro = Scan.nextLine();

        System.out.println("Preço do empréstimo: ");
        double precoLivro = Scan.nextDouble();

        Service.cadastrarLivro(nomeLivro, generoLivro, precoLivro);
    }

    private static void cadastrarCliente(Scanner Scan, BibliotecaService Service){
        System.out.println("=-= CADASTRO DE CLIENTE =-=");
        Scan.nextLine();

        System.out.println("Digite o nome do Cliente: ");
        String nomeCliente = Scan.nextLine();

        String cpfCliente;
        do {
            System.out.println("Digite o CPF do Cliente: ");
            cpfCliente = Scan.nextLine();
            if(cpfCliente.length() > 11){
                System.out.println("CPF INVALIDO, MAIOR QUE 11 CARACTERES. . .");
            }
            else if(cpfCliente.length() < 11){
                System.out.println("CPF INVALIDO, MENOR QUE 11 CARACTERES. . .");
            }
        }while(cpfCliente.length() != 11);

        System.out.println("Data de nascimento do cliente (xx/xx/xxxx): ");
        String dataNascCliente = Scan.nextLine();

        Service.cadastrarCliente(nomeCliente, cpfCliente, dataNascCliente);
    }

    private static void cadastrarFuncionario(Scanner Scan, BibliotecaService Service){
        System.out.println("=-= CADASTRO DE FUNCIONARIO =-=");
        Scan.nextLine();

        System.out.println("Digite o nome do Funcionario: ");
        String nomeFunc = Scan.nextLine();

        String cpfFunc;
        do {
            System.out.println("Digite o CPF do Funcionario: ");
            cpfFunc = Scan.nextLine();
            if(cpfFunc.length() > 11){
                System.out.println("CPF INVALIDO, MAIOR QUE 11 CARACTERES. . .");
            }
            else if(cpfFunc.length() < 11){
                System.out.println("CPF INVALIDO, MENOR QUE 11 CARACTERES. . .");
            }
        }while(cpfFunc.length() != 11);

        System.out.println("Data de nascimento do funcionario (xx/xx/xxxx): ");
        String dataNascFunc = Scan.nextLine();

        System.out.println("Digite o cargo do funcionario: ");
        String cargoFunc = Scan.nextLine();

        System.out.println("Digite o salario do funcionario em R$: ");
        double salarioFunc = Scan.nextDouble();

        Service.cadastrarFuncionario(nomeFunc, cpfFunc, dataNascFunc, cargoFunc, salarioFunc);
    }

    private static void editarLivro(Scanner Scan, BibliotecaService Service){
        System.out.println("=-= EDITAR LIVRO =-=");

        System.out.println("O que você deseja editar no livro?");
        System.out.println("1 - Editar nome");
        System.out.println("2 - Editar genero");
        System.out.println("3 - Editar preco do emprestimo");
        int escolha = Scan.nextInt();
        Scan.nextLine();

        System.out.println("Digite o nome do livro para editar: ");
        String nomeLivroBusca = Scan.nextLine();

        switch (escolha){
            case 1:
                System.out.println("Digite o novo Nome: ");
                String novoNome = Scan.nextLine();
                Service.editarLivro(escolha, nomeLivroBusca, novoNome);
                break;

            case 2:
                System.out.println("Digite o novo genero");
                String novoGenero = Scan.nextLine();
                Service.editarLivro(escolha, nomeLivroBusca, novoGenero);
                break;

            case 3:
                System.out.println("Digite o novo preco de emprestimo");
                String novoValorEmp = Scan.nextLine();
                Service.editarLivro(escolha, nomeLivroBusca, novoValorEmp);
                break;

            default:
                System.out.println("Invalido, tente novamente do 1 ao 3. . .");
        }
    }

    private static void editarCliente(Scanner Scan, BibliotecaService Service){
        System.out.println("=-= EDITAR CLIENTE =-=");

        System.out.println("O que você deseja editar no Cliente??");
        System.out.println("1 - Editar nome");
        System.out.println("2 - Editar cpf");
        System.out.println("3 - Editar data de nascimento");
        int escolha = Scan.nextInt();
        Scan.nextLine();

        System.out.println("Digite o CPF do cliente para editar: ");
        String cpfClienteBusca = Scan.nextLine();

        switch (escolha){
            case 1:
                System.out.println("Digite o novo Nome: ");
                String novoNome = Scan.nextLine();
                Service.editarCliente(escolha, cpfClienteBusca, novoNome);
                break;

            case 2:
                System.out.println("Digite o novo CPF do cliente");
                String novoCpfCliente = Scan.nextLine();
                Service.editarCliente(escolha, cpfClienteBusca, novoCpfCliente);
                break;

            case 3:
                System.out.println("Digite a nova data de nascimento do Cliente (xx/xx/xxxx): ");
                String novoValorEmp = Scan.nextLine();
                Service.editarCliente(escolha, cpfClienteBusca, novoValorEmp);
                break;

            default:
                System.out.println("Invalido, tente novamente do 1 ao 3. . .");
        }
    }

    private static void editarFuncionario(Scanner Scan, BibliotecaService Service){
        System.out.println("=-= EDITAR FUNCIONARIO =-=");

        System.out.println("O que você deseja editar no livro?");
        System.out.println("1 - Editar nome");
        System.out.println("2 - Editar cpf");
        System.out.println("3 - Editar data de nasimento");
        System.out.println("4 - Editar cargo");
        System.out.println("5 - Editar salario");
        int escolha = Scan.nextInt();
        Scan.nextLine();

        System.out.println("Digite o CPF do funcionario para editar: ");
        String cpfFuncionarioBusca = Scan.nextLine();


        switch (escolha){
            case 1:
                System.out.println("Digite o novo nome do funcionario: ");
                String novoNome = Scan.nextLine();
                Service.editarFuncionario(escolha, cpfFuncionarioBusca, novoNome);
                break;

            case 2:
                System.out.println("Digite o novo CPF do funcionario: ");
                String novoCpfFuncionario = Scan.nextLine();
                Service.editarFuncionario(escolha, cpfFuncionarioBusca, novoCpfFuncionario);
                break;

            case 3:
                System.out.println("Digite a nova data de nascimento do funcionario (xx/xx/xxxx): ");
                String novaDataNasc = Scan.nextLine();
                Service.editarFuncionario(escolha, cpfFuncionarioBusca, novaDataNasc);
                break;

            case 4:
                System.out.println("Digite o novo cargo do funcionario: ");
                String novoCargoFunc = Scan.nextLine();
                Service.editarFuncionario(escolha, cpfFuncionarioBusca, novoCargoFunc);
                break;

            case 5:
                System.out.println("Digite o novo salario do funcionario: ");
                String novoSalarioFunc = Scan.nextLine();
                Service.editarFuncionario(escolha, cpfFuncionarioBusca, novoSalarioFunc);
                break;

            default:
                System.out.println("Invalido, tente novamente do 1 ao 3. . .");
        }
    }

    private static void deletarCliente(Scanner Scan, BibliotecaService Service){
        System.out.println("=-= DELETAR CLIENTE =-=");
        System.out.println("Digite o CPF do cliente que deseja excluir: ");
        String cpfExcluirC = Scan.nextLine();

        boolean excluirC = Service.deletarCliente(cpfExcluirC);

        if(excluirC){
            System.out.println("Cliente excluido com sucesso. . .");
        }
        else{
            System.out.println("ERRO, CPF não foi encontrado no sistema. . .");
        }
    }

    private static void deletarFuncionario(Scanner Scan, BibliotecaService Service){
        System.out.println("=-= DELETAR FUNCIONARIO =-=");
        System.out.println("Digite o CPF do funcionario que deseja excluir: ");
        String cpfExcluirF = Scan.nextLine();

        boolean excluirF = Service.deletarFuncionario(cpfExcluirF);

        if(excluirF){
            System.out.println("Funcionario excluido com sucesso. . .");
        }
        else{
            System.out.println("ERRO, CPF não foi encontrado no sistema. . .");
        }
    }

    private static void deletarLivro(Scanner Scan, BibliotecaService Service){
        System.out.println("=-= DELETAR LIVRO =-=");
        System.out.println("Digite o nome do livro que deseja excluir: ");
        String livroNomeExcluir = Scan.nextLine();

        boolean livroExcluir = Service.deletarLivro(livroNomeExcluir);

        if(livroExcluir){
            System.out.println("Livro excluido com sucesso. . .");
        }
        else{
            System.out.println("ERRO, nome do livro não foi encontrado no sistema. . .");
        }
    }

    private static void deletarTudo(Scanner Scan, BibliotecaService Service){
        System.out.println("=-= EXCLUSÃO GERAL =-=");
        System.out.println("VOCÊ REALMENTE DESEJA EXCLUIR TUDO???");
        System.out.println("1 PARA SIM\n2 PARA NÃO");
        int decisao = Scan.nextInt();

        if(decisao != 1){
            System.out.println("Abortando a exclusão dos dados. . .");
            return;
        }
        else{
            boolean deletarTudo = Service.deletarTudo();

            if(deletarTudo){
                System.out.println("Dados do sistema inteiro foi deletado. . .");
            }
            else{
                System.out.println("ERRO, exclusão de dados não foi possivel. . .");
            }
        }
    }
}
