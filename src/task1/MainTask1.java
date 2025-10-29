package task1;

import java.util.List;

/**
 * Демонстрація роботи поведінкового шаблону Спостерігач (Observer) на прикладі реляційної таблиці.
 */
public class MainTask1 {
    public static void main(String[] args) {
        Table table = new Table("Users", List.of("name", "lastname", "age"));

        table.addTrigger(new LoggingTrigger());
        table.addTrigger(new ValidationTrigger());
        BackupTrigger backupTrigger = new BackupTrigger();
        table.addTrigger(backupTrigger);

        Row row1 = new Row();
        row1.setValue("name", "Ruslana");
        row1.setValue("lastname", "Savchenko");
        row1.setValue("age", 17);

        table.addRow(row1);  // INSERT

        table.updateCell(0, "name", "Ruslana Updated"); // UPDATE

        table.deleteRow(0);  // DELETE
    }
}
