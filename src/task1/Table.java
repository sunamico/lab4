package task1;

import java.util.ArrayList;
import java.util.List;

/**
 * Клас представляє реляційну таблицю з рядками, стовпцями та тригерами.
 */
public class Table {
    private String name;
    private List<String> columns;
    private List<Row> rows = new ArrayList<>();
    private List<TableTrigger> triggers = new ArrayList<>();

    public Table(String name, List<String> columns) {
        this.name = name;
        this.columns = columns;
    }

    /**
     * Додає тригер до таблиці.
     */
    public void addTrigger(TableTrigger trigger) {
        triggers.add(trigger);
    }

    /**
     * Видаляє тригер з таблиці.
     */
    public void removeTrigger(TableTrigger trigger) {
        triggers.remove(trigger);
    }

    private void notifyTriggers(String eventType, Row row, String column) {
        for (TableTrigger trigger : triggers) {
            trigger.onEvent(eventType, this, row, column);
        }
    }

    /**
     * Додає рядок до таблиці та сповіщає тригери про подію INSERT.
     */
    public void addRow(Row row) {
        rows.add(row);
        notifyTriggers("INSERT", row, null);
    }

    /**
     * Оновлює значення комірки та сповіщає тригери про подію UPDATE.
     */
    public void updateCell(int rowIndex, String column, Object newValue) {
        Row row = rows.get(rowIndex);
        row.setValue(column, newValue);
        notifyTriggers("UPDATE", row, column);
    }

    /**
     * Видаляє рядок та сповіщає тригери про подію DELETE.
     */
    public void deleteRow(int rowIndex) {
        Row row = rows.remove(rowIndex);
        notifyTriggers("DELETE", row, null);
    }

    public List<Row> getRows() {
        return rows;
    }

    public String getName() {
        return name;
    }
}
