package entrada_saida;

import java.util.Scanner;

public class escola {
    public static void main(String[] args) {
        Scanner SC = new Scanner(System.in);
        System.out.println("-------------------------");
        System.out.println("Digite a primeira nota: ");
        double nota01 = SC.nextDouble();
        System.out.println("-------------------------");
        System.out.println("Digite a segunda nota: ");
        double nota02 = SC.nextDouble();
        System.out.println("-------------------------");
        System.out.println("Digite a terceira nota: ");
        double nota03 = SC.nextDouble();
        System.out.println("-------------------------");
        System.out.println("Digite a quarta nota: ");
        double nota04 = SC.nextDouble();
        System.out.println("-------------------------");
        System.out.println("Digite a quinta nota: ");
        double nota05 = SC.nextDouble();
        System.out.println("-------------------------");
        System.out.println("Digite a sexta nota: ");
        double nota06 = SC.nextDouble();
        System.out.println("-------------------------");
        System.out.println("Digite a setima nota: ");
        double nota07 = SC.nextDouble();
        System.out.println("-------------------------");
        System.out.println("Digite a oitava nota: ");
        double nota08 = SC.nextDouble();
        System.out.println("-------------------------");
        double semestre = (nota01 + nota02)/2;
        System.out.println("Sua nota 1° Bimestral é: " + semestre);
        double semestre2 = (nota03 + nota04)/2;
        System.out.println("-------------------------");
        System.out.println("Sua nota 2° Bimestral é: " + semestre2);
        double semestre3 = (nota05 + nota06)/2;
        System.out.println("-------------------------");
        System.out.println("Sua nota 3° Bimestral é: " + semestre3);
        double semestre4 = (nota07 + nota08)/2;
        System.out.println("-------------------------");
        System.out.println("Sua nota 4° Bimestral é: " + semestre4);
        double media = (nota01 + nota02);
        System.out.println("-------------------------");
        System.out.println("Sua média final é: " + media);
    }
}