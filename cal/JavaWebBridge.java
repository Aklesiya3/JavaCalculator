package cal;
import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.nio.file.Files;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class JavaWebBridge {
    public static void main(String[] args) throws IOException {
        int port = 8081;
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/", new StaticHandler());
        server.createContext("/api", new ApiHandler());
        server.setExecutor(null);
        System.out.println("JavaCalculator Web UI: http://localhost:" + port);
        server.start();
    }

    static class StaticHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange t) throws IOException {
            byte[] response;
            File f = new File("index.html");
            if (f.exists())
                response = Files.readAllBytes(f.toPath());
            else
                response = "<h1>Error: index.html not found</h1>".getBytes();
            t.sendResponseHeaders(200, response.length);
            t.getResponseBody().write(response);
            t.getResponseBody().close();
        }
    }

    static class ApiHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange t) throws IOException {
            try {
                Map<String, String> params = queryToMap(t.getRequestURI().getQuery());
                String op = params.get("op");
                double v1 = Double.parseDouble(params.getOrDefault("v1", "0"));
                double v2 = Double.parseDouble(params.getOrDefault("v2", "0"));

                Registry reg = LocateRegistry.getRegistry("localhost", 1199);
                JavaCalcInterface svc = (JavaCalcInterface) reg.lookup("JavaCalcService");

                double r = 0;
                switch (op) {
                    case "add":
                        r = svc.add(v1, v2);
                        break;
                    case "sub":
                        r = svc.sub(v1, v2);
                        break;
                    case "mul":
                        r = svc.mul(v1, v2);
                        break;
                    case "div":
                        r = svc.div(v1, v2);
                        break;
                    case "square":
                        r = svc.square(v1);
                        break;
                    case "sin":
                        r = svc.sin(v1);
                        break;
                    case "cos":
                        r = svc.cos(v1);
                        break;
                    case "tan":
                        r = svc.tan(v1);
                        break;
                    case "asin":
                        r = svc.asin(v1);
                        break;
                    case "acos":
                        r = svc.acos(v1);
                        break;
                    case "atan":
                        r = svc.atan(v1);
                        break;
                }
                String res = String.valueOf(r);
                t.sendResponseHeaders(200, res.length());
                t.getResponseBody().write(res.getBytes());
                t.getResponseBody().close();
            } catch (Exception e) {
                t.sendResponseHeaders(500, 0);
                t.getResponseBody().close();
            }
        }
    }

    private static Map<String, String> queryToMap(String query) {
        Map<String, String> result = new HashMap<>();
        if (query == null)
            return result;
        for (String param : query.split("&")) {
            String[] entry = param.split("=");
            if (entry.length > 1)
                result.put(entry[0], entry[1]);
        }
        return result;
    }
}
