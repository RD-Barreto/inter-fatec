import java.util.ArrayList;
import java.util.Scanner;

public class themayans 
{
    public static void main(String[] args)
    {
        Scanner s = new Scanner(System.in);
        String linha;
        int tamanho;
        long decimal = 0;
        ArrayList<Long> lista = new ArrayList<>();

        while (true) {
            linha = s.nextLine();
            decimal = 0;
            tamanho = linha.length();
            for (int i = 0; i < tamanho; i++) {
                switch(linha.charAt(i)) {
                    case '-':
                        decimal += 5; break;
                    case '.':
                        decimal += 1; break;
                    case ' ':
                        decimal *= 20; break;
                }
            }
            lista.add(decimal);
            if (decimal == 0)
                break;
        }
        for (long numero : lista)
            System.out.println(numero);
        s.close();
    }
}
