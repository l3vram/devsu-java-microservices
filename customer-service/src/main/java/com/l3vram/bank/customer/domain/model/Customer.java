package com.l3vram.bank.customer.domain.model;

public class Customer extends Person {

    private String password;
    private boolean active;

    private Customer(Long id, String name, Gender gender, Integer age, String identification,
                     String address, String phone, String password, boolean active) {
        super(id, name, gender, age, identification, address, phone);
        this.password = requireText(password, "contraseña");
        this.active = active;
    }

    /**
     * @param encodedPassword contrase;a ya cifrada
     * @return nuevo cliente activo y sin identificador asignado
     */
    public static Customer create(String name, Gender gender, Integer age, String identification,
                                  String address, String phone, String encodedPassword) {
        return new Customer(null, name, gender, age, identification, address, phone, encodedPassword, true);
    }

    /**
     * @return cliente reconstruido desde persistencia
     */
    public static Customer restore(Long id, String name, Gender gender, Integer age, String identification,
                                   String address, String phone, String password, boolean active) {
        return new Customer(id, name, gender, age, identification, address, phone, password, active);
    }

    public void updatePersonalData(String name, Gender gender, Integer age,
                                   String identification, String address, String phone) {
        applyPersonalData(name, gender, age, identification, address, phone);
    }

    public void changePassword(String encodedPassword) {
        this.password = requireText(encodedPassword, "contraseña");
    }

    public void activate() {
        this.active = true;
    }

    public void deactivate() {
        this.active = false;
    }

    public String getPassword() {
        return password;
    }

    public boolean isActive() {
        return active;
    }
}
