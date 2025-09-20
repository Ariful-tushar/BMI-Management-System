package BMI_SOAP;
import java.util.*;
import java.util.List;

import Model.Person;
import jakarta.jws.WebService;
import UTILS.FileStorage;

@WebService(endpointInterface = "BMI_SOAP.BMIService")
public class BMIServiceImpl implements BMIService {

	private static Map<String, Person> database = FileStorage.load();
	
	@Override
	public String addPerson(String name, int age, double weight, double height, String gender) {
        double bmi = weight / (height * height);
        String category = getCategoryFromBMI(bmi);

        Person p = new Person(name, age, weight, height, bmi, category, gender);
        database.put(name, p);

        FileStorage.save(database);  // persist changes to JSON

        return name + " added with BMI " + String.format("%.2f", bmi) + " (" + category + ")";
	}

    @Override
    public Person getPerson(String name) {
        return database.get(name); // returns null if not found
    }

    @Override
    public List<Person> getByCategory(String category) {
        List<Person> result = new ArrayList<>();
        for (Person p : database.values()) {
            if (p.getCategory() != null &&
                p.getCategory().trim().equalsIgnoreCase(category.trim())) {
                result.add(p);
            }
        }
        return result;
    }
    
    @Override
    public List<Person> getAllPersons() {
        return new ArrayList<>(FileStorage.load().values());
    }
    
    @Override
    public boolean deletePerson(String name) {
        boolean removed = (database.remove(name) != null);
        if (removed) {
            FileStorage.save(database);  // update JSON
        }
        return removed;
    }
    
    // 🔹 Helper: categorize BMI
    private String getCategoryFromBMI(double bmi) {
        if (bmi < 18.5) return "Underweight";
        else if (bmi < 25) return "Normal";
        else if (bmi < 30) return "Overweight";
        else return "Obese";
    }

}
