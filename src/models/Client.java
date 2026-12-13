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
        if (cpf == null) {
            System.out.println("CPF vazio ou invalido.");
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
        if (name == null) {
            System.out.println("Nome vazio ou invalido.");
            return;
        }
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null) {
            System.out.println("Email vazio ou invalido.");
            return;
        }
        this.email = email;
    }

    public int getPhone() {
        return phone;
    }

    public void setPhone(int phone) {
        if (phone <= 0) {
            System.out.println("Telefone invalido");
            return;
        }
        this.phone = phone;
    }

}
