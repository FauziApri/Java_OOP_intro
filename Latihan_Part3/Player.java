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