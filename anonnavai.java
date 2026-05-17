import java.util.Scanner;

public class anonnavai
{
    public static void main(String[] args) 
    {
        Scanner s = new Scanner(System.in);
        int rodadas;
        int resultado[];
        int soma[];
        int dorothy, dagmar;

        rodadas = s.nextInt();
        resultado = new int[rodadas];
        soma = new int[rodadas];
        for (int i = 0; i < rodadas; i++) {
            dorothy = s.nextInt();
            dagmar = s.nextInt();
            soma[i] = dorothy + dagmar;
            resultado[i] = (dorothy > dagmar) ? 1 : 0;
        }
        for (int i = 0; i < rodadas; i++) {
            if (resultado[i] == 1)
                System.out.print("DOROTHY DECIDE");
            else
                System.out.print("DAGMAR DECIDE");
            if (soma[i] > 40)
                System.out.print(" E A NONNA VAI");
            System.out.println();
        }
        s.close();
    }
}
