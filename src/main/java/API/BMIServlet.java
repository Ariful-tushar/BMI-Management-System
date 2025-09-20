package API;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import BMI_SOAP.BMIService;
import BMI_SOAP.BMIServiceImpl;
import Model.Person;
import java.util.List;

public class BMIServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;
	
	private BMIService service = new BMIServiceImpl();
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		resp.setContentType("application/json");
        PrintWriter out = resp.getWriter();

        String name = req.getParameter("name");
        String category = req.getParameter("category");
        if (name != null) {
            Person person = service.getPerson(name);
            if (person != null) {
                out.write("{\"name\":\"" + person.getName() + "\", \"bmi\":" + person.getBmi() +
                          ", \"category\":\"" + person.getCategory() + "\"}");
            } else {
                out.write("{\"error\":\"Person not found\"}");
            }
        } else if (category != null) {
            List<Person> persons = service.getByCategory(category);
            String json = new com.fasterxml.jackson.databind.ObjectMapper()
                              .writerWithDefaultPrettyPrinter()
                              .writeValueAsString(persons);
            out.write(json);
        }
        
        else if (name == null && category == null) {
            List<Person> persons = service.getAllPersons();  // add this method in BMIServiceImpl
            out.write(new com.fasterxml.jackson.databind.ObjectMapper()
                    .writerWithDefaultPrettyPrinter()
                    .writeValueAsString(persons));
        }
        else {
            out.write("{\"error\":\"Please provide name or category\"}");
        }
	}
	
	@Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        String name = req.getParameter("name");
        int age = Integer.parseInt(req.getParameter("age"));
        double weight = Double.parseDouble(req.getParameter("weight"));
        double height = Double.parseDouble(req.getParameter("height"));
        String gender = req.getParameter("gender");

        String result = service.addPerson(name, age, weight, height, gender);

        resp.setContentType("application/json");
        resp.getWriter().write("{\"message\":\"" + result + "\"}");
	}
	
    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        boolean removed = service.deletePerson(name);

        resp.setContentType("application/json");
        if (removed) {
            resp.getWriter().write("{\"message\":\"Person deleted successfully\"}");
        } else {
            resp.getWriter().write("{\"error\":\"Person not found\"}");
        }
    }
	
}
