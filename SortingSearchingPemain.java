import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

public class SortingSearchingPemain {

    static class Pemain {
        String nama;
        int tinggiBadan;
        int beratBadan;

        Pemain(String nama, int tinggiBadan, int beratBadan) {
            this.nama = nama;
            this.tinggiBadan = tinggiBadan;
            this.beratBadan = beratBadan;
        }

        @Override
        public String toString() {
            return nama + " | Tinggi: " + tinggiBadan + " cm | Berat: " + beratBadan + " kg";
        }
    }

    static void cetakArray(Pemain[] tim) {
        for (Pemain p : tim) System.out.println("  " + p);
    }

    static Pemain cariMaks(Pemain[] tim, boolean berdasarkanTinggi) {
        Pemain maks = tim[0];
        for (Pemain p : tim) {
            if (berdasarkanTinggi ? p.tinggiBadan > maks.tinggiBadan : p.beratBadan > maks.beratBadan)
                maks = p;
        }
        return maks;
    }

    static Pemain cariMin(Pemain[] tim, boolean berdasarkanTinggi) {
        Pemain min = tim[0];
        for (Pemain p : tim) {
            if (berdasarkanTinggi ? p.tinggiBadan < min.tinggiBadan : p.beratBadan < min.beratBadan)
                min = p;
        }
        return min;
    }

    static int binarySearch(ArrayList<Integer> data, int target) {
        int kiri = 0, kanan = data.size() - 1;
        while (kiri <= kanan) {
            int tengah = (kiri + kanan) / 2;
            if (data.get(tengah) == target)      return tengah;
            else if (data.get(tengah) < target)  kiri = tengah + 1;
            else                                 kanan = tengah - 1;
        }
        return -1;
    }

    static int hitungJumlah(ArrayList<Integer> data, int target) {
        int idx = binarySearch(data, target);
        if (idx == -1) return 0;
        int jumlah = 1;
        for (int i = idx - 1; i >= 0 && data.get(i) == target; i--) jumlah++;
        for (int i = idx + 1; i < data.size() && data.get(i) == target; i++) jumlah++;
        return jumlah;
    }

    static ArrayList<Integer> ambilTinggi(ArrayList<Pemain> tim) {
        ArrayList<Integer> hasil = new ArrayList<>();
        for (Pemain p : tim) hasil.add(p.tinggiBadan);
        return hasil;
    }

    static ArrayList<Integer> ambilBerat(ArrayList<Pemain> tim) {
        ArrayList<Integer> hasil = new ArrayList<>();
        for (Pemain p : tim) hasil.add(p.beratBadan);
        return hasil;
    }

    public static void main(String[] args) {

        Pemain[] timA = {
            new Pemain("A-No1",  168, 50),
            new Pemain("A-No2",  170, 60),
            new Pemain("A-No3",  165, 56),
            new Pemain("A-No4",  168, 55),
            new Pemain("A-No5",  172, 60),
            new Pemain("A-No6",  170, 70),
            new Pemain("A-No7",  169, 66),
            new Pemain("A-No8",  165, 56),
            new Pemain("A-No9",  171, 72),
            new Pemain("A-No10", 166, 56)
        };

        Pemain[] timB = {
            new Pemain("B-No1",  170, 66),
            new Pemain("B-No2",  167, 60),
            new Pemain("B-No3",  165, 59),
            new Pemain("B-No4",  166, 58),
            new Pemain("B-No5",  168, 58),
            new Pemain("B-No6",  175, 71),
            new Pemain("B-No7",  172, 68),
            new Pemain("B-No8",  171, 68),
            new Pemain("B-No9",  168, 65),
            new Pemain("B-No10", 169, 60)
        };

        ArrayList<Pemain> listTimA = new ArrayList<>(Arrays.asList(timA));
        ArrayList<Pemain> listTimB = new ArrayList<>(Arrays.asList(timB));

        System.out.println("============================================================");
        System.out.println("                1 - SORTING & MIN/MAX & COPY               ");
        System.out.println("============================================================");

        System.out.println("\na. Sorting Berdasarkan Tinggi Badan ");

        Arrays.sort(timA, Comparator.comparingInt(p -> p.tinggiBadan));
        System.out.println("\n[Tim A] Tinggi - Ascending:");
        cetakArray(timA);

        Arrays.sort(timA, (p1, p2) -> p2.tinggiBadan - p1.tinggiBadan);
        System.out.println("\n[Tim A] Tinggi - Descending:");
        cetakArray(timA);

        Arrays.sort(timB, Comparator.comparingInt(p -> p.tinggiBadan));
        System.out.println("\n[Tim B] Tinggi - Ascending:");
        cetakArray(timB);

        Arrays.sort(timB, (p1, p2) -> p2.tinggiBadan - p1.tinggiBadan);
        System.out.println("\n[Tim B] Tinggi - Descending:");
        cetakArray(timB);

        System.out.println("\nb. Sorting Berdasarkan Berat Badan ");

        Arrays.sort(timA, Comparator.comparingInt(p -> p.beratBadan));
        System.out.println("\n[Tim A] Berat - Ascending:");
        cetakArray(timA);

        Arrays.sort(timA, (p1, p2) -> p2.beratBadan - p1.beratBadan);
        System.out.println("\n[Tim A] Berat - Descending:");
        cetakArray(timA);

        Arrays.sort(timB, Comparator.comparingInt(p -> p.beratBadan));
        System.out.println("\n[Tim B] Berat - Ascending:");
        cetakArray(timB);

        Arrays.sort(timB, (p1, p2) -> p2.beratBadan - p1.beratBadan);
        System.out.println("\n[Tim B] Berat - Descending:");
        cetakArray(timB);

        System.out.println("\nc. Nilai Maksimum dan Minimum ");

        System.out.println("\n[Tim A]");
        System.out.println("  Tinggi Maks : " + cariMaks(timA, true));
        System.out.println("  Tinggi Min  : " + cariMin(timA, true));
        System.out.println("  Berat Maks  : " + cariMaks(timA, false));
        System.out.println("  Berat Min   : " + cariMin(timA, false));

        System.out.println("\n[Tim B]");
        System.out.println("  Tinggi Maks : " + cariMaks(timB, true));
        System.out.println("  Tinggi Min  : " + cariMin(timB, true));
        System.out.println("  Berat Maks  : " + cariMaks(timB, false));
        System.out.println("  Berat Min   : " + cariMin(timB, false));

        System.out.println("\nd. Copy Tim B ke Tim C ");

        Pemain[] timC = Arrays.copyOf(timB, timB.length);
        for (int i = 0; i < timC.length; i++) {
            timC[i] = new Pemain(
                timC[i].nama.replace("B-", "C-"),
                timC[i].tinggiBadan,
                timC[i].beratBadan
            );
        }
        System.out.println("\n[Tim C] (Salinan dari Tim B):");
        cetakArray(timC);

        System.out.println("\n============================================================");
        System.out.println("                       2 BINARY SEARCH                      ");
        System.out.println("============================================================");

        System.out.println("\n a. Data Tim A ");
        for (Pemain p : listTimA) System.out.println("  " + p);

        System.out.println("\nb. Data Tim B ");
        for (Pemain p : listTimB) System.out.println("  " + p);

        System.out.println("\nc. Binary Search Tinggi Badan Tim B ");

        ArrayList<Integer> tinggiBSorted = ambilTinggi(listTimB);
        Collections.sort(tinggiBSorted);
        System.out.println("  Data tinggi Tim B : " + tinggiBSorted);

        for (int target : new int[]{168, 160}) {
            int jumlah = hitungJumlah(tinggiBSorted, target);
            System.out.println("  Tinggi " + target + " cm -> " +
                (jumlah > 0 ? "ditemukan " + jumlah + " pemain" : "tidak ada pemain"));
        }

        System.out.println("\n--- 2C. Binary Search Berat Badan Tim A ---");

        ArrayList<Integer> beratASorted = ambilBerat(listTimA);
        Collections.sort(beratASorted);
        System.out.println("  Data berat Tim A : " + beratASorted);

        for (int target : new int[]{56, 53}) {
            int jumlah = hitungJumlah(beratASorted, target);
            System.out.println("  Berat " + target + " kg -> " +
                (jumlah > 0 ? "ditemukan " + jumlah + " pemain" : "tidak ada pemain"));
        }

        System.out.println("\n--- 2D. Cek Kesamaan Tinggi/Berat Tim A vs Tim B ---");

        ArrayList<Integer> tinggiBSort = ambilTinggi(listTimB);
        ArrayList<Integer> beratBSort  = ambilBerat(listTimB);
        Collections.sort(tinggiBSort);
        Collections.sort(beratBSort);

        boolean adaSamaTinggi = false, adaSamaBerat = false;

        System.out.println("\n  [Tinggi Badan Sama]");
        for (Pemain pA : listTimA) {
            if (binarySearch(tinggiBSort, pA.tinggiBadan) != -1) {
                System.out.println("  -> " + pA.nama + " (tinggi " + pA.tinggiBadan + " cm) ada di Tim B");
                adaSamaTinggi = true;
            }
        }
        if (!adaSamaTinggi) System.out.println("  -> Tidak ada kesamaan tinggi badan");

        System.out.println("\n  [Berat Badan Sama]");
        for (Pemain pA : listTimA) {
            if (binarySearch(beratBSort, pA.beratBadan) != -1) {
                System.out.println("  -> " + pA.nama + " (berat " + pA.beratBadan + " kg) ada di Tim B");
                adaSamaBerat = true;
            }
        }
        if (!adaSamaBerat) System.out.println("  -> Tidak ada kesamaan berat badan");
    }
}
