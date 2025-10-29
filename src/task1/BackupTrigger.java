package task1;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Тригер, який зберігає старі дані перед зміною або видаленням рядка.
 */
public class BackupTrigger implements TableTrigger {
    private final List<Map<String, Object>> backup = new ArrayList<>();

    @Override
    public void onEvent(String eventType, Table source, Row affectedRow, String columnChanged) {
        if ("UPDATE".equals(eventType) || "DELETE".equals(eventType)) {
            backup.add(affectedRow.getData());
            System.out.println("[BACKUP] row saved before " + eventType + ": " + affectedRow);
        }
    }

    public List<Map<String, Object>> getBackup() {
        return backup;
    }
}
