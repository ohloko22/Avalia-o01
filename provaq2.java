import java.util.Scanner;

public class provaq2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Receber a temperatura em Celsius
        System.out.print("Digite a temperatura em Celsius (°C): ");
        double celsius = sc.nextDouble();

        // Converter para Fahrenheit
        double fahrenheit = (celsius * 9.0 / 5.0) + 32;

        // Converter para Kelvin
        double kelvin = celsius + 273.15;

        // Mostrar os resultados
        System.out.println("\nTemperatura original: " + String.format("%.2f", celsius) + " °C");
        System.out.println("Convertida para Fahrenheit: " + String.format("%.2f", fahrenheit) + " °F");
        System.out.println("Convertida para Kelvin: " + String.format("%.2f", kelvin) + " K");

        sc.close();
    }
}
