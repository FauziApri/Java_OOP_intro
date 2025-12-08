public class Main {
    public static void main(String[] args) {
        Player player1 = new Player("Rijal", 100);
        Weapon Golok = new Weapon("Shotgun", 90);
        Armor bajuAlucard = new Armor("Baju Epep", 40);
        player1.equipWeapon(Golok);
        player1.equipArmor(bajuAlucard);
        player1.display();

        Player player2 = new Player("Riski", 100);
        Weapon Celurit = new Weapon("Sendal", 10);
        Armor bajuDistro = new Armor("Baju Wibu", 70);
        player2.equipWeapon(Celurit);
        player2.equipArmor(bajuDistro);
        player2.display();

        //PERTARUNGAN
        System.out.println("\n~ PERTARUNGAN ~");
        player1.matchCount(1);
        player1.attack(player2);

        player2.matchCount(2);
        player2.attack(player1);

    }
}