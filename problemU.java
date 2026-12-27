    import java.util.Scanner;
 
public class problemU {
    public static void main(String[] args) {
 
        Scanner sc = new Scanner(System.in);
 
        int n = sc.nextInt();
        int a = sc.nextInt();
        int b = sc.nextInt();
 
        int sum = 0;
 
        for (int i = 1; i <= n; i++) {
 
            int temp = i;
            int digitSum = 0;
 
            while (temp > 0) {
                digitSum = digitSum + temp % 10;
                temp = temp / 10;
            }
 
            if (digitSum >= a && digitSum <= b) {
                sum = sum + i;
            }
        }
 
        System.out.println(sum);
    }
}

