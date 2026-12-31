import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 컵 위치를 바꾼 횟수 (m < 50 자연수)
        int m = sc.nextInt();

        // 공이 있는 컵의 번호
        int result = 1;

        // m번 컵 교환
        for (int i = 0; i < m; i++) {
            int x = sc.nextInt();
            int y = sc.nextInt();
            if (x == result) {
                result = y;
            } else if (y == result) {
                result = x;
            }
        }

        System.out.println(result);
    }
}