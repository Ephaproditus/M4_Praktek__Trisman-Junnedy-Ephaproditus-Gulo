public class Dragon extends Monster {

    // Atribut eksklusif Dragon; private agar hanya bisa diakses di kelas ini.
    private int fireDamage;

    // Constructor Dragon menerima tiga parameter.
    // super(name, baseHp) dipanggil PERTAMA untuk menginisialisasi bagian Monster,
    // kemudian fireDamage diset khusus untuk Dragon.
    public Dragon(String name, int baseHp, int fireDamage) {
        super(name, baseHp); // Memanggil Constructor Monster(name, baseHp)
        this.fireDamage = fireDamage; // Inisialisasi atribut tambahan Dragon
    }

    // @Override: method ini menimpa monsterSound() milik Monster.
    // Polimorfisme: objek Dragon mencetak suara khas Naga.
    @Override
    public void monsterSound() {
        System.out.println("ROOAAR! Naga menyemburkan api!");
    }

    // Getter untuk fireDamage (opsional, tapi praktik baik untuk atribut private)
    public int getFireDamage() {
        return fireDamage;
    }
}
