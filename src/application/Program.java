package application;

import entities.Champion;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        String name;
        int life, attack, armor;
        int turns;

        System.out.println("Digite os dados do primeiro campeão:");
        System.out.print("Nome: ");
        name = sc.nextLine();
        System.out.print("Vida inicial: ");
        life = sc.nextInt();
        System.out.print("Ataque: ");
        attack = sc.nextInt();
        System.out.print("Armadura: ");
        armor = sc.nextInt();

        Champion first_champ = new Champion(name, life, attack, armor);

        System.out.println("Digite os dados do segundo campeão:");
        sc.nextLine();
        System.out.print("Nome: ");
        name = sc.nextLine();
        System.out.print("Vida inicial: ");
        life = sc.nextInt();
        System.out.print("Ataque: ");
        attack = sc.nextInt();
        System.out.print("Armadura: ");
        armor = sc.nextInt();

        Champion second_champ = new Champion(name, life, attack, armor);

        System.out.print("Quantos turnos você deseja executar? ");
        turns = sc.nextInt();

        for (int turn = 1; turn <= turns; turn++) {
            if(first_champ.getLife() <= 0 || second_champ.getLife() <= 0){
                break;
            }
            first_champ.takeDamage(second_champ);
            second_champ.takeDamage(first_champ);
            System.out.println("Resultado do turno "+ turn + ": ");
            System.out.println(first_champ.status());
            System.out.println(second_champ.status());
        }
        System.out.print("FIM DO COMBATE");
    }
}