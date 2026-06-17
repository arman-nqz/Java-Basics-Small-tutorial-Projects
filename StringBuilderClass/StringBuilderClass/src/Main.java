public class Main {
    public static void main(String[] args) {

        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Hello");
        stringBuilder.append(" World!");
        stringBuilder.delete(2, 5);

        System.out.println(stringBuilder);
        System.out.println(stringBuilder.capacity());
    }
}