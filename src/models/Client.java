package models;

public class Client {
    private byte id;
    private String name;
    private String email;
    private String cpf;
    private int phone;

    public Client(String name, String cpf,int phone) {
        setId();
        setName(name);
        setCpf(cpf);
        setPhone(phone);
    }

    public Client(String name, String cpf,int phone, String email) {
        this(name, cpf, phone);
        setEmail(email);
    }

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

    private void setId() {
        ++this.id;
        this.id = this.id;
    }

    public byte getId() {
        return this.id;
    }

    public void print() {
        System.out.println("Name: " + this.name);
        System.out.println("Cpf: " + this.cpf);
        System.out.println("Phone: " + this.phone);
        if (this.email == null) {
            System.out.println("Email: Not Registered.");
        } else {
            System.out.println("Email: " + this.email);
        }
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
