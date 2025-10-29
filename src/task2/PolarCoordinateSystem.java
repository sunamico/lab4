package task2;

import java.util.function.Function;

/**
 * Полярна система координат для відображення функції (r, θ).
 */
public class PolarCoordinateSystem implements CoordinateSystem {
    @Override
    public void plot(Function<Double, Double> function, double start, double end) {
        System.out.println("=== Polar Coordinate System (r, θ) ===");
        for (double theta = start; theta <= end; theta += 1) {
            double r = function.apply(theta);
            System.out.printf("θ = %.2f, r = %.2f\n", theta, r);
        }
        System.out.println();
    }
}
