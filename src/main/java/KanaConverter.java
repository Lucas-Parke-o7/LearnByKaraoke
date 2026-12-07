import com.atilika.kuromoji.ipadic.Token;
import com.atilika.kuromoji.ipadic.Tokenizer;

import java.util.List;

/**
 * Converts non-hiragana Japanese characters to hiragana
 * Uses kuromoji to find the word's reading.
 * Uses kuromoji to translate reading to katakana
 * shifts katakana reading to hiragana
 * @author Lucas Parke
 * @version 12/06/2026
 */
public class KanaConverter {

    private final Tokenizer tokenizer = new Tokenizer();

    public String toHiragana(String text) {
        StringBuilder result = new StringBuilder();
        List<Token> tokens = tokenizer.tokenize(text);

        for (int i = 0; i < tokens.size(); i++) {
            Token token = tokens.get(i);
            String reading = token.getReading();

            // if kuromoji can't read it, use original
            if (reading == null || reading.equals("*")) {
                result.append(token.getSurface());
            } else {
                result.append(katakanaToHiragana(reading));
            }
        }
        return result.toString();
    }

    // uses unicode to transalte katakana meaning to hiragana
    public String katakanaToHiragana(String katakana) {
        StringBuilder hiragana = new StringBuilder();
        for (int i = 0; i < katakana.length(); i++) {
            char c = katakana.charAt(i);
            if (c >= 'ァ' && c <= 'ヶ') {
                hiragana.append((char) (c - 0x60));
            } else {
                hiragana.append(c);
            }

        }
        return hiragana.toString();
    }


}
