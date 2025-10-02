package speedster;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Speedster speedster = new Speedster();
        speedster.setFullname("zeynal");
        speedster.setTeamName("bmw");
        speedster.setMaxSpeed(300);
        System.out.println(speedster);
        speedster.race();
    }
}
