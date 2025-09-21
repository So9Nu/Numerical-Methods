import java.util.Scanner;

public class FalsePosition {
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
            System.out.println("Invalid interval.");
            return;
        }

        double c = a;
        while (true) {
            c = (a * f(b) - b * f(a)) / (f(b) - f(a));
            if (Math.abs(f(c)) < tol) break;
            if (f(a) * f(c) < 0) b = c; else a = c;
        }
        System.out.println("Approx root = " + c);
        sc.close();
    }
}