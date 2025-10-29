package task2;

import java.util.function.Function;

/**
 * Демонстрація роботи поведінкового шаблону Стратегія (Strategy) для відображення математичної функції.
 */
public class MainTask2 {
    public static void main(String[] args) {

        // y = sin(x)
        Function<Double, Double> sinFunction = Math::sin;

        // об'єкт функції з початковою стратегією (Декартова система)
        MathFunction mathFunction =
                new MathFunction(sinFunction, new CartesianCoordinateSystem());

        // відображення у Декартовій системі
        mathFunction.displayGraph(0, 5);

        // зміна стратегії на Полярну систему
        mathFunction.setCoordinateSystem(new PolarCoordinateSystem());

        // відображення у Полярній системі
        mathFunction.displayGraph(0, 5);
    }
}
