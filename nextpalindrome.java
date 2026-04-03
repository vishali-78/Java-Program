import java.util.*;
public class nextpalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        n++;
        while (true) {
            int temp = n;
            int rev = 0;
            while (temp > 0) {
                rev = rev * 10 + temp % 10;
                temp /= 10;
            }
            if (rev == n) {
                System.out.println(n);
                break;
            }
            n++;
        }
    }
}