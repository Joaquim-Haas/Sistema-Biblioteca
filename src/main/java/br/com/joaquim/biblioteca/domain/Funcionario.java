package br.com.joaquim.biblioteca.domain;

public class Funcionario extends Pessoa{
    private String cargo;
    private double salario;

    public Funcionario(String Nome, String CPF, String DataNascimento, String Cargo, double Salario){
        super(Nome, CPF, DataNascimento);
        this.cargo = Cargo;
        this.salario = Salario;
    }

    @Override
    public String toString() {
        return "Funcionario{" +
                "cargo='" + cargo + '\'' +
                ", salario=" + salario +
                '}';
    }

    @Override
    public void imprimir(){
        super.imprimir();
        System.out.println("Cargo : " + this.cargo);
        System.out.println("Salario : R$" + this.salario);
        System.out.println("\n");
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
}
