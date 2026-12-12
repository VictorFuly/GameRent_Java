import domain.Client;
import domain.Game;

public class Main {
    public static void main(String[] args) {
        Game game01 = new Game("Shadow of The Colossus",2005);
        game01.setPlatforms(new String[]{"PS2"});
        Game game02 = new Game("Katamary Damacy", 2004, "Adventure");
        game02.setPlatforms(new String[]{"Ps2", "PC", "Nintendo Switch"});

        game01.print();
        System.out.println("________________________");
        game02.print();


        System.out.println("______________________");

        Client client01 = new Client("Leonardo", "leozinGamer@gmail.com", 987656655);
        client01.print();
    }
}