import java.util.LinkedHashMap;
import java.util.Map;

public class WordCounter {
    private final Map<String, Integer> wordMap = new LinkedHashMap<String, Integer>();

    public void addWord(String word) {
        String key = word.toLowerCase();
        if (wordMap.containsKey(key)) {
            wordMap.put(key, wordMap.get(key) + 1);
        } else {
            wordMap.put(key, 1);
        }
    }

    public void addSentence(String sentence) {
        for (String word : sentence.trim().split(" +")) {
            addWord(word);
        }
    }

    public void outputResults() {
        for (Map.Entry<String, Integer> entry : wordMap.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}
