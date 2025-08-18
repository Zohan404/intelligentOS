package icj06o.intelligentos.llm;

public class CommandInterpretation {
    private String command;
    private String[] parameters;

    public CommandInterpretation(String command, String[] parameters) {
        this.command = command;
        this.parameters = parameters;
    }

    public String getCommand() {
        return command;
    }

    public void setCommand(String command) {
        this.command = command;
    }

    public String[] getParameters() {
        return parameters;
    }

    public void setParameters(String[] parameters) {
        this.parameters = parameters;
    }
}
