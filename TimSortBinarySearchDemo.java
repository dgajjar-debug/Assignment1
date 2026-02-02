package labs;
import java.util.*;

public class TimSortBinarySearchDemo 
{
	    static void insertionSort(int[] a, int l, int r, String label) {
	        System.out.println("  Insertion sort start " + label + ": " + Arrays.toString(Arrays.copyOfRange(a, l, r + 1)));
	        for (int i = l + 1; i <= r; i++) {
	            int key = a[i];
	            int j = i - 1;
	            while (j >= l && a[j] > key) {
	                a[j + 1] = a[j];
	                j--;
	            }
	            a[j + 1] = key;
	            System.out.println("    step i=" + (i - l) + ": " + Arrays.toString(Arrays.copyOfRange(a, l, r + 1)));
	        }
	        System.out.println("  Insertion sort done  " + label + ": " + Arrays.toString(Arrays.copyOfRange(a, l, r + 1)));
	    }

	    static int[] merge(int[] left, int[] right) {
	        System.out.println("  Merging:");
	        System.out.println("    left = " + Arrays.toString(left));
	        System.out.println("    right= " + Arrays.toString(right));

	        int[] merged = new int[left.length + right.length];
	        int i = 0, j = 0, k = 0;

	        while (i < left.length && j < right.length) {
	            if (left[i] <= right[j]) merged[k++] = left[i++];
	            else merged[k++] = right[j++];
	        }
	        while (i < left.length) merged[k++] = left[i++];
	        while (j < right.length) merged[k++] = right[j++];

	        System.out.println("  Merged result: " + Arrays.toString(merged));
	        System.out.println();
	        return merged;
	    }

	    static List<int[]> detectRunsAndSort(int[] A, int minRun) {
	        List<int[]> runs = new ArrayList<>();
	        int n = A.length;
	        int i = 0;

	        while (i < n) {
	            int start = i;

	            if (i == n - 1) 
	            {
	                i++;
	            } 
	            else
	            {
	                if (A[i] <= A[i + 1]) {
	                    // ascending
	                    i++;
	                    while (i < n - 1 && A[i] <= A[i + 1]) i++;
	                    i++; // move past end of run
	                } else {
	                    // descending
	                    i++;
	                    while (i < n - 1 && A[i] > A[i + 1]) i++;
	                    i++; // move past end of run
	                    // reverse descending run to make it ascending
	                    reverse(A, start, i - 1);
	                }
	            }

	            int end = i - 1;
	            int runLen = end - start + 1;

	            if (runLen < minRun) {
	                int need = minRun - runLen;
	                int newEnd = Math.min(n - 1, end + need);
	                insertionSort(A, start, newEnd, "(extended run)");
	                end = newEnd;
	                i = end + 1;
	            }

	            runs.add(Arrays.copyOfRange(A, start, end + 1));
	        }
	        return runs;
	    }

	    static void reverse(int[] a, int l, int r) {
	        while (l < r) {
	            int tmp = a[l];
	            a[l] = a[r];
	            a[r] = tmp;
	            l++;
	            r--;
	        }
	    }

	    static int[] timSortDemo(int[] input, int minRun) {
	        int[] A = Arrays.copyOf(input, input.length); 

	        System.out.println("Original array: " + Arrays.toString(A));
	        System.out.println("\n--- Detecting runs ---");

	        List<int[]> runs = detectRunsAndSort(A, minRun);

	        System.out.println("\nDetected runs (after extending/sorting short runs):");
	        for (int idx = 0; idx < runs.size(); idx++) {
	            System.out.println("  Run" + (idx + 1) + ": " + Arrays.toString(runs.get(idx)));
	        }

	        System.out.println("\n--- Merging runs ---");
	        while (runs.size() > 1) {
	            List<int[]> newRuns = new ArrayList<>();
	            for (int k = 0; k < runs.size(); k += 2) {
	                if (k + 1 < runs.size()) {
	                    newRuns.add(merge(runs.get(k), runs.get(k + 1)));
	                } else {
	                    newRuns.add(runs.get(k));
	                }
	            }
	            runs = newRuns;
	        }

	        int[] sorted = runs.isEmpty() ? new int[0] : runs.get(0);
	        System.out.println("Final sorted array: " + Arrays.toString(sorted));
	        return sorted;
	    }
	    static int binarySearchTrace(int[] arr, int target) {
	        System.out.println("\n--- Binary Search for " + target + " ---");
	        int low = 0, high = arr.length - 1;
	        int step = 1;

	        while (low <= high) {
	            int mid = (low + high) / 2;
	            System.out.println("Step " + step + ": low=" + low + ", mid=" + mid + ", high=" + high + ", arr[mid]=" + arr[mid]);

	            if (arr[mid] == target) {
	                System.out.println("Found " + target + " at index " + mid);
	                return mid;
	            } else if (arr[mid] < target) {
	                low = mid + 1;
	            } else {
	                high = mid - 1;
	            }
	            step++;
	        }

	        System.out.println(target + " not found.");
	        return -1;
	    }

	    static int[] parseArray(String s) {
	        s = s.trim();
	        if (s.isEmpty()) return null;

	        s = s.replace("[", "").replace("]", "");
	        s = s.replace(",", " ");
	        String[] parts = s.trim().split("\\s+");

	        int[] arr = new int[parts.length];
	        for (int i = 0; i < parts.length; i++) {
	            arr[i] = Integer.parseInt(parts[i]);
	        }
	        return arr;
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        int[] defaultA = {6, 7, -9, 12, -3, 4, 10, 11, 1, -2, 15, 14, 13, 20, 22, 25};

	        System.out.print("Enter array numbers (e.g. 3, 1, 2) or press Enter to use default: ");
	        String line = sc.nextLine();
	        int[] A = parseArray(line);
	        if (A == null) A = defaultA;

	        int minRun = 4;
	        int[] sorted = timSortDemo(A, minRun);

	        System.out.print("\nEnter target for Binary Search (press Enter for 14): ");
	        String t = sc.nextLine().trim();
	        int target = t.isEmpty() ? 14 : Integer.parseInt(t);

	        binarySearchTrace(sorted, target);
	        sc.close();
	    }
}
