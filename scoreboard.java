import java.util.ArrayList;
import java.util.Scanner;
import java.util.List;

public class scoreboard {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String fatecNome = sc.nextLine();
        int vagasTot = sc.nextInt();
        int vagasSede = sc.nextInt();
        int nTimes = sc.nextInt();
        sc.nextLine();

        List<String[]> timesStat = new ArrayList<>();
        List<String[]> timesClass = new ArrayList<>();
        List<String[]> timesDesc = new ArrayList<>();
        List<String[]> timesEspera = new ArrayList<>();
        List<String[]> timesFatE = new ArrayList<>();

        for (int i = 0; i < nTimes; i++) {
            String[] proxy = sc.nextLine().split("[|]");
            timesStat.add(proxy);
            timesClass.add(proxy);
        }

        for (String[] i : timesStat){
            if (Integer.parseInt(i[2]) == 0) {
                timesDesc.add(i);
                timesClass.remove(i);
            }
        }

        System.out.println("Classificados para a Final");
        for (String[] i : timesClass){
            System.out.printf("%s - %s (%s,%s)\n", i[0], i[1], i[2], i[3]);
        }

        System.out.println("\nDesclassificados");
        for (String[] i : timesDesc){
            System.out.printf("%s - %s (%s,%s)\n", i[0], i[1], i[2], i[3]);
        }

        



        sc.close();


    }
}
