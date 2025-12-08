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