import java.util.Scanner;

public class MahasiswaDemo24 {
    public static void main(String[] args) {
        StackTugasMahasiswa24 stack = new StackTugasMahasiswa24(5);
        Scanner DEmOh = new Scanner(System.in);
        int pilih;

        do {
            System.out.println("\nMenu:");
            System.out.println("1. Mengumpulkan Tugas");
            System.out.println("2. Menilai Tugas");
            System.out.println("3. Melihat Tugas Teratas");
            System.out.println("4. Melihat Daftar Tugas");
            System.out.println("5. Lihat Tugas Terbawah");   
            System.out.println("6. Hitung Tugas Terkumpul");
            System.out.print("Pilih: ");
            pilih = DEmOh.nextInt();
            DEmOh.nextLine();

            switch (pilih) {
                case 1:
                    System.out.print("Nama: ");
                    String nama = DEmOh.nextLine();
                    System.out.print("NIM: ");
                    String nim = DEmOh.nextLine();
                    System.out.print("Kelas: ");
                    String kelas = DEmOh.nextLine();
                    Mahasiswa24 mhs = new Mahasiswa24(nama, nim, kelas);
                    stack.push(mhs);
                    System.out.printf("Tugas %s berhasil dikumpulkan\n", mhs.nama);
                    break;

                case 2:
                    Mahasiswa24 dinilai = stack.pop();
                    if (dinilai != null) {
                        System.out.println("Menilai tugas dari " + dinilai.nama);
                        System.out.print("Masukkan nilai (0-100): ");
                        int nilai = DEmOh.nextInt();
                        dinilai.tugasDinilai(nilai);
                        System.out.printf("Nilai Tugas %s adalah %d\n", dinilai.nama, nilai);
                        String biner = stack.konversiDesimalKeBiner(nilai);
                        System.out.println("Nilai Biner Tugas: " + biner);
                    }
                    break;

                case 3:
                    Mahasiswa24 lihat = stack.peek();
                    if (lihat != null) {
                        System.out.println("Tugas terakhir dikumpulkan oleh " + lihat.nama);
                    }
                    break;

                case 4:
                    System.out.println("Daftar semua tugas");
                    System.out.println("Nama\tNIM\tKelas");
                    stack.print();
                    break;

                case 5: 
                    Mahasiswa24 bawah = stack.peekBottom();
                    if (bawah != null) {
                        System.out.println("Mahasiswa pertama mengumpulkan tugas: " + bawah.nama
                                + " (NIM: " + bawah.nim + ", Kelas: " + bawah.kelas + ")");
                    }
                    break;

                case 6: 
                    System.out.println("Jumlah tugas yang sudah dikumpulkan: " + stack.count());
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilih >= 1 && pilih <= 6);

    }
}