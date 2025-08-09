public class WordCount {
    public static void main(String[] args) {
        String sentense = "java is fun";
        String [] words = sentense.trim().split("\\s+");
        System.out.println("Word Count" + words.length);
    }
}
