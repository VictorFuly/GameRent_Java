import models.Client;
import models.Game;
import models.Store;

public class Main {
    public static void main(String[] args) {
        Game game01 = new Game("Shadow of The Colossus", "PS2", "Action");
        Client client01 = new Client("João Victor", "198.234.112-54", 9873523);
        game01.displayDetails();
        System.out.println("...");
        client01.displayDetails();
        System.out.println("---------------------");
        Game game02 = new Game("Katamary Damacy", "Xbox 360", "Adventure", 2003);
        Client client02 = new Client("Pedro Emanuel", "198.234.112-54", 9873523, "predrin@gmail.com");
        client02.displayDetails();
        System.out.println("...");
        game02.displayDetails();
        System.out.println("---------------------");
        Store store01 = new Store("Game Rent");
        store01.setCatalogGames(new Game[]{game01, game02});
        store01.setListClients(new Client[]{client01, client02});
        store01.displayCatalogGames();
        System.out.println("---------------------------");
        store01.displayListClients();
        System.out.println("--------------");
        store01.displayDetails();

    }
}