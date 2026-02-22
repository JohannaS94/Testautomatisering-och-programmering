import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class translatorTester {

    private final morsetranslator translator = new morsetranslator();

    @Test
void testaEnglishToMorse_HEJ(){
    assertEquals(".... . .---", translator.toMorse("HEJ"));
    }

    @Test
    void testLetterF() {
        assertEquals("..-.", translator.toMorse("F"));
    }
        @Test
        void testEmptyMorseInput() {
            assertThrows(IllegalArgumentException.class,
                    () -> translator.toEnglish("   "));
        }

    @Test
    void testEnglishToMorse_HelloWorld() {
        assertEquals(".... . .-.. .-.. --- .-- --- .-. .-.. -..",
                translator.toMorse("HELLO WORLD"));
    }

    @Test
    void testInvalidEnglishCharacter() {
        assertThrows(IllegalArgumentException.class,
                () -> translator.toMorse("HEJ!"));
    }

    }
