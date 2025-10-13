package API;

import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.servlet.ServletContextHandler;
import org.eclipse.jetty.servlet.ServletHolder;
import org.eclipse.jetty.server.handler.ResourceHandler;
import org.eclipse.jetty.server.handler.HandlerList;

public class BMIServer {

    public static void main(String[] args) throws Exception {
        // Use Railway's assigned PORT or default to 8080
        int port;
        String portEnv = System.getenv("PORT");
        String portProp = System.getProperty("PORT");
        if (portProp != null) {
            port = Integer.parseInt(portProp);
        } else if (portEnv != null) {
            port = Integer.parseInt(portEnv);
        } else {
            port = 8080;
        }
        Server server = new Server(port);

        // Context handler for servlets
        ServletContextHandler servletContext = new ServletContextHandler(ServletContextHandler.SESSIONS);
        servletContext.setContextPath("/");
        servletContext.addServlet(new ServletHolder(new BMIServlet()), "/bmi");

        // Resource handler for static files
        ResourceHandler resourceHandler = new ResourceHandler();
        resourceHandler.setDirectoriesListed(true);
        resourceHandler.setResourceBase("src/main/webapp");
        resourceHandler.setWelcomeFiles(new String[]{"index.html"});

        // Combine handlers
        HandlerList handlers = new HandlerList();
        handlers.addHandler(resourceHandler);
        handlers.addHandler(servletContext);

        server.setHandler(handlers);

        server.start();
        System.out.println("✅ Server started on port " + port);
        server.join();
    }
}
