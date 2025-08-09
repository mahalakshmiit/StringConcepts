public class LongestWord {
    public static void main(String[] args) {
        String sentense = "java is Oops concept";
        String [] words = sentense .split(" ");
        String longest = "";

        for (String word : words){
            if (word.length()> longest.length()) {
                longest = word;
            }

        }
        System.out.println("Longest word:  " + longest);
    }
}
