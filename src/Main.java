import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Figure[] figures = new Figure[]{
                new Circle(5),
                new Square(7),
                new Triangle(4, 5, 7)
        };
        System.out.println(Arrays.toString(figures));

        double sum = 0;
        for (Figure figure : figures) {
            double area = figure.calcArea();
            if (figure instanceof Circle) {
                System.out.println("Circle area is: " + area);
            }
            if (figure instanceof Square) {
                System.out.println("Square area is: " + area);
            }
            if (figure instanceof Triangle) {
                System.out.println("Triangle area is: " + area);
            }
            sum += area;
        }
        System.out.println("Sum of areas is: " + sum);
    }
}