import java.util.Scanner;

public class FixedPoint {
    static double g(double x) {
        return Math.cbrt(x + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter initial guess: ");
        double x0 = sc.nextDouble();
        System.out.print("Enter tolerance: ");
        double tol = sc.nextDouble();

        double x1;
        do {
            x1 = g(x0);
            x0 = x1;
        } while (Math.abs(g(x0) - x0) > tol);
        System.out.println("Approx root = " + x1);
        sc.close();
    }
}