package task1;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Клас представляє рядок таблиці, зберігає значення комірок за назвою стовпця.
 */
public class Row {
    private final Map<String, Object> data = new LinkedHashMap<>();

    /**
     * Встановлює значення комірки за назвою стовпця.
     */
    public void setValue(String column, Object value) {
        data.put(column, value);
    }

    /**
     * Повертає значення комірки за назвою стовпця.
     */
    public Object getValue(String column) {
        return data.get(column);
    }

    /**
     * Повертає копію всіх даних рядка.
     */
    public Map<String, Object> getData() {
        return new LinkedHashMap<>(data);
    }

    @Override
    public String toString() {
        return data.toString();
    }
}
