import java.util.HashMap;
import java.util.Map;


public class morsetranslator {
    private static final Map<Character, String> englishToMorse = new HashMap<>();
    private static final Map<String, Character> morseToEnglish = new HashMap<>();

    static {
        englishToMorse.put('A', ".-");
        englishToMorse.put('B', "-...");
        englishToMorse.put('C', "-.-.");
        englishToMorse.put('D', "-..");
        englishToMorse.put('E', ".");
        englishToMorse.put('F', "..-.");
        englishToMorse.put('G', "--.");
        englishToMorse.put('H', "....");
        englishToMorse.put('I', "..");
        englishToMorse.put('J', ".---");
        englishToMorse.put('K', "-.-");
        englishToMorse.put('L', ".-..");
        englishToMorse.put('M', "--");
        englishToMorse.put('N', "-.");
        englishToMorse.put('O', "---");
        englishToMorse.put('P', ".--.");
        englishToMorse.put('Q', "--.-");
        englishToMorse.put('R', ".-.");
        englishToMorse.put('S', "...");
        englishToMorse.put('T', "-");
        englishToMorse.put('U', "..-");
        englishToMorse.put('V', "...-");
        englishToMorse.put('W', ".--");
        englishToMorse.put('X', "-..-");
        englishToMorse.put('Y', "-.--");
        englishToMorse.put('Z', "--..");

        for (Map.Entry<Character, String> entry : englishToMorse.entrySet()) {
            morseToEnglish.put(entry.getValue(), entry.getKey());
        }
    }

    public String toMorse(String text) {
        if (text == null || text.trim().isEmpty()) {
            throw new IllegalArgumentException("Texten får inte vara tom.");
        }
        StringBuilder sb = new StringBuilder();
        text = text.toUpperCase();

        for (char c : text.toCharArray()) {
            if (c == ' ') {
                continue;
            }
            if (!englishToMorse.containsKey(c)) {
                throw new IllegalArgumentException(("Otillåten bokastav: " + c));
            }
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(englishToMorse.get(c));
        }
        return sb.toString();
    }

    public String toEnglish(String morse) {
        if (morse == null || morse.trim().isEmpty()) {
            throw new IllegalArgumentException("Morsekoden får inte vara tom.");
        }
        for (char c : morse.toCharArray()) {
            if (c != '.' && c != '-' && c != ' ') {
                throw new IllegalArgumentException("Otillåtet tecken i morsekod: " + c);
            }
        }

        StringBuilder sb = new StringBuilder();
        String[] parts = morse.trim().split("\\s+");

        for (String code : parts) {
            if (!morseToEnglish.containsKey(code)) {
                throw new IllegalArgumentException("okänd morsekod: " + code);
            }
            sb.append(morseToEnglish.get(code));
        }
        return sb.toString();
    }
}