package Lista2PooLeonardoFerreiraFreitas;

import java.util.Scanner;
public class aula2 {
    public static void main(String [] args){
        Scanner entrada = new Scanner(System.in);

        System.out.println("---- DADOS DO ALUNO ----");
        System.out.println("Informe o nome do aluno: ");
        String nome = entrada.nextLine();
        System.out.println("Informe a N1: ");
        double N1 = entrada.nextDouble();
        System.out.println("Informe a N2: ");
        double N2 = entrada.nextDouble();

        double media = (N1 + N2)/2;

        System.out.println("Nome: " + nome);
        System.out.printf("N1: %.2f\n", N1);
        System.out.printf("N2: %.2f\n", N2);
        System.out.printf("media: %.2f \n", media);

        if (media >= 6){
         System.out.println("APROVADO!");

    }
        else {
        System.out.println("REPROVADO!");
        }


        entrada.close();
    }
}