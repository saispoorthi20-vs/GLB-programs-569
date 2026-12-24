import java.util.Scanner;
public class PowExample {
    public static double myPow(double x, int n) {
        
        long power = n;
        if(power < 0) {
            x = 1 / x;
            power = -power;
        }
        double result = 1;
        while (power > 0) {
            if(power % 2 == 1) {
                result = result * x;
            }
            x = x * x;
            power = power / 2;
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double x = sc.nextDouble();
        int n = sc.nextInt();
        System.out.println(myPow(x, n));
    }
}