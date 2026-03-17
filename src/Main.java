package Question1;
public class Main {
    public static void main(String[] args) {
        Baseball baseball = new Baseball("Nike");

        baseball.bounce();
        baseball.toss();
        System.out.println(baseball.getBrandName());


        Football football = new Football("NFL");

        football.bounce();
        football.toss();
        System.out.println(football.getBrandName());

    }
}