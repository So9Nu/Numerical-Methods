import java.util.Scanner;

public class NewtonRaphson {
    static double f(double x) {
        return x * x * x - x - 1;
    }
    static double fprime(double x) {
        return 3 * x * x - 1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter initial guess: ");
        double x = sc.nextDouble();
        System.out.print("Enter tolerance: ");
        double tol = sc.nextDouble();

        double h = f(x) / fprime(x);
        while (Math.abs(h) >= tol) {
            h = f(x) / fprime(x);
            x = x - h;
        }
        System.out.println("Approx root = " + x);
        sc.close();
    }
}