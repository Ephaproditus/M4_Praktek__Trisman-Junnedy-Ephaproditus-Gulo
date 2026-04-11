class Monster {
    protected String name;
    protected int baseHp;

    // Constructor
    public Monster(String name, int baseHp) {
        this.name = name;
        this.baseHp = baseHp;
    }

    // Method
    public void monsterSound() {
        System.out.println("Grooaaarrr! Monster mendekat!");
    }
}
class Goblin extends Monster {

    // Constructor
    public Goblin(String name, int baseHp) {
        super(name, baseHp);
    }

    // Override method
    @Override
    public void monsterSound() {
        System.out.println("Kikikik! Goblin mengendap-endap!");
    }
}
class Dragon extends Monster {
    private int fireDamage;

    // Constructor
    public Dragon(String name, int baseHp, int fireDamage) {
        super(name, baseHp);
        this.fireDamage = fireDamage;
    }

    // Override method
    @Override
    public void monsterSound() {
        System.out.println("ROOAAR! Naga menyemburkan api!");
    }
}
public class Main {
    public static void main(String[] args) {

        // Membuat objek
        Goblin goblin1 = new Goblin("Goblin Kecil", 50);
        Dragon dragon1 = new Dragon("Dragon Merah", 200, 75);

        // Memanggil method
        goblin1.monsterSound();
        dragon1.monsterSound();
    }
}
