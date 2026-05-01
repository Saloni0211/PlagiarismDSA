import java.util.*;

public class JaccardSimilarity {

    public double calculate(String[] words1, String[] words2) {

        Set<String> set1 = new HashSet<>();
        Set<String> set2 = new HashSet<>();

        for (String w : words1) set1.add(w);
        for (String w : words2) set2.add(w);

        Set<String> intersection = new HashSet<>(set1);
        intersection.retainAll(set2);

        Set<String> union = new HashSet<>(set1);
        union.addAll(set2);

        return (double) intersection.size() / union.size() * 100;
    }
}