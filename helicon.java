import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class helicon {
    public static void main (String[] args){
        int nVet, nMax;
        List<Integer> vet = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        nVet = sc.nextInt();
        // soma = 0;
        nMax = 0;

        for (int i = 0; i < nVet; i++){
            vet.add(sc.nextInt());
        }
        
        for (int k = 1; k <= nVet/2; k++){            
            //for (int posInicial = 0; posInicial < nVet - k; posInicial++){
                int soma1 = 0;
                int soma2 = 0;
                for (int i = 0; i <= nVet - 1; i+=k) {
                    soma1 += vet.get(i);
                }
                for (int i = k + 1; i <= nVet - 1; i+=k) {
                    soma2 += vet.get(i);
                }
                nMax = ((Math.max(soma1, soma2)) > nMax) ? (Math.max(soma1, soma2)) : nMax;
                // if (soma > nMax) {nMax = soma;}
            //}
        }
        System.out.println(nMax);
        sc.close();
    }
}
