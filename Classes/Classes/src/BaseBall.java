public class BaseBall extends Ball {

    public boolean isNBA;

    public BaseBall(String bName){
        name = bName;
    }
    public BaseBall(String bName, String bColor){
        color = bColor;
        name = bName;
    }

    public BaseBall(String bName,String bColor, int bCapacity){
        color = bColor;
        name = bName;
        capacity = bCapacity;
    }

    public BaseBall(String bName,String bColor, int bCapacity, int bBounceRate){
        color = bColor;
        name = bName;
        capacity = bCapacity;
        bounceRate = bBounceRate;
    }

    public boolean isNBA() {
        if (isNBA == true){
            return true;
        } else {
            return false;
        }
    }

    public void bounce(){
        System.out.println("Baseball ball is bouncing!");
    }

    public void deflect(){
        System.out.println("Baseball ball is deflecting!");
    }
}