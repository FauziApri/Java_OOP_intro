
class Player {
    String name;
    double health;

    Weapon weapon;
    Armor armor;

    Player (String name, double health) {
        this.name = name;
        this.health = health;
    }

    void equipWeapon(Weapon weapon) {
        this.weapon = weapon;
    }
    void equipArmor(Armor armor) {
        this.armor= armor;
    }

    void attack(Player opponent) {
        double attackPower = this.weapon.attackPower;
        System.out.println(this.name + " attacking " + opponent.name);
        System.out.println(this.name + " attack with " + this.weapon.weaponName + " (Power : " + this.weapon.attackPower + ")");
        System.out.println(opponent.name + " Armor : " + opponent.armor.armorName + " (Defense : " + opponent.armor.defensePower + ")");
        opponent.defense(attackPower);
    }
    
    void defense(double attackPower) {
        double damageAtt = 0;
        double damageDeff = 0;
        
        if (attackPower > this.armor.defensePower) {
            damageAtt = attackPower - this.armor.defensePower;
            damageDeff = 0;
        } else {
            damageDeff = this.armor.defensePower - attackPower;
            damageAtt = 0;
        }
        
        this.health -= damageAtt;
        this.armor.defensePower -= damageDeff;

        System.out.println("\nOpponent Statistics :");
        System.out.println(this.name + " gots damage " + damageAtt);
        System.out.println("Player Name\t: " + this.name);
        System.out.println("HP\t\t: " + this.health);
        System.out.println("Armor\t\t: " + this.armor.armorName + " (Defense : " + damageDeff + ")");

    }

    void matchCount(int num) {
        System.out.println("\nMatch " + num);
    }

    void display() {
        System.out.println("Player Name\t: " + this.name);
        System.out.println("HP\t\t: " + this.health);
        weapon.display();
        armor.display();
        System.out.println();
    }
} 

class Weapon {
    double attackPower;
    String weaponName;

    Weapon (String weaponName, double attackPower) {
        this.weaponName = weaponName;
        this.attackPower = attackPower;
    }

    void display() {
        System.out.println("Weapon\t\t: " + this.weaponName + " (Power : " + this.attackPower + ")");
    }
}

class Armor {
    double defensePower;
    String armorName;

    Armor(String armorName, double defensePower) {
        this.armorName = armorName;
        this.defensePower = defensePower;
    }

    void display() {
        System.out.println("Armor\t\t: " + this.armorName + " (Defense : " + this.defensePower + ")");
    }
}


public class Main {
    public static void main(String[] args) {
        Player player1 = new Player("Rijal", 100);
        Weapon Golok = new Weapon("Golok", 40);
        Armor bajuAlucard = new Armor("Baju Alucard", 40);
        player1.equipWeapon(Golok);
        player1.equipArmor(bajuAlucard);
        player1.display();

        Player player2 = new Player("Riski", 100);
        Weapon Celurit = new Weapon("Celurit", 50);
        Armor bajuDistro = new Armor("Baju Distro", 70);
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