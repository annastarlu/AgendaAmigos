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
import java.util.ArrayList;
import java.util.List;

public class FriendManager {
    private List<Friend> listFriend;

    // Construtor vazio
    public FriendManager() {
        listFriend = new ArrayList<>();
    }

    // ===========================
    // MÉTODOS PRINCIPAIS
    // ===========================

    /**
     * Cadastra um novo amigo na lista
     * @param friend - objeto da classe Amigo a ser adicionado
     */
    public void addFriend(Friend friend) {
        listFriend.add(friend);
    }

    /**
     * Busca um amigo pelo nome
     * @param name - nome do amigo a ser buscado
     * @return String com os dados do amigo e dias para aniversário, ou mensagem de erro
     */
    public String findFriendsByName(String name) {
        for (Friend friend : listFriend) {
            if (friend.getName().equalsIgnoreCase(name)) {
                // Retorna dados completos do amigo + dias para aniversário
                return friend.imprimir() + "\n" + friend.calculateDaysToBirthday();
            }
        }
        return "Amigo não encontrado!";
    }

    /**
     * Retorna uma lista de amigos que fazem aniversário em um mês específico
     * @param mes - número do mês (1 a 12)
     * @return String com nomes dos amigos ou mensagem de erro
     */
    public String birthdaysOfTheMonth(int mes) {
        if (mes < 1 || mes > 12) {
            return "Mês inválido! Informe um valor entre 1 e 12.";
        }

        StringBuilder resultado = new StringBuilder("Aniversariantes do mês " + mes + ":\n");

        boolean encontrou = false;

        for (Friend friend : listFriend) {
            int mesAmigo = friend.getDateBirthday().get(java.util.GregorianCalendar.MONTH) + 1;
            if (mesAmigo == mes) {
                resultado.append("- ").append(friend.getName()).append("\n");
                encontrou = true;
            }
        }

        if (!encontrou) {
            return "Nenhum amigo faz aniversário neste mês.";
        }

        return resultado.toString();
    }

    /**
     * Lista todos os amigos cadastrados
     * @return String contendo todos os amigos e seus dados
     */
    public String listAllFriends() {
        if (listFriend.isEmpty()) {
            return "Nenhum amigo cadastrado ainda.";
        }

        StringBuilder resultado = new StringBuilder("Lista de todos os amigos:\n");
        for (Friend amigo : listFriend) {
            resultado.append(amigo.imprimir()).append("\n--------------------\n");
        }

        return resultado.toString();
    }
}
