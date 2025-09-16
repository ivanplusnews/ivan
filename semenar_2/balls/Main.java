package balls;

public class Main 
{
    public static void main(String[] args) 
    {
        Ball ball_1 = new Ball(0.0, 0.0);

        System.out.println(ball_1);
        ball_1.move(27.5, 80);
        System.out.println(ball_1);
        ball_1.move(12.5, 20);
    }
}
