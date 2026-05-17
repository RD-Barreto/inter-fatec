import java.util.Scanner;

public class camisetas
{
    public static void main(String[] args)
    {
        Scanner s = new Scanner(System.in);
        int total;
        int tecido[] = new int[3];
        int lucro[] = new int[3];
        int receita[];

        total = s.nextInt();
        receita = new int[total + 1];
        for (int i = 0; i < 3; i++) {
            tecido[i] = s.nextInt();
            lucro[i] = s.nextInt();
        }
        for (int i = 1; i <= total; i++) {
            int v0 = (i >= tecido[0]) ? receita[i - tecido[0]] + lucro[0] : 0;
            int v1 = (i >= tecido[1]) ? receita[i - tecido[1]] + lucro[1] : 0;
            int v2 = (i >= tecido[2]) ? receita[i - tecido[2]] + lucro[2] : 0;
            receita[i] = Math.max(v1, Math.max(v0, v2));
        }
        System.out.println(receita[total]);
        s.close();
    }


}
