package hw2.analyzer;


import java.util.List;

import org.junit.Test;
import org.junit.jupiter.api.Assertions;

interface TextAnalyzer {
    Label processText(String text);
}

enum Label {
    SPAM, NEGATIVE, TOO_LONG, OK
}

abstract class KeywordAnalyzer implements TextAnalyzer {
    protected String[] keywords;
    protected abstract Label getLabel();

    @Override
    public Label processText(String text) {
        for (String keyword : keywords) {
            if (text.contains(keyword)) {
                if (keyword.equals(":|") && text.contains(":||")) {
                    if (!text.replace(":||", " ").contains(":|")) {
                        continue;
                    }
                }
                return getLabel();
            }
        }
        return Label.OK;
    }
}

class SpamAnalyzer extends KeywordAnalyzer {
    public SpamAnalyzer(List<String> spamKeywords) {
        this.keywords = spamKeywords.toArray(new String[0]);
    }
    @Override
    protected Label getLabel() { return Label.SPAM; }
}

class NegativeTextAnalyzer extends KeywordAnalyzer {
    public NegativeTextAnalyzer() {
        this.keywords = new String[]{":(", "=(", ":|"};
    }
    @Override
    protected Label getLabel() { return Label.NEGATIVE; }
}

class TooLongTextAnalyzer implements TextAnalyzer {
    private final int maxLength;
    public TooLongTextAnalyzer(int maxLength) {
        this.maxLength = maxLength;
    }
    @Override
    public Label processText(String text) {
        return text.length() > maxLength ? Label.TOO_LONG : Label.OK;
    }
}

public class TextAnalyzerTest {

    @Test
    public void tooLongTextTest() {
        TooLongTextAnalyzer tooLongTextAnalyzer = new TooLongTextAnalyzer(3);
        Assertions.assertEquals(Label.TOO_LONG, tooLongTextAnalyzer.processText("123123"));
        Assertions.assertEquals(Label.OK, tooLongTextAnalyzer.processText("12"));
    }

    @Test
    public void spamTextTest() {
        SpamAnalyzer spamAnalyzer = new SpamAnalyzer(List.of("kek", "lol"));
        Assertions.assertEquals(Label.SPAM, spamAnalyzer.processText("kek 123"));
        Assertions.assertEquals(Label.OK, spamAnalyzer.processText("123"));
        Assertions.assertEquals(Label.SPAM, spamAnalyzer.processText("123 lol"));
    }

    @Test
    public void negativeTextTest() {
        NegativeTextAnalyzer negativeTextAnalyzer = new NegativeTextAnalyzer();
        Assertions.assertEquals(Label.NEGATIVE, negativeTextAnalyzer.processText("hello :("));
        Assertions.assertEquals(Label.NEGATIVE, negativeTextAnalyzer.processText(":) =("));
        Assertions.assertEquals(Label.NEGATIVE, negativeTextAnalyzer.processText("))) :|"));
        Assertions.assertEquals(Label.OK, negativeTextAnalyzer.processText("))) :||"));
    }
}
