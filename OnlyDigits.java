public class OnlyDigits {
    public static void main(String[] args) {
        String str = "01";
        boolean isDigits = str.matches("[0-9]");
        System.out.println(isDigits);
    }
}
