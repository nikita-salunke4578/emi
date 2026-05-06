import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class OptimalStorageTape_Greedy {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int totalRetrivalTime = 0;
        int cumulativeTime = 0;
        double averageTime = 0.0d;


        System.out.println("Enter how many files do u have: ");
        int n = sc.nextInt();

        int[] filesSize = new int[n];
        System.out.println("Enter size of " + n + " files :");
        for (int i = 0; i < n; i++) {
            filesSize[i] = sc.nextInt();
        }

        //To retrieve files in less time, we place files with smaller size at first, so sort files size in ascending oredr
        Arrays.sort(filesSize);

        for (int x : filesSize) {
            cumulativeTime += x;
            totalRetrivalTime += cumulativeTime;
        }

        averageTime = totalRetrivalTime / n;

        System.out.println("Optimal Order of Files :" + Arrays.toString(filesSize));
        System.out.println("Total Retrival time of Files : " + totalRetrivalTime);
        System.out.println("Average time of Retrival: " + averageTime);


    }
}
