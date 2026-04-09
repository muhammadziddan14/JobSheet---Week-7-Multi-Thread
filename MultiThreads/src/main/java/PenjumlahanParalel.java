import java.util.Scanner;

class SumWorker extends Thread {
    private int start;
    private int end;
    private long partialSum;

    public SumWorker(int start, int end) {
        this.start = start;
        this.end = end;
        this.partialSum = 0;
    }

    @Override
    public void run() {
        // Setiap thread mencetak tugas yang dikerjakan
        System.out.println(Thread.currentThread().getName() + " mengerjakan rentang: " + start + " - " + end);
        for (int i = start; i <= end; i++) {
            partialSum += i;
        }
        // Mencetak hasil parsial
        System.out.println(Thread.currentThread().getName() + " selesai. Hasil parsial: " + partialSum);
    }

    public long getPartialSum() {
        return partialSum;
    }
}

public class PenjumlahanParalel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan Jumlah Thread: ");
        int numThreads = sc.nextInt();
        System.out.print("Masukkan Angka Akhir: ");
        int maxNumber = sc.nextInt();

        SumWorker[] workers = new SumWorker[numThreads];
        int range = maxNumber / numThreads;
        int start = 1;

        // Inisialisasi dan jalankan thread
        for (int i = 0; i < numThreads; i++) {
            int end = (i == numThreads - 1) ? maxNumber : (start + range - 1);
            workers[i] = new SumWorker(start, end);
            workers[i].start();
            start = end + 1;
        }

        long totalSum = 0;
        try {
            for (int i = 0; i < numThreads; i++) {
                workers[i].join(); // Tunggu thread selesai
                totalSum += workers[i].getPartialSum(); // Ambil hasil parsial
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("-----------------------------------");
        System.out.println("Hasil akhir penjumlahan: " + totalSum);
        sc.close();
    }
}