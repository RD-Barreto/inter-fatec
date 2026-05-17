import java.util.Scanner;
import java.util.Locale;
import java.lang.Math;

public class triangulo {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in).useLocale(Locale.US);

        while (true) {
            double ladoA, ladoB, angulo;

            ladoA = sc.nextDouble();
            ladoB = sc.nextDouble();
            angulo = sc.nextDouble();

            if (ladoA == 0 && ladoB == 0 && angulo == 0) {
                break;
            }

            double h = Math.sin(Math.toRadians(angulo)) * ladoA;
            double area = (ladoB * h) / 2;
            System.out.printf(Locale.US, "%.4f\n", area);
        }
        sc.close();
    }
}
