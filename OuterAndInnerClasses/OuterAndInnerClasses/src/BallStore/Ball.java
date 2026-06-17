package BallStore;

public class Ball { //Outer Class
    private String ballName;
    private int ballSize;

    public void setUpBall(){
        new orangeBall().setUpOrangeBall();
    }

    //Inner classes
    class orangeBall{
        public void setUpOrangeBall(){
            ballName = "Inside Inner Class Ball";
            ballSize = 23;

            System.out.println(ballName + ", "+ballSize);
        }
    }
}
