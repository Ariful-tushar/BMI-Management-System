package BMI_SOAP;

import java.util.List;

import Model.Person;
import jakarta.jws.WebMethod;
import jakarta.jws.WebService;

@WebService
public interface BMIService {

    @WebMethod
    String addPerson(String name, int age, double weight, double height, String gender);

    @WebMethod
    Person getPerson(String name);

    @WebMethod
    List<Person> getByCategory(String category);
    
    @WebMethod
    List<Person> getAllPersons();

    @WebMethod
    boolean deletePerson(String name);
	
}
