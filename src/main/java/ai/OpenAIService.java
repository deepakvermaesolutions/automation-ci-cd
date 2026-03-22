package ai;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import org.json.JSONObject;

public class OpenAIService {

    private static final String OPENAI_URL = "https://api.openai.com/v1/responses";
    
    // 🔴 PUT YOUR OPENAI KEY HERE
    private static final String OPENAI_API_KEY = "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";

    // 🔴 BEST PRACTICE: ENV VARIABLE USE KAR
    // setx OPENAI_API_KEY "sk-proj-XXXX"
    //private static final String OPENAI_API_KEY = System.getenv("OPENAI_API_KEY");
    
    

    public static String generateTestCase(String steps) {

        try {
            JSONObject payload = new JSONObject();
            payload.put("model", "gpt-4o-mini");

            // ✅ NEW API USES "input" (NOT messages)
            payload.put(
                "input",
                "You are a senior QA Automation Engineer.\n" +
                "Generate clean Selenium + TestNG Java code using Page Object Model.\n\n" +
                "Test Steps:\n" + steps
            );

            payload.put("temperature", 0.2);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(OPENAI_URL))
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + OPENAI_API_KEY)
                    .POST(HttpRequest.BodyPublishers.ofString(payload.toString()))
                    .build();

            HttpClient client = HttpClient.newHttpClient();
            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            System.out.println("OpenAI Raw Response:\n" + response.body());

            JSONObject json = new JSONObject(response.body());

            // ❌ HANDLE API ERROR
            if (json.has("error")) {
                return "❌ OpenAI API Error: " +
                        json.getJSONObject("error").getString("message");
            }

            // ✅ CORRECT RESPONSE PARSING (Responses API)
            return json
                    .getJSONArray("output")
                    .getJSONObject(0)
                    .getJSONArray("content")
                    .getJSONObject(0)
                    .getString("text");

        } catch (Exception e) {
            return "❌ OpenAI Error: " + e.getMessage();
        }
    }
}
