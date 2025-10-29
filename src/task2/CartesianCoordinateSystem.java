package task2;

import java.util.function.Function;

/**
 * Декартова система координат для відображення функції (x, y).
 */
public class CartesianCoordinateSystem implements CoordinateSystem {
    @Override
    public void plot(Function<Double, Double> function, double start, double end) {
        System.out.println("=== Cartesian Coordinate System (x, y) ===");
        for (double x = start; x <= end; x += 1) {
            double y = function.apply(x);
            System.out.printf("x = %.2f, y = %.2f\n", x, y);
        }
        System.out.println();
    }
}
