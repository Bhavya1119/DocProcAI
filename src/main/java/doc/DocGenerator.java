package doc;

import graph.DependencyGraph;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import io.github.cdimascio.dotenv.Dotenv;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Author - Bhavya Joshi
 * Date - 26/08/2025
 */
public class DocGenerator {

    private static final Logger logger = LoggerFactory.getLogger(DocGenerator.class);
    private static final Dotenv dotenv = Dotenv.load();
    private static final String GEMINI_API_KEY = dotenv.get("GOOGLE_API_KEY");

    public static String generateReadmeSummary(DependencyGraph graph) {
        logger.info("Generating Project Summary ...");
        try {
            String prompt = "Analyze this Java project dependency graph and summarize its components for a technical README." +
                    " Beautify it using Markdown:\n" + graphToPrompt(graph);

            Client client = Client.builder().apiKey(GEMINI_API_KEY).build();
            GenerateContentResponse response = client.models.generateContent(
                    "gemini-2.5-flash",
                    prompt,
                    null
            );
            return response.text();
        } catch (Exception e) {
            return "AI summary could not be generated: " + e.getMessage();
        }
    }

    //Flatten graph to get Multiple Short prompts for each graph node
    private static String graphToPrompt(DependencyGraph graph) {
        StringBuilder sb = new StringBuilder();
        sb.append("Classes: ").append(graph.getClasses()).append("\n");
        sb.append("Methods: ").append(graph.getMethods()).append("\n");
        sb.append("Calls: ").append(graph.getMethodCalls()).append("\n");
        return sb.toString();
    }
}
