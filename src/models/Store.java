package models;

public class Store {
    private String name;
    private Game[] catalogGames;
    private int totalGames;
    private int totalClients;
    private Client[] listClients;

    public Store(String name) {
        setName(name);
    }

    public void displayDetails() {
        System.out.println("Store Name: " + name);
        System.out.println("Total Games: " + totalGames);
        System.out.println("Total Clients: " + totalClients);
    }

    public void displayCatalogGames() {
        for (Game game : catalogGames) {
            System.out.println("- " + game.getName() + "(" + game.getPlatform() + ")");
        }
    }

    public void displayListClients() {
        for (Client client : listClients) {
            System.out.println("- " + client.getName());
        }
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            System.out.println("Store Name Empty or Invalid.");
            return;
        }
        this.name = name;
    }


    public String getName() {
        return name;
    }

    public Game[] getCatalogGames() {
        return catalogGames;
    }

    public void setCatalogGames(Game[] catalogGames) {
        if(catalogGames == null) {
            System.out.println("Register games invalid.");
            return;
        }
        this.catalogGames = catalogGames;
        totalGames = catalogGames.length;
    }

    public int getTotalGames() {
        return totalGames;
    }

    public int getTotalClients() {
        return totalClients;
    }

    public Client[] getListClients() {
        return listClients;
    }

    public void setListClients(Client[] listClients) {
        if (listClients == null) {
            System.out.println("Register clients invalid.");
            return;
        }
        this.listClients = listClients;
        totalClients = listClients.length;
    }
}
