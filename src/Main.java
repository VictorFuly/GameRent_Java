import models.Client;
import models.Game;

public class Main {
    public static void main(String[] args) {
        Client client01 = new Client("Victor Hugo", "345.534.777-31", 976534223);
        Client client02 = new Client("Ana Maria", "675.432.123-25", 855745673, "anamaria@gmail.com");
        client01.print();
        System.out.println("-------");
        client02.print();
        System.out.println("----------");
        Game game01 = new Game("Shadow of The Colossus", "PS2", "Adventure");
        game01.print();
        game01.setRented();
        game01.print();
    }
}