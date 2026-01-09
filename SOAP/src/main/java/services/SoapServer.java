package services;

import com.sun.net.httpserver.*;
import jakarta.xml.ws.Endpoint;
import java.io.IOException;
import java.net.InetSocketAddress;

public class SoapServer {
    public static void main(String[] args) {
        try {
            int port = 9095;
            String path = "/SOAP/CardValidator";
            
            // Créer le serveur HTTP
            HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
            
            // Publier le service SOAP
            String url = "http://localhost:" + port + path;
            Endpoint endpoint = Endpoint.create(new CardValidator());
            
            // Créer le contexte
            HttpContext context = server.createContext(path);
            endpoint.publish(context);
            
            // Ajouter un filtre CORS
            context.getFilters().add(new Filter() {
                @Override
                public void doFilter(HttpExchange exchange, Chain chain) throws IOException {
                    // Ajouter les headers CORS à toutes les réponses
                    Headers responseHeaders = exchange.getResponseHeaders();
                    responseHeaders.add("Access-Control-Allow-Origin", "*");
                    responseHeaders.add("Access-Control-Allow-Methods", "POST, GET, OPTIONS");
                    responseHeaders.add("Access-Control-Allow-Headers", "Content-Type, SOAPAction");
                    responseHeaders.add("Access-Control-Max-Age", "3600");
                    
                    // Gérer les requêtes OPTIONS (preflight CORS)
                    if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
                        exchange.sendResponseHeaders(200, -1);
                        exchange.close();
                        return;
                    }
                    
                    // Continuer avec la requête normale
                    chain.doFilter(exchange);
                }

                @Override
                public String description() {
                    return "CORS Filter";
                }
            });
            
            server.setExecutor(null);
            server.start();

            System.out.println("✅ Serveur Jakarta démarré avec support CORS !");
            System.out.println("🔗 WSDL : " + url + "?wsdl");
            System.out.println("🌐 Port : " + port);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}