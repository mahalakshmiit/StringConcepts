public class Substring {
    public static void main(String[] args) {
        String text = "banana";
        String sub = "an";
        int count = 0;
        int index = 0;

        while ((index = text.indexOf(sub,index)) != -1){
            count ++;
            index++;

        }
        System.out.println("count" + count);
    }
}
