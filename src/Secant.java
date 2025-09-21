import java.util.Scanner;

public class Secant {
    static double f(double x) {
        return x * x * x - x - 1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter x0: ");
        double x0 = sc.nextDouble();
        System.out.print("Enter x1: ");
        double x1 = sc.nextDouble();
        System.out.print("Enter tolerance: ");
        double tol = sc.nextDouble();

        double x2;
        do {
            x2 = x1 - f(x1) * (x1 - x0) / (f(x1) - f(x0));
            x0 = x1;
            x1 = x2;
        } while (Math.abs(f(x2)) > tol);
        System.out.println("Approx root = " + x2);
        sc.close();
    }
}