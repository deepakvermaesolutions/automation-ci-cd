package runnerapi;

import static spark.Spark.*;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

import ai.OpenAIService;

public class RunnerAPI {

    private static final CopyOnWriteArrayList<PrintWriter> clients = new CopyOnWriteArrayList<>();

    public static void main(String[] args) {

        port(8080);
        staticFiles.externalLocation("src/main/resources/public-ui");

        System.out.println("🌍 Runner API running at: http://localhost:8080/");

       
        // 1) LIVE LOG STREAM (SSE)
        
        get("/liveLogs", (req, res) -> {
            res.type("text/event-stream");
            res.header("Cache-Control", "no-cache");
            res.header("Connection", "keep-alive");

            PrintWriter client = res.raw().getWriter();
            clients.add(client);

            return "";
        });

        
        // 2) RUN TESTNG BASED ON SUITE
     
        post("/runTests", (req, res) -> {

            String suite = req.queryParams("suite");
            if (suite == null) suite = "default";
            String env = req.queryParams("env");
            if (env == null) env = "appsa2";

            broadcast("🔥 Starting Automation Execution...");
            broadcast("📌 Selected Suite: " + suite);
            broadcast("🌐 Selected Environment: " + env);

            // ---------- SUITE MAPPING ----------
            String suiteXml = "";

            switch (suite.toLowerCase()) {
                case "sanity":
                    suiteXml = "D:/Deepak/SBC/Security-Bank-AI2/testng-sanity.xml";
                    break;

                case "regression":
                    suiteXml = "D:/Deepak/SBC/Security-Bank-AI2/testng-regression.xml";
                    break;

                case "smoke":
                    suiteXml = "D:/Deepak/SBC/Security-Bank-AI2/testng-smoke.xml";
                    break;

                default:
                    suiteXml = "D:/Deepak/SBC/Security-Bank-AI2/testng.xml";
            }

            broadcast("📂 Running XML → " + suiteXml);

            // ---------- ENV Mapping ----------
            String baseUrl = "";

            switch (env.toLowerCase()) {
                case "appsa2":
                    baseUrl = "https://s1.businessbywire.com/appsa2/login/login";
                    break;

    
                case "appsa":
                    baseUrl = "https://s1.businessbywire.com/appsa/login/login";
                    break;
                    
                case "appacc":
                    baseUrl = "https://s1.businessbywire.com/appacc/login/login";
                    break;
                    
                default:
                    baseUrl = "https://s1.businessbywire.com/appsa2/login/login";
            }

            broadcast("🔗 baseURL → " + baseUrl);

            int pass = 0;
            int fail = 0;
            
            try {

                // RUN MAVEN PROCESS
                ProcessBuilder pb = new ProcessBuilder(
                        "cmd.exe", "/c",
                        "mvn", "clean", "test",
                        "-DsuiteXmlFile.suiteXmlFiles=" + suiteXml,
                        "-Denv=" + env,
                        "-DbaseURL=" + baseUrl
                );
              
                pb.redirectErrorStream(true);
                Process process = pb.start();

                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(process.getInputStream())
                );

                String line;
                while ((line = reader.readLine()) != null) {
                    broadcast(line);

                    if (line.contains("Tests run:")) {
                        fail = extractInt(line, "Failures:");
                        pass = extractInt(line, "Tests run:") - fail;
                    }
                }

                process.waitFor();

                broadcast("📄 Waiting for Extent report...");

             // ⭐ FIX: Report wait logic
             Path generatedReport = Path.of("D:/Deepak/Execl_File/AutomationReport.html");
             for (int i = 0; i < 10; i++) {
                 if (Files.exists(generatedReport)) break;
                 Thread.sleep(5000);
             }

             broadcast("📄 Copying Final Report...");
                Path uiReport = Path.of("D:/Deepak/SBC/Security-Bank-AI2/src/main/resources/public-ui/AutomationReport.html");
                

                try {
                    Files.copy(generatedReport, uiReport, StandardCopyOption.REPLACE_EXISTING);
                    broadcast("📄 Report Updated for UI!");
                } catch (Exception ex) {
                    broadcast("❌ Failed to Copy Report: " + ex.getMessage());
                }

                broadcast("✅ Execution Completed!");

            } catch (Exception e) {
                broadcast("❌ ERROR: " + e.getMessage());
            }

            // Return JSON to UI
            return "{\"pass\":" + pass + ",\"fail\":" + fail + "}";
        });
        
     // 3) AI TEST CASE GENERATION
     // ==========================================================
     post("/generateTestCase", (req, res) -> {

         res.type("application/json");

         try {
             String body = req.body();
             JSONObject json = new JSONObject(body);
             String steps = json.getString("steps");

             broadcast("🤖 AI Request Received: " + steps);

             // Call OpenAI class
             String code = OpenAIService.generateTestCase(steps);

             broadcast("🤖 AI Response received");

             return new JSONObject()
                     .put("status", "success")
                     .put("code", code)
                     .toString();

         } catch (Exception ex) {
             ex.printStackTrace();
             return new JSONObject()
                     .put("status", "error")
                     .put("message", ex.getMessage())
                     .toString();
         }
     });
     
     post("/login", (req, res) -> {

    	    JSONObject json = new JSONObject(req.body());

    	    String user = json.getString("username");
    	    String pass = json.getString("password");

    	    // 🔐 Simple credential (for internal use)
    	    if ("admin".equals(user) && "admin123".equals(pass)) {
    	        return new JSONObject()
    	                .put("status", "success")
    	                .toString();
    	    }

    	    res.status(401);
    	    return new JSONObject()
    	            .put("status", "fail")
    	            .toString();
    	});
 }

 
    // UTIL: SEND MESSAGE TO UI + ECLIPSE
  
    private static void broadcast(String msg) {

        System.out.println("[LIVE] " + msg);

        for (PrintWriter client : clients) {
            try {
                client.write("data: " + msg + "\n\n");
                client.flush();
            } catch (Exception ex) {
                clients.remove(client);
            }
        }
    }

    private static int extractInt(String line, String key) {
        int idx = line.indexOf(key);
        if (idx == -1) return 0;

        String sub = line.substring(idx + key.length()).trim();
        return Integer.parseInt(sub.split(",")[0].trim());
    }
}
