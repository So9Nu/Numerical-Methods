import java.util.Scanner;

public class Bisection {
    static double f(double x) {
        return x * x * x - x - 1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a: ");
        double a = sc.nextDouble();
        System.out.print("Enter b: ");
        double b = sc.nextDouble();
        System.out.print("Enter tolerance: ");
        double tol = sc.nextDouble();

        if (f(a) * f(b) >= 0) {
            System.out.println("Invalid interval. f(a) and f(b) must have opposite signs.");
            return;
        }

        double c = a;
        while ((b - a) / 2 > tol) {
            c = (a + b) / 2.0;
            if (f(c) == 0.0) break;
            if (f(a) * f(c) < 0) b = c; else a = c;
        }
        System.out.println("Approx root = " + c);
        sc.close();
    }
}