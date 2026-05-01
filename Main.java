import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter First Document:");
        String doc1 = sc.nextLine();

        System.out.println("Enter Second Document:");
        String doc2 = sc.nextLine();

        Preprocessor p = new Preprocessor();

        String[] words1 = p.process(doc1);
        String[] words2 = p.process(doc2);

        JaccardSimilarity js = new JaccardSimilarity();
        double similarity = js.calculate(words1, words2);

        System.out.println("\nSimilarity: " + similarity + "%");

        if (similarity > 50)
            System.out.println("⚠ High Plagiarism");
        else
            System.out.println("✅ Low Plagiarism");

        FrequencyAnalyzer fa = new FrequencyAnalyzer();
        fa.printWordFrequency(words1);
    }
}