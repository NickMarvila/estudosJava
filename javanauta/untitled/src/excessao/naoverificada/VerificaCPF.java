package excessao.naoverificada;

import excessao.ConflictException;

import java.util.Scanner;

public class VerificaCPF {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite seu cpf ");
        String verificaCPF = verificaCPF(scanner.nextLine());
        System.out.println(verificaCPF);
    }

    public static String verificaCPF(String cpf) {
        try {
            if (cpf.equals("123")) {
                throw new ConflictException("CPF já cadastrado " + cpf);
            } else {
                return "CPF válido, usuário cadastrado";
            }
        } catch (ConflictException e) {
            throw new ConflictException("CPF já cadastrado " + cpf);
        }
    }


}
