import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int y = 0;
        int m = 0;

        for (int i = 0; i < n; i++) {
            int t = sc.nextInt();
            y += ((t/30) + 1) * 10;
            m += ((t/60) + 1) * 15;
        }
        if (y < m) {
            System.out.printf("Y %d", y);
        } else if (y > m) {
            System.out.printf("M %d", m);
        } else {
            System.out.printf("Y M %d", y);
        }
    }
}