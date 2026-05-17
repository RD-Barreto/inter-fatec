import java.util.Scanner;

public class suprimentos
{
    public static void main(String[] args)
    {
        Scanner s = new Scanner(System.in);
        int qtd, min = 0, soma = 0;

        qtd = s.nextInt();
        for (int i = 0; i < qtd; i++) {
            soma += s.nextInt();
            if (soma < min)
                min = soma;
        }
        System.out.println(min * -1);
        s.close();
    }
}
