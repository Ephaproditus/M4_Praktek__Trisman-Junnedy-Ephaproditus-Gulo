public class Goblin extends Monster {

    // Constructor Goblin menerima name & baseHp dari pemanggil,
    // lalu meneruskannya ke Constructor induk (Monster) melalui super().
    // super() WAJIB dipanggil pertama agar objek induk terbentuk dulu
    // sebelum bagian Goblin diinisialisasi.
    public Goblin(String name, int baseHp) {
        super(name, baseHp); // Memanggil Constructor Monster(name, baseHp)
    }

    // @Override menandai bahwa method ini menggantikan versi milik Monster.
    // Polimorfisme: objek Goblin akan mencetak suara khas Goblin, bukan suara generik.
    @Override
    public void monsterSound() {
        System.out.println("Kikikik! Goblin mengendap-endap!");
    }
}
