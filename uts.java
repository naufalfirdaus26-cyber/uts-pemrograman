import java.util.Scanner;

public class uts {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Nama Peserta 1 : ");
        String nama = in.nextLine();

        System.out.print("Nama Peserta 2: ");
        String nama2 = in.nextLine();

        System.out.print("Nama Peserta 3: ");
        String nama3 = in.nextLine();

        System.out.print("Kode Voucher: ");
        String kodeVoucher = in.nextLine();
        

        if (kodeVoucher.equals("HEMAT25")) {
            int totalBiaya = 145000 + 180000 + 205000;
            int totalBiaya2 = totalBiaya - 25000;

            System.out.println(totalBiaya2);
        }
        System.out.println("\n=== JENIS PESERTA 1 ===");
        System.out.print("Masukkan angka 1-3: ");
        int jenisPesertaNum1= in.nextInt();
        String jenisPeserta1 = "";
        int harga1 = 0;

        switch (jenisPesertaNum1) {
            case 1:
                jenisPeserta1 = "Mahasiswa";
                harga1 = 145000;
                break;
            case 2:
                jenisPeserta1 = "Dosen";
                harga1 = 180000;
                break;
            case 3:
                jenisPeserta1 = "Umum";
                harga1 = 205000;
                break;
            default:
                System.out.println("Pilihan tidak valid. Silakan pilih 1, 2, atau 3.");
        }
                System.out.println("\n=== JENIS PESERTA 2 ===");
        System.out.print("Masukkan angka 1-3: ");
        int jenisPesertaNum2= in.nextInt();
        String jenisPeserta2 = "";
        int harga2 = 0;

        switch (jenisPesertaNum2) {
            case 1:
                jenisPeserta2 = "Mahasiswa";
                harga2 = 145000;
                break;
            case 2:
                jenisPeserta2 = "Dosen";
                harga2 = 180000;
                break;
            case 3:
                jenisPeserta2 = "Umum";
                harga2   = 205000;
                break;
            default:
                System.out.println("Pilihan tidak valid. Silakan pilih 1, 2, atau 3.");
        }
                System.out.println("\n=== JENIS PESERTA 3 ===");
        System.out.print("Masukkan angka 1-3: ");
        int jenisPesertaNum3= in.nextInt();
        String jenisPeserta3 = "";
        int harga3 = 0;

        switch (jenisPesertaNum3    ) {
            case 1:
                jenisPeserta3 = "Mahasiswa";
                harga3 = 145000;
                break;
            case 2:
                jenisPeserta3 = "Dosen";
                harga3  = 180000;
                break;
            case 3:
                jenisPeserta3 = "Umum";
                harga3 = 205000;
                break;
            default:
                System.out.println("Pilihan tidak valid. Silakan pilih 1, 2, atau 3.");
        }

        System.out.println("===================================================");
        System.out.println("              SEMINAR NASIONAL UISI");
        System.out.println("===================================================");
        System.out.println("Nama Peserta 1 : " + nama);
        System.out.println("Biaya " + nama + " : Rp." + harga1);
        System.out.println("");
        System.out.println("Nama Peserta 2 : " + nama2);
        System.out.println("Biaya " + nama2 + " : Rp." + harga2);
        System.out.println("");
        System.out.println("Nama Peserta 3 : " + nama3);
        System.out.println("Biaya " + nama3 + " : Rp." + harga3);
        System.out.println("");
        System.out.println("");
        System.out.println("---------------------------------------------------");
        System.out.println("              RINGKASAN PENDAFTARAN");
        System.out.println("---------------------------------------------------");
        System.out.println(nama + " ( " + jenisPeserta1 + " ) : Rp." + harga1);
        System.out.println(nama2 + " ( " + jenisPeserta2 + " ) : Rp." + harga2);
        System.out.println(nama3 + " ( " + jenisPeserta3 + " ) : Rp." + harga3);
        System.out.println("---------------------------------------------------");
        int totalBiaya = harga1 + harga2 + harga3;
        System.out.println("Total : Rp." + totalBiaya);
        int voucher = 25000;
        System.out.println("Potongan Voucher : Rp." + voucher);
        double diskonGrup = totalBiaya * 0.05;
        System.out.println("Potongan Diskon Grup : Rp." + diskonGrup);
        double totalBayar = totalBiaya - voucher - diskonGrup;
        System.out.println("Total Bayar : Rp." + totalBayar);
        int nominal = in.nextInt();
        System.out.println("Uang Bayar : Rp." + nominal);
        if (nominal >= totalBayar) {
            System.out.println("Kembalian : Rp." + (nominal - totalBayar));
        } else {
            System.out.println("Uang tidak cukup.");
        }
        System.out.println("---------------------------------------------------");
        System.out.println("Sampai Jumpa di Seminar!");
    }
    }
