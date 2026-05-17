import java.util.Scanner;

public class fonte {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int tempo = sc.nextInt();
        int[] moradoresTempo = new int[3];
        int[] tempoTotal = new int[3];

        for (int i = 0; i < 3; i++) {
            moradoresTempo[i] = sc.nextInt() * tempo;
        }

        tempoTotal[0] = (moradoresTempo[1] * 2) + (moradoresTempo[2] * 4);
        tempoTotal[1] = (moradoresTempo[0] * 2) + (moradoresTempo[2] * 2);
        tempoTotal[2] = (moradoresTempo[1] * 2) + (moradoresTempo[0] * 4);

        int menor = Integer.MAX_VALUE;

        for (int t : tempoTotal) {
            if(t < menor) {
                menor = t;
            }
        }

        System.out.println(menor);
        sc.close();
    }
}
