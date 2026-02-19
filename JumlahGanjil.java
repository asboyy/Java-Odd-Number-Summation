public class JumlahGanjil {
    public static void main(String[] args) {
        int jumlah = 0; // Variabel untuk menyimpan jumlah angka ganjil

        System.out.print("Angka ganjil dari 1 hingga 100: ");
        
        // Perulangan for untuk angka ganjil dari 1 hingga 100
        for (int i = 1; i <= 100; i += 2) {
            System.out.println(i + " "); // Menampilkan angka ganjil
            jumlah += i; // Menambahkan angka ganjil ke dalam jumlah
        }

        // Menampilkan hasil jumlah angka ganjil
        System.out.println("\nJumlah angka ganjil dari 1 hingga 100 adalah: " + jumlah);
    }
    
}