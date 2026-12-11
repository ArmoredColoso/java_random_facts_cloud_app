import com.sun.net.httpserver.HttpServer;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Random;

public class Main {
    
    // Java App Logic
    public static String getRandomFact() {
	
	// Create an arraylist and add facts to it.
        ArrayList<String> facts = new ArrayList<>();

        facts.add("In Java, ArrayList grows automatically when you call .add()!");
        facts.add("Comparing two Integer objects with == works for numbers between -128 and 127, but returns false for larger numbers like 128");
        facts.add("Scanner reads from System.in, while HttpServer sends text to your browser.");
        facts.add("Object-oriented programming groups data and methods inside a class.");
        facts.add("This Java program is running inside a Docker container on Render!");

        Random random = new Random();
        int index = random.nextInt(facts.size());
        return facts.get(index);
    }

    // Web Server wrapper
    public static void main(String[] args) throws Exception {
        String portEnv = System.getenv("PORT");
        int port = (portEnv != null) ? Integer.parseInt(portEnv) : 8080;

        HttpServer server = HttpServer.create(new InetSocketAddress("0.0.0.0", port), 0);
        server.createContext("/", exchange -> {
            String fact = getRandomFact();
            String html = "<!DOCTYPE html><html><body style='font-family:sans-serif;max-width:600px;margin:50px auto;text-align:center;'>"
                    + "<h1>Java Programming I &mdash; Cloud App New</h1>"
                    + "<p style='font-size:1.2em;padding:20px;background:#f0f4f8;border-radius:8px;'>" + fact + "</p>"
                    + "<button onclick='location.reload()' style='padding:10px 20px;font-size:1em;cursor:pointer;'>New Fact</button>"
                    + "</body></html>";

            byte[] bytes = html.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
            exchange.sendResponseHeaders(200, bytes.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(bytes);
            }
        });

        server.start();
        System.out.println("Server listening on port " + port);
    }
}
