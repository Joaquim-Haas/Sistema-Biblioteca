package br.com.joaquim.biblioteca.test;

import br.com.joaquim.biblioteca.repository.BibliotecaRepository;
import br.com.joaquim.biblioteca.service.BibliotecaService;

import java.util.Scanner;

public class BibliotecaTest06 {
    public static void main(String[] args) {


        Scanner scan = new Scanner(System.in);
        BibliotecaRepository bibliotecaRepo = new BibliotecaRepository();
        BibliotecaService service = new BibliotecaService(bibliotecaRepo);

        deletarTudo(scan, service);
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
                System.out.println("Dados do sistema inteiro foi deletado (foi pra função e retornou true). . .");
            }
            else{
                System.out.println("ERRO, exclusão de dados não foi possivel (foi pra função e retornou false). . .");
            }
        }
    }
}
