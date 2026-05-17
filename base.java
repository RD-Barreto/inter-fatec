import java.util.Scanner;

public class base {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int ds = sc.nextInt();
        int ys = sc.nextInt();
        int dm = sc.nextInt();
        int ym = sc.nextInt();

        int tempoS = ds;
        int tempoM = dm;

        int menor = 5000;

        for (int i = 0; i < 50000; i++) {
            if (tempoS % ys == 0 && tempoM % ym == 0) {
                System.out.println(i);
            }
            tempoS++;
            tempoM++;
        }
        System.out.println(menor);

        sc.close();
    }
}

