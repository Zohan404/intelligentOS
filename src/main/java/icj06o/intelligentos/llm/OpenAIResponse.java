package icj06o.intelligentos.llm;

public class OpenAIResponse {
    private OpenAIChoice[] choices;

    public OpenAIResponse(OpenAIChoice[] choices) {
        this.choices = choices;
    }

    public OpenAIChoice[] getChoices() {
        return choices;
    }

    public void setChoices(OpenAIChoice[] choices) {
        this.choices = choices;
    }
}
