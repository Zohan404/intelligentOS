package icj06o.intelligentos.llm;

import icj06o.intelligentos.model.View;

import java.util.Arrays;

public class LLMRequest {
    private String prompt;
    private CommandContext context;

    public LLMRequest(String userInput, CommandContext context) {
        this.prompt = buildPrompt(userInput, context);
        this.context = context;
    }

    private String buildPrompt(String userInput, CommandContext context) {

        return "Értelmeznéd a következő parancsot egy operációs rendszer kezelőfelületén?\n" +
                "Felhasználói bemenet: \"" + userInput + "\"\n" +
                "Jelenlegi mappa/menü: " + context.getCurrentMenu() + "\n" +
                "Felhasználói szerepkör: " + context.getUserRole() + "\n" +
                "Elérhető parancsok: " + String.join(", ", context.getAvailableCommands()) + "\n" +
                "Elérhető mappák/menük: " + String.join(", ", context.getAvailableMenus()) + "\n" +
                "Elérhető alkalmazások: " + String.join(", ", context.getAvailableApps()) + "\n" +
                "Elérhető mappa nézetek: " + Arrays.toString(View.values()) + "\n" +
                "Kérem, válaszolj JSON formátumban: {\"command\": \"parancsnév\", \"parameters\": [\"1. paraméter\", \"2. paraméter\"]}\n" +
                "A parancsok esetében csak az első két szó a parancs neve, a harmadik és negyedik szó a két paramétert jelöli. Néha kevesebb a paraméter." +
                "Kérem, mindig POZITÍV indexet adj vissza a paraméterben, 1-től indexelve, és ne nevet! Csak akkor adj vissza 0-t, ha a felhasználó azt kéri, hogy lépj vissza (az előző mappába), vagy a nullás mappát szeretné választani." +
                "Ha a felhasználó egy alkalmazást névvel hivatkozik (pl. 'gps'), akkor keresd meg az indexét az 'Elérhető alkalmazások' listában, és azt a számot add vissza. Példa: ha 'gps' a 3. alkalmazás a listában, akkor 'parameters': [\"3\"] legyen." +
                "A nézetnél, mindig a nézet egész nevét add vissza. Akkor is az appstore parancsot válaszd még, amikor letöltést kér a felhasználó.";
    }

    public String getPrompt() {
        return prompt;
    }

    public void setPrompt(String prompt) {
        this.prompt = prompt;
    }

    public CommandContext getContext() {
        return context;
    }

    public void setContext(CommandContext context) {
        this.context = context;
    }
}
