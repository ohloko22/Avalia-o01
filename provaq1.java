import java.util.Scanner;

public class provaq1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Recebendo as 8 notas manualmente
        System.out.print("Digite a nota 1: ");
        double n1 = sc.nextDouble();

        System.out.print("Digite a nota 2: ");
        double n2 = sc.nextDouble();

        System.out.print("Digite a nota 3: ");
        double n3 = sc.nextDouble();

        System.out.print("Digite a nota 4: ");
        double n4 = sc.nextDouble();

        System.out.print("Digite a nota 5: ");
        double n5 = sc.nextDouble();

        System.out.print("Digite a nota 6: ");
        double n6 = sc.nextDouble();

        System.out.print("Digite a nota 7: ");
        double n7 = sc.nextDouble();

        System.out.print("Digite a nota 8: ");
        double n8 = sc.nextDouble();

        // Mostrar resultados com "bimestre"
        System.out.println("\nMédias Bimestrais:");
        System.out.println("Bimestre 1: " + n1);
        System.out.println("Bimestre 2: " + n2);
        System.out.println("Bimestre 3: " + n3);
        System.out.println("Bimestre 4: " + n4);
        System.out.println("Bimestre 5: " + n5);
        System.out.println("Bimestre 6: " + n6);
        System.out.println("Bimestre 7: " + n7);
        System.out.println("Bimestre 8: " + n8);

        // Média semestral 1 (1º ao 4º bimestre)
        double mediaSemestre1 = (n1 + n2 + n3 + n4) / 4;

        // Média semestral 2 (5º ao 8º bimestre)
        double mediaSemestre2 = (n5 + n6 + n7 + n8) / 4;

        // Média final
        double mediaFinal = (mediaSemestre1 + mediaSemestre2) / 2;

        // Apresentar resultados
        System.out.println("\nMédia Semestral 1: " + String.format("%.2f", mediaSemestre1));
        System.out.println("Média Semestral 2: " + String.format("%.2f", mediaSemestre2));
        System.out.println("Média Final: " + String.format("%.2f", mediaFinal));

        sc.close();
    }
}
