package models;

public class Game {
    private String name;
    private String platform;
    private String genre;
    private int year;
    private boolean canRent = false;


    // Constructor
    public Game(String name, String platform, String gender) {
        setName(name);
        setPlatform(platform);
        setGender(gender);
    }

    public Game(String name, String platform, String gender, int year) {
        this(name, platform, gender);
        setYear(year);
    }


    // Object Methods
    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Platform: " + platform);
        System.out.println("Genre: " + genre);
        if (year != 0) {
            System.out.println("Year: " + year);
        } else {
            System.out.println("Year: not registered.");
        }
        if (!this.canRent) {
            System.out.println("Available: YES");
        } else {
            System.out.println("Available: NO");
        }

    }


    // Object Setters and Getters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            System.out.println("Game Name Empty.");
            System.out.println("Register Failed!");
            return;
        }
        this.name = name;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        if (platform == null || platform.isBlank()) {
            System.out.println("Game Platform Empty.");
            System.out.println("Register Failed!");
            return;
        }
        this.platform = platform;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if (year <= 0) {
            System.out.println("Game Year Invalid.");
            System.out.println("Register Failed!");
            return;
        }
        this.year = year;
    }

    public String getGender() {
        return genre;
    }

    public void setGender(String genre) {
        if (genre == null || genre.isBlank()) {
            System.out.println("Game Genre Empty.");
            System.out.println("Register Failed!");
            return;
        }
        this.genre = genre;
    }

}
