import models.Client;
import models.Game;

public class Main {
    public static void main(String[] args) {
        Game game01 = new Game("Shadow of The Colossus", "PS2", "Action");
        game01.displayDetails();
        System.out.println("---------------------");
        Game game02 = new Game("Katamary Damacy", "Xbox 360", "Adventure", 2003);
        game02.displayDetails();
    }
}