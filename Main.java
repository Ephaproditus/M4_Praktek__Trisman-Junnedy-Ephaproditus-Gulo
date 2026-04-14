public class Main {

    public static void main(String[] args) {

        // Instansiasi objek Goblin.
        // Constructor Goblin("Grak", 80) dipanggil →
        //   di dalamnya super("Grak", 80) meneruskan nilai ke Monster.
        Goblin goblin = new Goblin("Grak", 80);

        // Instansiasi objek Dragon.
        // Constructor Dragon("Ignis", 500, 120) dipanggil →
        //   super("Ignis", 500) menginisialisasi bagian Monster,
        //   lalu fireDamage = 120 diset khusus untuk Dragon.
        Dragon dragon = new Dragon("Ignis", 500, 120);

        // --- Demonstrasi Polimorfisme ---
        System.out.println("=== Monster Faction - Suara Monster ===");

        // Memanggil monsterSound() pada objek Goblin.
        goblin.monsterSound();  // Output: Kikikik! Goblin mengendap-endap!

        // Memanggil monsterSound() pada objek Dragon.
        dragon.monsterSound();  // Output: ROOAAR! Naga menyemburkan api!

        System.out.println("=======================================");
    }
}
