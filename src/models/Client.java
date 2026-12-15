package models;

public class Client {
    private String name;
    private String email;
    private String cpf;
    private int phone;

    // Constructor Client Area
    public Client(String name, String cpf,int phone) {
        setName(name);
        setCpf(cpf);
        setPhone(phone);
    }

    public Client(String name, String cpf,int phone, String email) {
        this(name, cpf, phone);
        setEmail(email);
    }

    // method print Client Data
    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Cpf: " + cpf);
        System.out.println("Phone: " + phone);
        if (email == null) {
            System.out.println("Email: Not Registered.");
        } else {
            System.out.println("Email: " + email);
        }
    }

    // Setters and Getter methods
    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        if (cpf == null || cpf.isBlank()) {
            System.out.println("CPF empty or invalid.");
            return;
        }
        this.cpf = cpf;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            System.out.println("Name empty or invalid.");
            return;
        }
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || email.isBlank()) {
            System.out.println("Email empty or invalid.");
            return;
        }
        this.email = email;
    }

    public int getPhone() {
        return phone;
    }

    public void setPhone(int phone) {
        if (phone <= 0) {
            System.out.println("Phone empty or invalid.");
            return;
        }
        this.phone = phone;
    }
}
