import java.util.Locale;
import java.util.Scanner;

public class agricultor
{
    public static int deve_regar(double t, double u, int p)
    {
        if (p == 1)
            return 0;
        if (t > 30.0 && u < 50.0)
            return 1;
        return 0;
    }
    public static void main(String[] args)
    {
        Scanner s = new Scanner(System.in).useLocale(Locale.US);
        int qtd, p;
        double t, u;
        int lista[];

        qtd = s.nextInt();
        //s.nextLine();
        lista = new int[qtd];
        for (int i = 0; i < qtd; i++) {
            t = s.nextDouble();
            u = s.nextDouble();
            p = s.nextInt();
            //s.nextLine();
            lista[i] = deve_regar(t, u, p);
        }
        for (int i = 0; i < qtd; i++) {
            System.out.println((lista[i] == 1) ? "REGAR" : "NAO REGAR");
        }
        s.close();
    }
}
