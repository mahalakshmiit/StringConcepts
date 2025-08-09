public class SwapString {
    public static void main(String[] args) {
        String a ="Hello";
        String b = "World";

        String temp = a;
        a= b;
        b=temp;
        System.out.println("with third variable :" +a+ " " +b);

        a= "Hello";
        b= "World";
        a = a+b;
        b= a.substring (0,a.length() - b.length());
a= a.substring(b.length());
        System.out.println("Without third variable :" +a+ " " +b);
    }
}
