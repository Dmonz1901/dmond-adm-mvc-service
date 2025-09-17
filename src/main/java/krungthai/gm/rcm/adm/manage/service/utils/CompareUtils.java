package krungthai.gm.rcm.adm.manage.service.utils;

import krungthai.gm.rcm.adm.manage.service.exception.GMRException;

import java.lang.reflect.Field;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

public class CompareUtils {

    private CompareUtils() {
        throw new IllegalStateException("CompareUtils class");
    }

    public static <T> Map<String, Object> compareData(T obj1, T obj2) {
        Map<String, Object> differences = new LinkedHashMap<>();

        if (obj1 == null || obj2 == null) {
            throw new IllegalArgumentException("Both objects must not be null");
        }

        if (!obj1.getClass().equals(obj2.getClass())) {
            throw new IllegalArgumentException("Both objects must be of the same class");
        }

        Field[] fields = obj1.getClass().getDeclaredFields();
        for (Field field : fields) {
            field.setAccessible(true);
            try {
                Object value1 = field.get(obj1);
                Object value2 = field.get(obj2);

                if (!Objects.equals(value1, value2)) {
                    differences.put(field.getName(), value1);
                }
            } catch (IllegalAccessException e) {
                throw new GMRException("Error accessing field: " + field.getName());
            }
        }

        return differences;
    }
}
