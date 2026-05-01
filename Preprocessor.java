public class Preprocessor {

    public String[] process(String text) {
        text = text.toLowerCase();
        text = text.replaceAll("[^a-zA-Z ]", "");
        return text.split("\\s+");
    }
}