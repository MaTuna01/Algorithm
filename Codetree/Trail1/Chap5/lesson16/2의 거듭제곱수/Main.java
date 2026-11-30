import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int cnt = 1;

        while(true) {
            if (n != 2) {
                n /= 2;
                cnt ++;
            } else {
                break;
            }
        }
        System.out.println(cnt);
    }
}