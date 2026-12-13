package models;

import com.sun.security.jgss.GSSUtil;

public class Game {
    private byte id;
    private String name;
    private String platform;
    private String gender;
    private int year;
    private boolean isRented = false;

    public Game(String name, String platform, String gender) {
        setName(name);
        setPlatform(platform);
        setGender(gender);
    }

    public Game(String name, String platform, String gender, int year) {
        this(name, platform, gender);
        setYear(year);
    }



    public void print() {
        System.out.println("Name: " + this.name);
        System.out.println("Platforms: ");
        System.out.println("Gender: " + this.gender);
        if (year != 0) {
            System.out.println("Year: " + this.year);
        }
        if (this.isRented == false) {
            System.out.println("Availabe: YES");
        } else {
            System.out.println("Available: NO");
        }

    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            System.out.println("Game Name Empty.");
            return;
        }
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public void setPlatform(String platform) {
        if (platform == null || platform.isBlank()) {
            System.out.println("Game Platforms Empty.");
            return;
        }
        this.platform = platform;
    }

    public String getPlatform() {
        return this.platform;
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
        if (gender == null || gender.isBlank()) {
            System.out.println("Game Gender Empty.");
            return;
        }
        this.gender = gender;
    }

    public boolean isRented() {
        return isRented;
    }

    public void setRented() {
        isRented = true;
    }
}
