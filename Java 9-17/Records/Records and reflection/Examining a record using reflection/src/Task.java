import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.RecordComponent;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class Task {

  public Optional<Map<String, Object>> getRecordValues(Object anObject)
      throws InvocationTargetException, IllegalAccessException {
    Class<?> objectClass = anObject.getClass();
    if (!objectClass.isRecord()) {
      return Optional.empty();
    }

    Map<String, Object> values = new HashMap<>();
    for (RecordComponent component : objectClass.getRecordComponents()) {
      values.put(component.getName(), component.getAccessor().invoke(anObject));
    }
    return Optional.of(values);
  }
}