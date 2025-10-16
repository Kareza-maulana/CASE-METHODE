import java.util.Scanner;

public class CASEMETHODE1 {
    public static void main(String[] args) {

        while (true) {

            String nilai, nilai2;
            String STATUS1, STATUS2, STATUS_SEMESTER;
            Scanner input = new Scanner(System.in);
            System.out.println("=====MASUKAN NAMA MAHASISWA======");
            String nama = input.nextLine();
            System.out.println("==== MASUKAN NIM MAHASISWA====");
            String NIM = input.nextLine(); 
            if (!NIM.matches("\\d+")) {
                System.out.println("NIM TIDAK VALID, NIM HARUS BERUPA ANGKA");
                return; 
                

            }
            System.out.println("=== MATKUL 1 = ALGORITMA DAN PEMROGRAMAN===");
            System.out.println("----MASUKAN NILAI UTS-----");
            int UTS = input.nextInt();
            System.out.println("-----MASUKAN NILAI UAS-----");
            int UAS = input.nextInt();
            System.out.println("----MASUKAN NILAI UAS-----");
            int TUGAS = input.nextInt();
            System.out.println("=== MATKUL 2 = STRUKTUR DATA ===");
            System.out.println("===masukan nilai UTS====");
            int UTS2 = input.nextInt();
            System.out.println("===MASUKAN NILAI UAS====");
            int UAS2 = input.nextInt();
            System.out.println("====MASUKAN NILAI TUGAS====");
            int TUGAS2 = input.nextInt();
            double NILAIMATKUL1 = (UTS * 0.3) + (UAS * 0.4) + (TUGAS * 0.3);

            {
                if (NILAIMATKUL1 > 80 && NILAIMATKUL1 < 100) {
                    nilai = "A";
                } else if (NILAIMATKUL1 > 73 && NILAIMATKUL1 <= 80) {
                    nilai = "B+";
                } else if (NILAIMATKUL1 > 65 && NILAIMATKUL1 <= 75) {
                    nilai = "B";
                } else if (NILAIMATKUL1 > 60 && NILAIMATKUL1 <= 65) {
                    nilai = "C";
                } else if (NILAIMATKUL1 > 50 && NILAIMATKUL1 <= 60) {
                    nilai = "C";
                } else if (NILAIMATKUL1 > 39 && NILAIMATKUL1 <= 50) {
                    nilai = "D";
                } else {
                    nilai = "E";
                }
            }
            if (NILAIMATKUL1 > 60) {
                STATUS1 = "LULUS";

            } else {
                STATUS1 = "TIDAK LULUS";
            }

            double NILAIMATKUL2 = (UTS2 * 0.3) + (UAS2 * 0.4) + (TUGAS2 * 0.3);

            {
                if (NILAIMATKUL2 > 80 && NILAIMATKUL2 < 100) {
                    nilai2 = "A";
                } else if (NILAIMATKUL2 > 73 && NILAIMATKUL2 <= 80) {
                    nilai2 = "B+";

                } else if (NILAIMATKUL2 > 65 && NILAIMATKUL2 <= 75) {
                    nilai2 = "B";
                } else if (NILAIMATKUL2 > 60 && NILAIMATKUL2 <= 65) {
                    nilai2 = "C";
                } else if (NILAIMATKUL2 > 50 && NILAIMATKUL2 <= 60) {
                    nilai2 = "C";
                } else if (NILAIMATKUL2 > 39 && NILAIMATKUL2 <= 50) {
                    nilai2 = "D";
                } else {
                    nilai2 = "E";
                }
            }
            if (NILAIMATKUL2 > 60) {
                STATUS2 = "LULUS";

            } else {
                STATUS2 = "TIDAK LULUS";
            }

            double TOTALNILAI = NILAIMATKUL1 + NILAIMATKUL2;
            double RATA_RATA_NILAIAKHIR = TOTALNILAI / 2;

            if (STATUS1.equals("LULUS") && STATUS2.equals("LULUS")&& RATA_RATA_NILAIAKHIR>=70) {
               STATUS_SEMESTER="LULUS";

            } else {
                STATUS_SEMESTER = "TIDAK LULUS";
            }

            System.out.println("==============HASIL PENILAIAN AKADEMIK===============");
            System.out.println("nama mahasiswa= " + nama);
            System.out.println("NIM= " + NIM);
            System.out.println("MATA KULIAH\t\t\tUTS\tUAS\tTUGAS\tNILAI AKHIR\tNILAI HURUF\tSTATUS");
            System.out.println("------------------------------------------------------------------------------------");
            System.out.println("algoritma pemrograman\t\t" + UTS + "\t" + UAS + "\t" + TUGAS + "\t\t"
                    + Math.round(NILAIMATKUL1) + "\t\t" + nilai + "\t" + STATUS1);
            System.out.println("Struktur data        \t\t" + UTS2 + "\t" + UAS2 + "\t" + TUGAS2 + "\t\t"
                    + Math.round(NILAIMATKUL2) + "\t\t" + nilai2 + "\t" + STATUS2);
            System.out.println("RATA RATA NILAI AKHIR= " + RATA_RATA_NILAIAKHIR);
            System.out.println("STATUS SEMESTER = " + STATUS_SEMESTER);

        }

    }
}
