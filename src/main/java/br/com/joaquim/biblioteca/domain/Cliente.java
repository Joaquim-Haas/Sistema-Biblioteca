package br.com.joaquim.biblioteca.domain;

public class Cliente extends Pessoa{

    public Cliente(String Nome, String CPF, String DataNascimento){
        super(Nome, CPF, DataNascimento);
    }

    @Override
    public void imprimir(){
        super.imprimir();
        System.out.println("\n");
    }
}
