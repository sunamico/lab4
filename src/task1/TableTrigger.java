package task1;

/**
 * Інтерфейс тригера таблиці, який реагує на події зміни даних.
 */
public interface TableTrigger {
    void onEvent(String eventType, Table source, Row affectedRow, String columnChanged);
}
