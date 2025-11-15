import java.util.ArrayList;
import java.util.List;

/**
 * Class representing a single Letter.
 */
class Letter {
    private char value;

    public Letter(char value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}

/**
 * Common interface for sentence parts (Word or Punctuation).
 */
interface SentenceElement {
    String toString();
}

/**
 * Class representing Punctuation.
 */
class Punctuation implements SentenceElement {
    private String symbol;

    public Punctuation(String symbol) {
        this.symbol = symbol;
    }

    @Override
    public String toString() {
        return symbol;
    }
}

/**
 * Class representing a Word.
 * Consists of an array of Letter objects.
 */
class Word implements SentenceElement {
    private Letter[] letters;

    public Word(String wordString) {
        this.letters = new Letter[wordString.length()];
        for (int i = 0; i < wordString.length(); i++) {
            this.letters[i] = new Letter(wordString.charAt(i));
        }
    }

    public int length() {
        return letters.length;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Letter l : letters) {
            sb.append(l);
        }
        return sb.toString();
    }
}

/**
 * Class representing a Sentence.
 * Consists of a list of SentenceElements (Words and Punctuation).
 */
class Sentence {
    private List<SentenceElement> elements;

    public Sentence(String sentenceString) {
        elements = new ArrayList<>();
        parseSentence(sentenceString);
    }

    private void parseSentence(String sentenceString) {
        StringBuilder wordBuffer = new StringBuilder();
        
        for (int i = 0; i < sentenceString.length(); i++) {
            char c = sentenceString.charAt(i);

            if (Character.isLetterOrDigit(c)) {
                wordBuffer.append(c);
            } else {
                if (wordBuffer.length() > 0) {
                    elements.add(new Word(wordBuffer.toString()));
                    wordBuffer.setLength(0);
                }
                
                if (!Character.isWhitespace(c)) {
                     elements.add(new Punctuation(String.valueOf(c)));
                }
            }
        }
        if (wordBuffer.length() > 0) {
            elements.add(new Word(wordBuffer.toString()));
        }
    }

    public List<SentenceElement> getElements() {
        return elements;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < elements.size(); i++) {
            sb.append(elements.get(i));
            // Add space if current is Word/Punc and next is Word
            if (i < elements.size() - 1 && 
               (elements.get(i) instanceof Word || elements.get(i) instanceof Punctuation) &&
               (elements.get(i+1) instanceof Word)) {
                sb.append(" ");
            }
        }
        return sb.toString();
    }
}

/**
 * Class representing Text.
 * Consists of a list of Sentences.
 */
class Text {
    private List<Sentence> sentences;

    public Text(String rawText) {
        sentences = new ArrayList<>();
        // Clean extra spaces and tabs
        String cleanedText = rawText.replaceAll("[\\t\\s]+", " ");
        parseText(cleanedText);
    }

    private void parseText(String text) {
        String[] rawSentences = text.split("(?<=[.!?])\\s*");
        for (String rawS : rawSentences) {
            sentences.add(new Sentence(rawS.trim()));
        }
    }

    public List<Sentence> getSentences() {
        return sentences;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Sentence s : sentences) {
            sb.append(s).append(" ");
        }
        return sb.toString().trim();
    }
}

/**
 * Main class for Lab 4 (OOP Variant of Lab 2).
 */
public class lab4 {

    public static void main(String[] args) {
        System.out.println("Lab Work No.4 (OOP Variant)");
        System.out.println("Student: Tsyhanenko Hryhorii, Variant 15\n");

        String rawString = "Java is a powerful    language. Python is also a powerful language. " +
                           "C++ is a complex language.   Java and Python are popular languages.";
        
        int targetLength = 6; 
        String replacementString = "***"; 

        System.out.println("--- Initial Text ---");
        System.out.println(rawString);

        // 1. Create Object Model (Auto-cleans spaces)
        Text textObj = new Text(rawString);
        
        System.out.println("\n--- Cleaned & Parsed Text ---");
        System.out.println(textObj);

        // 2. Execute Business Logic
        processText(textObj, targetLength, replacementString);

        System.out.println("\n--- Result after replacing words of length " + targetLength + " with '" + replacementString + "' ---");
        System.out.println(textObj);
    }

    private static void processText(Text text, int length, String replacement) {
        for (Sentence sentence : text.getSentences()) {
            List<SentenceElement> elements = sentence.getElements();
            
            for (int i = 0; i < elements.size(); i++) {
                SentenceElement el = elements.get(i);
                
                if (el instanceof Word) {
                    Word word = (Word) el;
                    if (word.length() == length) {
                        Word replacementWord = new Word(replacement);
                        elements.set(i, replacementWord);
                    }
                }
            }
        }
    }
}