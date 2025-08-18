package icj06o.intelligentos.llm;

import com.fasterxml.jackson.annotation.JsonProperty;

public class OpenAIRequest {
    private String model;
    private OpenAIMessage[] messages;
    private double temperature;
    @JsonProperty("max_tokens")
    private int maxTokens;

    public OpenAIRequest(String prompt) {
        this.model = "gpt-3.5-turbo";
        this.messages = new OpenAIMessage[]{
                new OpenAIMessage("system", "Te egy operációs rendszer parancs értelmező vagy. Válaszolj mindig JSON formátumban."),
                new OpenAIMessage("user", prompt)
        };
        this.temperature = 0.1;
        this.maxTokens = 100;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public OpenAIMessage[] getMessages() {
        return messages;
    }

    public void setMessages(OpenAIMessage[] messages) {
        this.messages = messages;
    }

    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    public int getMaxTokens() {
        return maxTokens;
    }

    public void setMaxTokens(int max_tokens) {
        this.maxTokens = max_tokens;
    }
}
