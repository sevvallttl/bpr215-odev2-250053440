import java.util.Arrays;

public class Main {
    private static final long STUDENT_SEED = 250053440L;

    public static void main(String[] args) {
        System.out.println("BPR215 Ödev 2 | Şevval Tutal | 250053440");
        System.out.println();

        // 2. 1000 koşucu üret ve özyinelemeli metotları çalıştır
        Runner[] runners = RunnerGenerator.generate(1000, STUDENT_SEED);
        System.out.println("--- İlk 5 Koşucu ---");
        for (int i = 0; i < 5; i++) {
            System.out.println(runners[i]);
        }

        long total = SearchTools.totalSeconds(runners, 0);
        long average = total / runners.length;
        Runner fastestRunner = SearchTools.fastest(runners, 0);
        int alanyaCount = SearchTools.countByCity(runners, 0, "Alanya");

        System.out.println("\n--- Özyineleme Sonuçları ---");
        System.out.println("Toplam süre (sn): " + total);
        System.out.println("Ortalama süre (sn): " + average);
        System.out.println("En hızlı koşucu: " + fastestRunner);
        System.out.println("Alanya'dan koşucu sayısı: " + alanyaCount);

        // 3. Arama deneyi
        System.out.println("\n--- Arama Deneyi ---");
        int existingBib = 1320;
        SearchTools.inspectedCount = 0;
        int foundBibIndex = SearchTools.binarySearchByBib(runners, existingBib, 0, runners.length - 1);
        System.out.println("Göğüs no " + existingBib + " -> indeks: " + foundBibIndex
                + ", bakılan eleman: " + SearchTools.inspectedCount);

        int missingBib = 9999;
        SearchTools.inspectedCount = 0;
        int missingBibIndex = SearchTools.binarySearchByBib(runners, missingBib, 0, runners.length - 1);
        System.out.println("Göğüs no " + missingBib + " -> indeks: " + missingBibIndex
                + ", bakılan eleman: " + SearchTools.inspectedCount);

        String lastRunnerName = runners[runners.length - 1].getName();
        SearchTools.inspectedCount = 0;
        int foundNameIndex = SearchTools.linearSearchByName(runners, lastRunnerName);
        System.out.println("Son koşucu adı '" + lastRunnerName + "' -> indeks: " + foundNameIndex
                + ", bakılan eleman: " + SearchTools.inspectedCount);

        String missingName = "Ali Veli";
        SearchTools.inspectedCount = 0;
        int missingNameIndex = SearchTools.linearSearchByName(runners, missingName);
        System.out.println("Olmayan ad '" + missingName + "' -> indeks: " + missingNameIndex
                + ", bakılan eleman: " + SearchTools.inspectedCount);

        // 4. Sıralama deneyi
        System.out.println("\n--- Sıralama Deneyi ---");
        System.out.println("Boyut\tAlgoritma\tKarşılaştırma\tSüre (ms)\tDoğrulama");
        int[] sizes = {100, 1000, 10000};
        for (int size : sizes) {
            Runner[] baseData = RunnerGenerator.generate(size, STUDENT_SEED);
            Runner[] expected = baseData.clone();
            Arrays.sort(expected);

            // Selection Sort
            Runner[] selectionCopy = baseData.clone();
            Sorter.comparisonCount = 0;
            long start = System.nanoTime();
            Sorter.selectionSort(selectionCopy);
            double elapsedMs = (System.nanoTime() - start) / 1_000_000.0;
            System.out.printf("%d\tSelection\t%d\t%.3f\t%s%n",
                    size, Sorter.comparisonCount, elapsedMs, isSameFinishTimes(selectionCopy, expected) ? "doğru" : "hatalı");

            // Insertion Sort
            Runner[] insertionCopy = baseData.clone();
            Sorter.comparisonCount = 0;
            start = System.nanoTime();
            Sorter.insertionSort(insertionCopy);
            elapsedMs = (System.nanoTime() - start) / 1_000_000.0;
            System.out.printf("%d\tInsertion\t%d\t%.3f\t%s%n",
                    size, Sorter.comparisonCount, elapsedMs, isSameFinishTimes(insertionCopy, expected) ? "doğru" : "hatalı");

            // Merge Sort
            Runner[] mergeCopy = baseData.clone();
            Sorter.comparisonCount = 0;
            start = System.nanoTime();
            Runner[] mergeResult = Sorter.mergeSort(mergeCopy);
            elapsedMs = (System.nanoTime() - start) / 1_000_000.0;
            System.out.printf("%d\tMerge\t\t%d\t%.3f\t%s%n",
                    size, Sorter.comparisonCount, elapsedMs, isSameFinishTimes(mergeResult, expected) ? "doğru" : "hatalı");
        }

        // 5. Kararlılık deneyi
        System.out.println("\n--- Kararlılık Deneyi ---");
        Runner[] stabilityBase = {
                new Runner(1001, "Ali", "Alanya", 12000),
                new Runner(1002, "Banu", "Konya", 11000),
                new Runner(1003, "Cem", "Alanya", 12000),
                new Runner(1004, "Duru", "İzmir", 10500),
                new Runner(1005, "Eda", "Antalya", 11000),
                new Runner(1006, "Fatih", "Ankara", 12000),
                new Runner(1007, "Gül", "Manavgat", 10500),
                new Runner(1008, "Hakan", "Alanya", 11000)
        };

        Runner[] selectionStability = stabilityBase.clone();
        Sorter.comparisonCount = 0;
        Sorter.selectionSort(selectionStability);
        System.out.println("Selection Sort sonucu:");
        for (Runner runner : selectionStability) {
            System.out.println(runner);
        }

        Runner[] insertionStability = stabilityBase.clone();
        Sorter.comparisonCount = 0;
        Sorter.insertionSort(insertionStability);
        System.out.println("\nInsertion Sort sonucu:");
        for (Runner runner : insertionStability) {
            System.out.println(runner);
        }

        // Rapor Soru 2 denemesi (çıktısını aldıktan sonra tekrar yorum satırı yap)
       // Runner[] hugeData = RunnerGenerator.generate(100000, STUDENT_SEED);
        //System.out.println("100.000 koşucu toplam süre: " + SearchTools.totalSeconds(hugeData, 0));
    }

    private static boolean isSameFinishTimes(Runner[] actual, Runner[] expected) {
        if (actual.length != expected.length) {
            return false;
        }
        for (int i = 0; i < actual.length; i++) {
            if (actual[i].getFinishSeconds() != expected[i].getFinishSeconds()) {
                return false;
            }
        }
        return true;
    }
}