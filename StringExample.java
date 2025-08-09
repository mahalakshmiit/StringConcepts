
public class StringExample {
    public static void main(String[] args) {
        String str = "Hello";
        String mystr = "Hello";
        String str1 = new String("Hello");

        System.out.println(str1);
        System.out.println(str);
        System.out.println(str == mystr);
        System.out.println(str == str1);
        System.out.println(str.equals(str1));

        String str2 = str.concat("World");
        System.out.println(str2);

        String str3 = "java";
        String str4 = "java";
        System.out.println(str3 + str4);
        System.out.println(str3.concat(str4));
    }
}
