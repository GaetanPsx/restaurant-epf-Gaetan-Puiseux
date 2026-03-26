package fr.epf.restaurant;

import fr.epf.restaurant.config.AppConfig;
import fr.epf.restaurant.config.WebConfig;
import org.apache.catalina.Context;
import org.apache.catalina.startup.Tomcat;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

public class Main {

    public static void main(String[] args) throws Exception {

        AnnotationConfigApplicationContext rootContext =
                new AnnotationConfigApplicationContext(AppConfig.class);

        AnnotationConfigWebApplicationContext webContext =
                new AnnotationConfigWebApplicationContext();
        webContext.setParent(rootContext);
        webContext.register(WebConfig.class);

        Tomcat tomcat = new Tomcat();
        tomcat.setPort(8080);
        tomcat.getConnector();

        Context ctx = tomcat.addContext("", System.getProperty("java.io.tmpdir"));

        DispatcherServlet dispatcher = new DispatcherServlet(webContext);
        Tomcat.addServlet(ctx, "dispatcher", dispatcher).setLoadOnStartup(1);
        ctx.addServletMappingDecoded("/", "dispatcher");

        tomcat.start();
        System.out.println("============================================================");
        System.out.println("  Serveur démarré sur http://localhost:8080");
        System.out.println("  Swagger UI  : http://localhost:8080/swagger");
        System.out.println("  OpenAPI JSON: http://localhost:8080/v3/api-docs");
        System.out.println("  API disponible :");
        System.out.println("    GET  /api/plats");
        System.out.println("    GET  /api/clients");
        System.out.println("    GET  /api/fournisseurs");
        System.out.println("    GET  /api/ingredients");
        System.out.println("    GET  /api/ingredients/alertes");
        System.out.println("    GET  /api/commandes/client");
        System.out.println("    POST /api/commandes/client");
        System.out.println("    GET  /api/commandes/fournisseur");
        System.out.println("    POST /api/commandes/fournisseur");
        System.out.println("============================================================");
        tomcat.getServer().await();
    }
}
