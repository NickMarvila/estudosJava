package abstracao;

public class Principal {
    public static void main(String[] args){
        Funcionario joao = new Funcionario("Rua das Flores", "Sao Pauo", "1453","SP",
                "9854596-000", "João Paulo da Silva", "00025487565", "Vendedor");
        Cliente joana = new Cliente("Rua das Rosas", "Rio de Janeiro", "RJ","1555555-000",
                "Joana Almeida", "00044445205");

        System.out.println(joao);
        joao.mostrarEndereco();
        System.out.println(joana);
        joana.mostrarEndereco();

    }
}
