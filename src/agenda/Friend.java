/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package agenda;


/**
 *
 * @author Polyana Santos Silva - RA: 252324
Anna Luiza Müller de Jesus - RA: 237087
 */
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.GregorianCalendar;

public class Friend {
    // Atributos
    private String name;
    private String cell;
    private String email;
    private Adress adress;
    private GregorianCalendar dateBirthday;

    // Construtor vazio
    public Friend() {
    }

    // Construtor com parâmetros
    public Friend(String name, String cell, String email, Adress adress, int day, int month, int year) {
        this.name = name;
        this.cell = cell;
        this.email = email;
        this.adress = adress;
        this.dateBirthday = new GregorianCalendar(year, month - 1, day); // mes-1 pois GregorianCalendar é 0-11
    }

    // Método para imprimir dados do amigo
    public String imprimir() {
        return "Nome: " + name + "\n" +
                "Celular: " + cell + "\n" +
                "Email: " + email + "\n" +
                "Endereço: " + adress.imprimir() + "\n" +
                "Data de Nascimento: " + (dateBirthday.get(GregorianCalendar.DAY_OF_MONTH)) + "/" +
                (dateBirthday.get(GregorianCalendar.MONTH) + 1) + "/" +
                dateBirthday.get(GregorianCalendar.YEAR);
    }

    // Método que calcula dias para o próximo aniversário
    public String calculateDaysToBirthday() {
        LocalDate today = LocalDate.now();
        LocalDate bithday = LocalDate.of(today.getYear(), dateBirthday.get(GregorianCalendar.MONTH) + 1, dateBirthday.get(GregorianCalendar.DAY_OF_MONTH));

        long dias = ChronoUnit.DAYS.between(today, bithday);

        if (dias == 0) {
            return "Hoje é aniversário de " + name + "!";
        } else if (dias > 0) {
            return "Faltam " + dias + " dias para o aniversário de " + name;
        } else {
            return "Passaram " + (-dias) + " dias do aniversário de " + name;
        }
    }

    // Getters e Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCell() {
        return cell;
    }

    public void setCell(String cell) {
        this.cell = cell;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Adress getAdress() {
        return adress;
    }

    public void setAdress(Adress adress) {
        this.adress = adress;
    }

    public GregorianCalendar getDateBirthday() {
        return dateBirthday;
    }

    public void setDateBirthday(GregorianCalendar dateBirthday) {
        this.dateBirthday = dateBirthday;
    }
}


