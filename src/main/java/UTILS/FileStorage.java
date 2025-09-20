package UTILS;

import Model.Person;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

public class FileStorage {

	private static final String FILE_NAME = "bmi_data.json";
    private static final ObjectMapper mapper = new ObjectMapper();

    // Load database from JSON file
    public static Map<String, Person> load() {
        try {
            File file = new File(FILE_NAME);
            if (file.exists()) {
                Map<String, Person> data = mapper.readValue(
                        file, mapper.getTypeFactory().constructMapType(HashMap.class, String.class, Person.class));
                    System.out.println("[FileStorage.load] Loaded entries: " + data.size() + " Keys: " + data.keySet());
                    return data;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new HashMap<>();
    }

    // Save database to JSON file
    public static void save(Map<String, Person> database) {
        try {
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(FILE_NAME), database);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ New method: return all persons as a list
    public static List<Person> getAllPersons() {
        return new ArrayList<>(load().values());
    }
}
