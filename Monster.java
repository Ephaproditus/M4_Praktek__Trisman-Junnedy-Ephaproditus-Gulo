public class Monster {

    // Atribut protected agar bisa diakses langsung oleh subclass
    protected String name;
    protected int baseHp;

    // Constructor: dipanggil saat objek Monster (atau turunannya) pertama dibuat.
    // Bertugas menginisialisasi atribut name dan baseHp dengan nilai yang diberikan.
    public Monster(String name, int baseHp) {
        this.name   = name;
        this.baseHp = baseHp;
    }

    // Method suara generik milik Monster.
    // Akan di-override oleh subclass agar tiap monster punya suara khas.
    public void monsterSound() {
        System.out.println("Grooaarrr! Monster mendekat!");
    }
}
