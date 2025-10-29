package task2;

import java.util.function.Function;

/**
 * Інтерфейс для системи координат, яка відображає математичну функцію.
 */
public interface CoordinateSystem {
    void plot(Function<Double, Double> function, double start, double end);
}
