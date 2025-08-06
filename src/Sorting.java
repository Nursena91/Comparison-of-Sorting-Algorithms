import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;

public class Sorting {

	public static void main(String[] args) throws FileNotFoundException {
		// TODO Auto-generated method stub
		BufferedReader reader_1K = new BufferedReader(new FileReader("1K_random_input.txt"));
		BufferedReader reader_10K = new BufferedReader(new FileReader("10K_random_input.txt"));
		BufferedReader reader_100K = new BufferedReader(new FileReader("100K_random_input.txt"));
		
		int[] arr_1K = Reader(reader_1K, 1000);
		int[] arr_10K = Reader(reader_10K, 10000);
		int[] arr_100K = Reader(reader_100K, 100000);
		
		System.out.println("-----1K Array-----");
		Start_Sorting(arr_1K, "1K");
		
		System.out.println("-----10K Array-----");
		Start_Sorting(arr_10K, "10K");
		
		System.out.println("-----100K Array-----");
		Start_Sorting(arr_100K, "100K");

		
	}
	
	public static int[] Reader(BufferedReader reader, int size) {
		int[] arr = new int[size];
		try {
			String line;
			int i =0;
			while((line=reader.readLine()) != null) {
				if(line != null)
					arr[i] = Integer.parseInt(line);
				i++;
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return arr;
	}
	
	
	public static int[] CreateIncreasingArray(int[] arr) {
		int[] sorted_array = Arrays.copyOf(arr, arr.length);
		Arrays.sort(sorted_array);
		return sorted_array;
	}
	
	public static int[] CreateDecreasingArray(int[] arr) {
		int[] reversed_sorted_array = Arrays.copyOf(arr, arr.length);
		Arrays.sort(reversed_sorted_array);
		for(int i = 0; i<reversed_sorted_array.length/2;i++) {
			int temp = reversed_sorted_array[i];
			reversed_sorted_array[i] = reversed_sorted_array[reversed_sorted_array.length - 1 - i];
			reversed_sorted_array[reversed_sorted_array.length - 1 - i] = temp;
		}
		return reversed_sorted_array;
	}
	
	
	public static void Start_Sorting(int[] random, String n) {
		System.out.println("For Random Array:");
		Calculate_Sorting_Timing(random, n, "random");
		
		System.out.println("For Increasing Array:");
		Calculate_Sorting_Timing(CreateIncreasingArray(random), n, "increasing");
		
		System.out.println("For Decreasing Array:");
		Calculate_Sorting_Timing(CreateDecreasingArray(random), n, "decreasing");
	}

	
	
	public static void Calculate_Sorting_Timing(int[] arr, String n, String data_type) {
		 int[] arr_insertion = Arrays.copyOf(arr, arr.length);
		 int[] arr_merge = Arrays.copyOf(arr, arr.length);
		 int[] arr_heap = Arrays.copyOf(arr, arr.length);
		 int[] arr_quick = Arrays.copyOf(arr, arr.length);

		 long startTime = System.nanoTime();
		 insertion_sort(arr_insertion);
		 long endTime = System.nanoTime();
		 double duration = (endTime - startTime) / 1_000_000.00;
		 Writer("insertionsort_" + n + "_ " + data_type + "_output.txt", arr_insertion);
		 System.out.println("Insertion Sort: " + duration + "ms");	 

		 startTime = System.nanoTime();
		 Merge_Sort(arr_merge,0, arr_merge.length - 1);
		 endTime = System.nanoTime();
		 duration = (endTime - startTime) / 1_000_000.00;
		 Writer("mergesort_" + n + "_ " + data_type + "_output.txt", arr_merge);
		 System.out.println("Merge Sort: " + duration + "ms");
		 
		 startTime = System.nanoTime();
		 Heap_Sort(arr_heap);
		 endTime = System.nanoTime();
		 duration = (endTime - startTime) / 1_000_000.00;
		 Writer("heapsort_" + n + "_ " + data_type + "_output.txt", arr_heap);
		 System.out.println("Heap Sort: " + duration + "ms");

		 startTime = System.nanoTime();
		 quickSort(arr_quick, 0, arr_quick.length - 1);
		 endTime = System.nanoTime();
		 duration = (endTime - startTime) / 1_000_000.00;
		 Writer("quicksort_" + n + "_ " + data_type + "_output.txt", arr_quick);
		 System.out.println("Quick Sort: " + duration + "ms");
		 System.out.println();
	}
	
    public static void Writer(String fileName, int[] arr) {
		try {
			File file = new File(fileName);
			if(!file.exists())
				file.createNewFile();
			FileWriter file_writer = new FileWriter(fileName);
			BufferedWriter writer = new BufferedWriter(file_writer);
			for(int i =0; i<arr.length; i++) {
				writer.write(String.valueOf(arr[i]));
				writer.write("\n");
			}
			writer.close();
			
		}catch(IOException e) {
			e.printStackTrace();
		}
    }
    
	static void insertion_sort(int A[]){
		for (int j = 1; j < A.length; j++){
			int key = A[j];
			int i = j - 1;

			while (i >= 0 && A[i] > key){
				A[i + 1] = A[i];
				i = i - 1;
			}
			A[i + 1] = key;
		}
	}
	
	static void swap(int[] arr, int j, int i){
		 int temp = arr[i];
		 arr[i] = arr[j];
		 arr[j] = temp;
	}
	
	static int partition(int[] arr, int low, int high){
		int pivot = arr[high];

		int i = (low - 1);
		for(int j = low; j <= high - 1; j++){
			 if (arr[j] < pivot){
				 i++;
				 swap(arr, i, j);
			 }
		}
		swap(arr, i + 1, high);
		return (i + 1);
	}
	
	static void quickSort(int[] arr, int low, int high){
		 if (low < high){
			 int pivot = partition(arr, low, high);
			 quickSort(arr, low, pivot - 1);
			 quickSort(arr, pivot + 1, high);
		 }
	}
	
	static void Merge_Sort(int arr[], int p, int r){
		 if (p < r){
			 int q = (p + r)/2;
			 Merge_Sort(arr, p, q);
			 Merge_Sort(arr, q + 1, r);
			 Merge(arr, p, q, r);
		 }
	}
	static void Merge(int A[], int p, int q, int r){
		int n1 = q - p + 1;
		int n2 = r - q;
	
		int L[] = new int [n1];
		int R[] = new int [n2];
	
		for (int i=0; i < n1; i++)
			L[i] = A[p + i];
		for (int j=0; j < n2; j++)
			R[j] = A[q + 1+ j];
	
		int i = 0, j = 0;
		int k = p;
		while (i < n1 && j < n2){
			if (L[i] <= R[j]){
				A[k] = L[i];
				i++;
			}else{
				A[k] = R[j];
				j++;
			}
			k++;
		}	
		while (i < n1){
			A[k] = L[i];
			i++;
			k++;
		}	
		while (j < n2){
			A[k] = R[j];
			j++;
			k++;
		}
	}

	public static void maxHeapify(int[] A, int i, int n) {
        int l = left(i);
        int r = right(i);
        int largest = i;

        if (l < n && A[l] > A[largest]) {
            largest = l;
        }

        if (r < n && A[r] > A[largest]) {
            largest = r;
        }

        if (largest != i) {
            // Swap A[i] and A[largest]
            int temp = A[i];
            A[i] = A[largest];
            A[largest] = temp;

            maxHeapify(A, largest, n);
        }
    }

    public static int left(int i) {
        return 2 * i;
    }

    public static int right(int i) {
        return 2 * i + 1;
    }

    public static void Heap_Sort(int[] arr) {
        int n = arr.length;

        for (int i = n / 2 - 1; i >= 0; i--) {
            maxHeapify(arr, i, n);
        }

        for (int i = n - 1; i >= 0; i--) {
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            maxHeapify(arr, 0, i);
        }
    }


}
