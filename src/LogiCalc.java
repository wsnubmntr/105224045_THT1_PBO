import java.util.Scanner;

public class LogiCalc {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input data klien dan paket
        System.out.println("SISTEM LOGICALC FASTSEND");
        
        System.out.print("Masukkan Nama Klien: ");
        String namaKlien = input.nextLine(); 

        System.out.print("Masukkan Berat (Kg): ");
        double beratBarang = input.nextDouble(); 

        System.out.print("Masukkan Jarak (Km): ");
        int jarakTujuan = input.nextInt(); 

        System.out.print("Masukkan Jumlah Box: ");
        int jumlahBox = input.nextInt(); 

        // Hitung kebutuhan truk (kapasitas 150 box per truk)
        int trukPenuh = jumlahBox / 150; 
        int sisaBox = jumlahBox % 150; 

        // Hitung biaya (jarak 15rb/km, berat 5.500/kg)
        double tarifJarak = 15000.0 * jarakTujuan;
        double tarifBerat = 5500.0 * beratBarang;
        
        double dasarBiaya = tarifJarak + tarifBerat;
        double asuransi = 0.035 * dasarBiaya; // asuransi wajib 3.5%
        double totalBayar = dasarBiaya + asuransi;

        // Hitung estimasi waktu (asumsi 60 km/jam)
        int estimasiJam = jarakTujuan / 60;
        int estimasiMenit = jarakTujuan % 60;

        // Cetak Resi
        System.out.println("\nRESI PENGIRIMAN");
        System.out.println("Klien          : " + namaKlien);
        System.out.println("Total Box      : " + jumlahBox + " box");
        System.out.println("Kebutuhan Armada: (" + trukPenuh + ") Truk Penuh dan sisa (" + sisaBox + ") box via Pikap.");
        System.out.println("Estimasi Waktu : (" + estimasiJam + ") Jam (" + estimasiMenit + ") Menit (Asumsi 60km/jam)");
        
        System.out.println("\nRINCIAN BIAYA");
        System.out.println("Dasar Biaya    : Rp (" + dasarBiaya + ")");
        System.out.println("Asuransi (3.5%): Rp (" + asuransi + ")");
        System.out.println("TOTAL BAYAR    : Rp (" + totalBayar + ")");
        
        input.close();
    }
}