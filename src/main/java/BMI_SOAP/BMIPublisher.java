package BMI_SOAP;

import jakarta.xml.ws.Endpoint;

public class BMIPublisher {

	public static void main(String[] args) {

        Endpoint.publish("http://localhost:8081/bmi", new BMIServiceImpl());
        System.out.println("✅ BMI SOAP Service running at http://localhost:8081/bmi?wsdl");
    }

}
