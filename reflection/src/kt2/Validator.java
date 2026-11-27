package kt2;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
//Движок проверки валидации
public final class Validator {

    private Validator() {}

    public static List<String> validate(Object obj) {
        List<String> errors = new ArrayList<>();
        if (obj == null) {
            errors.add("Object must not be null");
            return errors;
        }

        Class<?> clazz = obj.getClass();
        for (Field field : clazz.getDeclaredFields()) {
            field.setAccessible(true);
            Object value;
            try {
                value = field.get(obj);
            } catch (IllegalAccessException e) {
                errors.add("Field [" + field.getName() + "] is inaccessible");
                continue;
            }

            String name = field.getName();

            if (field.isAnnotationPresent(NotNull.class) && value == null) {
                errors.add("Field [" + name + "] must not be null");
            }

            if (field.isAnnotationPresent(Length.class)) {
                Length len = field.getAnnotation(Length.class);
                // Безопасно: проверяем именно String, иначе игнорируем
                if (value instanceof String s && s.length() > len.max()) {
                    errors.add("Field [" + name + "] length exceeds max value");
                }
            }

            if (field.isAnnotationPresent(Range.class)) {
                Range range = field.getAnnotation(Range.class);
                if (value instanceof Number n) {
                    double d = n.doubleValue();
                    if (d < range.min() || d > range.max()) {
                        errors.add("Field [" + name + "] is out of range [" +
                                range.min() + ", " + range.max() + "]");
                    }
                }
            }
        }
        return errors;
    }
}