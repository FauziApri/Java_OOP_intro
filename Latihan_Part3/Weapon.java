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