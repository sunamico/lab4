package task2;

import java.util.function.Function;

/**
 * Клас представляє математичну функцію з можливістю відображення у різних системах координат.
 */
public class MathFunction {
    private Function<Double, Double> function;
    private CoordinateSystem coordinateSystem;

    public MathFunction(Function<Double, Double> function, CoordinateSystem coordinateSystem) {
        this.function = function;
        this.coordinateSystem = coordinateSystem;
    }

    /**
     * Встановлює систему координат для відображення функції.
     */
    public void setCoordinateSystem(CoordinateSystem coordinateSystem) {
        this.coordinateSystem = coordinateSystem;
    }

    /**
     * Встановлює математичну функцію.
     */
    public void setFunction(Function<Double, Double> function) {
        this.function = function;
    }

    /**
     * Відображає графік функції у поточній системі координат.
     */
    public void displayGraph(double start, double end) {
        coordinateSystem.plot(function, start, end);
    }
}
