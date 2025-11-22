package uts.utils;

public class Registrasi extends Customer {
    public void register(String name, String email) {
        setName(name);
        setEmail(email);        
        System.out.println("Registrasi berhasil untuk: " + getName() + " dengan email: " + getEmail());

    }
}
