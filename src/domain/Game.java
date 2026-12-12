package domain;

public class Game {
    private String name;
    private String[] platforms;
    private String gender;
    private int year;

    public Game(String name, int year) {
        this.name = name;
        this.year = year;
    }

    public Game(String name, int year, String gender) {
        this(name, year);
        this.gender = gender;
    }

    public Game(String name, int year, String gender, String[] platforms) {
        this(name, year, gender);
        this.platforms = platforms;
    }

    public void print() {
        System.out.println("Name: " + this.name);
        System.out.println("Platforms: ");
        if (this.platforms != null) {
            for (String platformArray : this.platforms) {
                System.out.println("- " + platformArray);
            }
        }
        System.out.println("Year: " + this.year);
        System.out.println("Gender: " + this.gender);
    }

    public void setName(String name) {
        if (name == null) {
            System.out.println("Game Name Empty.");
            return;
        }
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public void setPlatforms(String[] platforms) {
        if (platforms == null) {
            System.out.println("Game Platforms Empty.");
            return;
        }
        this.platforms = platforms;
    }

    public String[] getPlatforms() {
        return this.platforms;
    }

    public void setYear(int year) {
        if (year < 0) {
            System.out.println("Game Year Invalid.");
            return;
        }
        this.year = year;
    }

    public int getYear() {
        return this.year;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        if (gender == null) {
            System.out.println("Game Gender Empty.");
            return;
        }
        this.gender = gender;
    }
}
