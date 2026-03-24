package associacao;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Principal {
    public static void main(String[] args){
        Carro fusca = new Carro(20);
        fusca.mostrarCilindradas();

        Funcionarios joao = new Funcionarios("João");
        Funcionarios joana = new Funcionarios("Joana");
        Funcionarios Matheus = new Funcionarios("Matheus");
        List<Funcionarios> listaDeFuncionarios = new ArrayList<>();
        listaDeFuncionarios.add(joao);
        listaDeFuncionarios.add(Matheus);
        listaDeFuncionarios.add(joana);

        Departamento ti = new Departamento("TI", listaDeFuncionarios);
        ti.mostrarFuncionarios();

        Departamento marketing = new Departamento("Marketing", Collections.emptyList());
        marketing.mostrarFuncionarios();
    }
}
