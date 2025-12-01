/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package agenda;

/**
 *
 * @author Polyana Santos Silva - RA: 252324
Anna Luiza Müller de Jesus - RA: 237087
 */
import javax.swing.*;
public class Agenda {

  static FriendManager manager = new FriendManager();

    public static void main(String[] args) {
        // Exibe uma caixa de diálogo com opções de menu
        String option;
        do {
            option = JOptionPane.showInputDialog(
                    null, // janela "pai" (null = nenhuma)
                    "=========================\n" +
                            "           MENU DE OPÇÕES\n " +
                            "=========================\n" +
                            "1 - Cadastrar amigo\n" +
                            "2 - Buscar amigo\n" +
                            "3 - Aniversariantes do Mês\n" +
                            "4 - Listar Todos os Amigos\n" +
                            "5 - Sair", // texto mostrado
                    "Menu de Amigos", // título da janela
                    JOptionPane.QUESTION_MESSAGE // ícone de interrogação
            );

            // Verifica se o usuário clicou em "Cancelar" ou fechou a janela
            if (option == null) break; // clicou em cancelar


            // Usa switch para decidir o que fazer com base na opção
            switch (option) {
                case "1":
                    registerFriend();
                    break;

                case "2":
                    searchFriend();
                    break;

                case "3":
                    listBirthdayMonth();
                    break;

                case "4":
                    listAllFriends();
                    break;

                case "5":
                    JOptionPane.showMessageDialog(null, "Saindo do sistema...");
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opção inválida! Tente novamente.");
                    break;
            }
        }while (!"5".equals(option));
    }

    //Função que valida o email
    public static boolean isValidEmail(String email) {
        // Regex simples: algo@dominio.ext
        String regex = "^[\\w-\\.]+@[\\w-]+\\.[a-z]{2,}$";
        return email.matches(regex);
    }

    // Função para verificar se é ano Bissexto
    public static boolean isLeapYear(int year) {
        // Um ano é bissexto se for divisível por 4, mas não por 100, exceto se for divisível por 400
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }


    // Função para cadastrar amigo
    public static void registerFriend() {
        try {
            String name = JOptionPane.showInputDialog("Nome do amigo:");

            String cell;
            do {
                cell = JOptionPane.showInputDialog("Celular (somente números):");
                if (cell == null) return; // cancelou cadastro
                if (!cell.matches("\\d+")) {
                    JOptionPane.showMessageDialog(null, "Celular inválido! Digite apenas números.");
                }
            } while (!cell.matches("\\d+"));

            String email;
            do {
                email = JOptionPane.showInputDialog("Email:");
                if (email == null) {
                    JOptionPane.showMessageDialog(null, "Cadastro cancelado.");
                    return; // sai da função se apertar cancelar
                }
                if (!isValidEmail(email)) {
                    JOptionPane.showMessageDialog(null, "Email inválido! Digite um email no formato correto (ex: exemplo@dominio.com).");
                }
            } while (!isValidEmail(email));

            // Coletando endereço
            String street = JOptionPane.showInputDialog("Rua:");
            String number = JOptionPane.showInputDialog("Número:");
            String complement = JOptionPane.showInputDialog("Complemento:");
            String city = JOptionPane.showInputDialog("Cidade:");
            String state = JOptionPane.showInputDialog("Estado:");

            String cep;
            do {
                cep = JOptionPane.showInputDialog("CEP (somente números):");
                if (cep == null) return; // cancelou cadastro
                if (!cep.matches("\\d+")) {
                    JOptionPane.showMessageDialog(null, "CEP inválido! Digite apenas números.");
                }
            } while (!cep.matches("\\d+"));

            Adress adress = new Adress(street, number, complement, city, state, cep);

            // Data de nascimento
            int year;
            do{
                year = Integer.parseInt(JOptionPane.showInputDialog("Ano de nascimento:"));
                if(year >= java.time.LocalDate.now().getYear()){
                    JOptionPane.showMessageDialog(null, "Ano inválido! Dee ser menor que o ano atual.");
                }
            }while (year >= java.time.LocalDate.now().getYear());

            int month;
            do{
                month = Integer.parseInt(JOptionPane.showInputDialog("Mês de nascimento:"));
                if(month < 1 || month > 12){
                    JOptionPane.showMessageDialog(null, "Mês inálido! Informe um valor entre 1 e 12.");
                }
            } while (month < 1 || month > 12);


            int day;
            int maxDay;
            do{
                switch (month){
                    case 2: //Fevereiro
                        maxDay = isLeapYear(year) ? 29 : 28;
                        break;
                    case 4: case 6: case 9: case 11:
                        maxDay = 30;
                        break;
                    default:
                        maxDay = 31;
                }

                day = Integer.parseInt(JOptionPane.showInputDialog("Dia de nascimento:"));
                if (day < 1 || day > maxDay){
                    JOptionPane.showMessageDialog(null, "Dia inválido! Informe um valor entre 1 e " + maxDay + ".");
                }
            }while (day < 1 || day > maxDay);

            Friend friend = new Friend(name, cell, email, adress, day, month, year);

            manager.addFriend(friend);

            JOptionPane.showMessageDialog(null, "Amigo cadastrado com sucesso!");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Valor inválido! Tente novamente.");
        }
    }

    // Função para buscar amigo
    public static void searchFriend() {
        String name = JOptionPane.showInputDialog("Digite o nome do amigo:");

        // Verifica se o usuário clicou em Cancelar
        if (name == null) return;

        String result = manager.findFriendsByName(name);

        // Mostra o resultado
        JOptionPane.showMessageDialog(null, result);
    }

    public static void listBirthdayMonth() {
        try {
            int month = Integer.parseInt(JOptionPane.showInputDialog("Digite o mês (1-12) para ver aniversariantes:"));
            String result = manager.birthdaysOfTheMonth(month);
            JOptionPane.showMessageDialog(null, result);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Valor inválido! Digite um número entre 1 e 12.");
        }
    }

    public static void listAllFriends() {
        String result = manager.listAllFriends();
        JOptionPane.showMessageDialog(null, result);
    }
}

