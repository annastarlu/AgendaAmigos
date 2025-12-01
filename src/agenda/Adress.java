/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package agenda;


/**
 *
 * @author annal
 */
public class Adress {
    // Atributos do endereço
    private String street;
    private String number;
    private String complement;
    private String city;
    private String state;
    private String cep;

    // Construtor vazio
    public Adress() {}

    // Construtor com parâmetros
    public Adress(String street, String number, String complement, String city, String state, String cep) {
        this.street = street;
        this.number = number;
        this.complement = complement;
        this.city = city;
        this.state = state;
        this.cep = cep;
    }

    // Método para imprimir dados do endereço
    public String imprimir() {
        return street + ", " + number + " " + complement + ", " + city + ", " + state + " - CEP: " + cep;
    }

    // Getters e Setters
    public String getStreet() { return street; }
    public void setStreet(String street) { this.street = street; }
    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number; }
    public String getComplement() { return complement; }
    public void setComplement(String complement) { this.complement = complement; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getState() { return state; }
    public void setEstado(String state) { this.state = state; }
    public String getCep() { return cep; }
    public void setCep(String cep) { this.cep = cep; }
}
