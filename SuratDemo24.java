import java.util.Scanner;

public class SuratDemo24 {
    public static void main(String[] args) {
        StackSurat24 stack = new StackSurat24(10);
        Scanner seteak = new Scanner(System.in);
        int pilih;
        int counter = 1;

        do {
            System.out.println("\nMenu:");
            System.out.println("1. Terima Surat Izin");
            System.out.println("2. Proses Surat Izin");
            System.out.println("3. Lihat Surat Izin Terakhir");
            System.out.println("4. Cari Surat");
            System.out.println("5. Lihat Semua Surat");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilih = seteak.nextInt();
            seteak.nextLine();

            switch (pilih) {
                case 1:
                    String idSurat = "SRT" + String.format("%03d", counter++);
                    System.out.print("Nama Mahasiswa: ");
                    String nama = seteak.nextLine();
                    System.out.print("Kelas: ");
                    String kelas = seteak.nextLine();
                    System.out.print("Jenis Izin (S=Sakit / I=Izin): ");
                    char jenisIzin = seteak.nextLine().toUpperCase().charAt(0);
                    System.out.print("Durasi (hari): ");
                    int durasi = seteak.nextInt();
                    seteak.nextLine();
                    Surat24 surat = new Surat24(idSurat, nama, kelas, jenisIzin, durasi);
                    stack.push(surat);
                    System.out.printf("Surat izin dari %s berhasil diterima (ID: %s)\n", nama, idSurat);
                    break;

                case 2:
                    Surat24 diproses = stack.pop();
                    if (diproses != null) {
                        String jenis = (diproses.jenisIzin == 'S') ? "Sakit" : "Izin";
                        System.out.println("=== Surat Diproses ===");
                        System.out.println("ID Surat    : " + diproses.idSurat);
                        System.out.println("Nama        : " + diproses.namaMahasiswa);
                        System.out.println("Kelas       : " + diproses.kelas);
                        System.out.println("Jenis Izin  : " + jenis);
                        System.out.println("Durasi      : " + diproses.durasi + " hari");
                        System.out.println("Status      : DISETUJUI");
                    }
                    break;

                case 3:
                    Surat24 terakhir = stack.peek();
                    if (terakhir != null) {
                        String jenis = (terakhir.jenisIzin == 'S') ? "Sakit" : "Izin";
                        System.out.println("=== Surat Izin Terakhir ===");
                        System.out.println("ID Surat    : " + terakhir.idSurat);
                        System.out.println("Nama        : " + terakhir.namaMahasiswa);
                        System.out.println("Kelas       : " + terakhir.kelas);
                        System.out.println("Jenis Izin  : " + jenis);
                        System.out.println("Durasi      : " + terakhir.durasi + " hari");
                    }
                    break;

                case 4:
                    System.out.print("Masukkan nama mahasiswa yang dicari: ");
                    String cari = seteak.nextLine();
                    boolean ketemu = stack.cariSurat(cari);
                    if (ketemu) {
                        System.out.println("Surat izin dari " + cari + " DITEMUKAN dalam stack.");
                    } else {
                        System.out.println("Surat izin dari " + cari + " TIDAK DITEMUKAN.");
                    }
                    break;

                case 5:
                    stack.print();
                    break;

                case 0:
                    System.out.println("Program selesai, makasiiiiii ><");
                    break;

                default:
                    System.out.println("Pilihan tidak valid");
            }
        } while (pilih != 0);

    }
}