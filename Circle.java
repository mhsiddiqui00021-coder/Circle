import java.util.Scanner;

public class Circle{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input radius
        System.out.print("Enter the radius of the circle: ");
        double r = sc.nextDouble();

        // Calculate area and circumference
        double area = Math.PI * r * r;
        double circumference = 2 * Math.PI * r;

        // Output
        System.out.println("Area of the circle = " + area);
        System.out.println("Circumference of the circle = " + circumference);

        sc.close();
    }
}