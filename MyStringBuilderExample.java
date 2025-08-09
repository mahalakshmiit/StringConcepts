

public class MyStringBuilderExample {
    public static void main(StringExample[] args) {
        StringBuilder s = new StringBuilder("Hello");

        s.append(" World ");
        System.out.println(s);

        s.insert(6, "java");
        System.out.println(s);

        s.reverse();
        System.out.println(s);

        s.delete(6, 18);
        System.out.println(s);

        s.isEmpty();
        System.out.println(s);
        s.length();
        System.out.println(s);

        s.replace(1, 16 , "hello");
        System.out.println(s);

        s.indexOf("World");
        System.out.println(s);
        s.codePoints();
        System.out.println(s);

        s.subSequence(2,5);
        System.out.println(s);
    }
}

