package icj06o.intelligentos.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import icj06o.intelligentos.llm.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class LLMService {
    @Value("${openai.api.key}")
    private String apiKey;

    private static final String LLM_API_URL = "https://api.openai.com/v1/chat/completions";
    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;

    public LLMService() {
        this.restTemplate = new RestTemplate();
        this.objectMapper = new ObjectMapper();
    }

    public CommandInterpretation interpretation(String naturalLanguageInput, CommandContext context) {
        try {
            LLMRequest llmRequest = new LLMRequest(naturalLanguageInput, context);
            OpenAIRequest openAiRequest = new OpenAIRequest(llmRequest.getPrompt());

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(apiKey);

            String requestBody = objectMapper.writeValueAsString(openAiRequest);
            HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

            ResponseEntity<OpenAIResponse> response =
                    restTemplate.postForEntity(LLM_API_URL, entity, OpenAIResponse.class);

            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                return parseOpenAIResponse(response.getBody());
            }
        } catch (Exception e) {
            System.out.println("LLM szolgáltatás nem érhető el: " + e.getMessage());
        }

        return new CommandInterpretation("unknown", new String[]{});
    }

    private CommandInterpretation parseOpenAIResponse(OpenAIResponse response) {
        try {
            if (response.getChoices() != null && response.getChoices().length > 0) {
                String content = response.getChoices()[0].getMessage().getContent();

                JsonNode jsonNode = objectMapper.readTree(content);
                String command = jsonNode.get("command").asText();

                String[] parameters = new String[0];
                if (jsonNode.has("parameters") && jsonNode.get("parameters").isArray()) {
                    ArrayNode paramArray = (ArrayNode) jsonNode.get("parameters");
                    parameters = new String[paramArray.size()];
                    for (int i = 0; i < paramArray.size(); i++) {
                        parameters[i] = paramArray.get(i).asText();
                    }
                }

                return new CommandInterpretation(command, parameters);
            }
        } catch (Exception e) {
            System.out.println("Válasz feldolgozási hiba: " + e.getMessage());
        }

        return new CommandInterpretation("unknown", new String[]{});
    }

}
