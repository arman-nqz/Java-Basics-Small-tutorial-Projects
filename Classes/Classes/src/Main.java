public class Main{

    public static void main(String[] args){

        BaseBall baseball = new BaseBall("Red");
        System.out.println(baseball.color);

        baseball.isNBA = true;

        baseball.bounce();
        baseball.deflect();
        System.out.println(baseball.isNBA);
    }
}