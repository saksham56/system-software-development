public class WordProcessor implements Counter {
    private String text;

    public WordProcessor(String text) {
        this.text = text;
    }

    public WordProcessor() {
        this("");
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    private String choose(String sentence) {
        return (sentence != null) ? sentence : text;
    }

    @Override
    public int countWords(String sentence) {
        String s = choose(sentence).trim();
        if (s.isEmpty()) {
            return 0;
        }

        return s.split(" +").length;
    }

    @Override
    public int countLetters(String sentence) {
        String s = choose(sentence);
        int letters = 0;

        for (int i = 0; i < s.length(); i++) {
            if (Character.isLetter(s.charAt(i))) {
                letters++;
            }
        }
        return letters;
    }

    @Override
    public int getLength(String sentence) {
        return choose(sentence).length();
    }
}
