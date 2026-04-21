public class StackSurat24 {
    Surat24[] stack;
    int size;
    int top;

    public StackSurat24(int size) {
        this.size = size;
        stack = new Surat24[size];
        top = -1;
    }

    public boolean isFull() {
        return top == size - 1;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public void push(Surat24 surat) {
        if (!isFull()) {
            top++;
            stack[top] = surat;
        } else {
            System.out.println("Stack penuh! Tidak bisa menerima surat lagi.");
        }
    }

    public Surat24 pop() {
        if (!isEmpty()) {
            Surat24 s = stack[top];
            top--;
            return s;
        } else {
            System.out.println("Stack kosong! Tidak ada surat untuk diproses.");
            return null;
        }
    }

    public Surat24 peek() {
        if (!isEmpty()) {
            return stack[top];
        } else {
            System.out.println("Stack kosong! Tidak ada surat.");
            return null;
        }
    }

    public boolean cariSurat(String nama) {
        for (int i = 0; i <= top; i++) {
            if (stack[i].namaMahasiswa.equalsIgnoreCase(nama)) {
                return true;
            }
        }
        return false;
    }

    public void print() {
        if (isEmpty()) {
            System.out.println("Tidak ada surat dalam stack.");
        } else {
            System.out.println("ID Surat\tNama\t\tKelas\tJenis Izin\tDurasi");
            for (int i = top; i >= 0; i--) {
                String jenis = (stack[i].jenisIzin == 'S') ? "Sakit" : "Izin";
                System.out.printf("%-10s\t%-12s\t%-5s\t%-10s\t%d hari\n",
                        stack[i].idSurat, stack[i].namaMahasiswa,
                        stack[i].kelas, jenis, stack[i].durasi);
            }
        }
    }
}