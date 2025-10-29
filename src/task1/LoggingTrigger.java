package task1;

/**
 * Тригер, який виводить у консоль повідомлення про зміну даних у таблиці.
 */
public class LoggingTrigger implements TableTrigger {
    @Override
    public void onEvent(String eventType, Table source, Row affectedRow, String columnChanged) {
        System.out.println("[LOG] " + eventType + " on table " + source.getName() +
                " | Row: " + affectedRow +
                (columnChanged != null ? " | Column changed: " + columnChanged : ""));
    }
}
