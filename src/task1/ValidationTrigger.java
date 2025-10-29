package task1;

/**
 * Тригер, який перевіряє значення перед оновленням.
 */
public class ValidationTrigger implements TableTrigger {
    @Override
    public void onEvent(String eventType, Table source, Row affectedRow, String columnChanged) {
        if ("UPDATE".equals(eventType)) {
            Object val = affectedRow.getValue(columnChanged);
            if (val == null) {
                throw new IllegalArgumentException("Validation failed: NULL value not allowed for column " + columnChanged);
            }
        }
    }
}
