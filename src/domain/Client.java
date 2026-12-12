package domain;

public class Client {
    private String name;
    private String email;
    private int phone;

    public Client(String name, String email, int phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }


    public void print() {
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null) {
            return;
        }
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null) {
            return;
        }
        this.email = email;
    }

    public int getPhone() {
        return phone;
    }

    public void setPhone(int phone) {
        if (phone <= 0) {
            return;
        }
        this.phone = phone;
    }
}
