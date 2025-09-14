package task;

import java.util.*;
import java.io.*;

public class Task {

	static int[] readArray(String fileName) {

		try {
			Scanner file = new Scanner(new File(fileName));
			int[] array = new int[100000];
			int i = 0;
			while (file.hasNextInt()) {
				array[i++] = file.nextInt();
			}
			file.close();
			return Arrays.copyOf(array, i);
		} catch (FileNotFoundException e) {
			return null;
		}
	}

	static boolean writeArray(int[] array, String fileName) {
		try {
			PrintWriter file = new PrintWriter(new FileWriter(fileName));
			for (int i = 0; i < array.length; i++) {
				file.println(array[i]);
			}
			file.close();
			return true;

		} catch (IOException e) {
			return false;
		}
	}

	static int[] randomArray(int size, int min, int max) {

		Random rand = new Random();
		int[] array = new int[size];
		for (int i = 0; i < size; i++) {
			int r = rand.nextInt(max - min + 1) + min;
			array[i] = r;

		}
		return array;
	}

	static void showArray(int[] array) {

		for (int i = 0; i < array.length; i++) {
			System.out.print(array[i] + "\t");

			if (i % 10 == 9) {
				System.out.println();
			}

		}
		if (array.length % 10 != 0) {
			System.out.println();
		}
	}

	static boolean isAscending(int[] array) {
		for (int i = 0; i < array.length - 1; i++) {
			if (array[i] > array[i + 1]) {
				return false;
			}
		}
		return true;
	}

	static void sortBubble(int[] array) {
		boolean swaped = false;
		long startTime = System.currentTimeMillis();
		for (int i = 0; i < array.length - 1; i++) {
			for (int j = 0; j < array.length - 1; j++) {
				if (array[j] > array[j + 1]) {
					swap(array, j, j + 1);
					swaped = true;
				}
			}
			if (!swaped) {
				break;
			}
		}

		long endTime = System.currentTimeMillis();

		showArray(array);
		System.out.println("Ascending: " + isAscending(array));
		System.out.println("Sort miliseconds: " + (endTime - startTime));
	}

	static void sortInsertion(int[] array) {

		long startTime = System.currentTimeMillis();
		for (int i = 1; i < array.length; i++) {
			int temp = array[i];
			int j;
			for (j = i - 1; j >= 0; j--) {
				if (array[j] > temp) {
					array[j + 1] = array[j];
				} else {
					break;
				}
			}
			array[j + 1] = temp;

		}
		long endTime = System.currentTimeMillis();
		showArray(array);
		System.out.println("Ascending: " + isAscending(array));
		System.out.println("Sort miliseconds: " + (endTime - startTime));
	}

	static void sortSelection(int[] array) {
		long startTime = System.currentTimeMillis();
		for (int i = 0; i < array.length - 1; i++) {
			int min = i;
			for (int j = i + 1; j < array.length; j++) {
				if (array[j] < array[min]) {
					min = j;
				}
			}
			swap(array, i, min);
		}
		long endTime = System.currentTimeMillis();

		showArray(array);
		System.out.println("Ascending: " + isAscending(array));
		System.out.println("Sort miliseconds: " + (endTime - startTime));
	}

	static void swap(int[] array, int pos1, int pos2) {
		int temp;
		temp = array[pos1];
		array[pos1] = array[pos2];
		array[pos2] = temp;
	}

	public static void main(String[] args) {

		int[] arrayA = readArray("../LD2_Umbrasko_Ds/bin/task/source.txt");

		if (arrayA == null) {
			System.out.println("Fault to read file source.txt");
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter array size");
			int size = sc.nextInt();
			do {
				if (size > 100000) {
					System.out.println("Please enter value less than 10000");
					size = sc.nextInt();
				}
			} while (size > 100000);
			int[] arrayB = randomArray(size, -10000, 10000);
			System.out.println("Please select sort option - ");
			System.out.println("Press 1 to choose bubble sort");
			System.out.println("Press 2 to choose insertion sort");
			System.out.println("Press 3 to choose selection sort");
			int choose = sc.nextInt();
			sc.close();
			System.out.println("Unsorted Array");
			showArray(arrayB);
			System.out.println("Ascending: " + isAscending(arrayB));
			switch (choose) {
			case 1:
				System.out.println("your choise is Bubble sort");
				sortBubble(arrayB);
				break;
			case 2:
				System.out.println("your choise is Insertion sort");
				sortInsertion(arrayB);
				break;
			case 3:
				System.out.println("your choise is Selection sort");
				sortSelection(arrayB);
				break;
			}
			writeArray(arrayB, "../LD2_Umbrasko_Ds/bin/task/result.txt");

		} else {
			System.out.println("Please select sort option - ");
			System.out.println("Press 1 to choose bubble sort");
			System.out.println("Press 2 to choose insertion sort");
			System.out.println("Press 3 to choose selection sort");
			try (Scanner sc = new Scanner(System.in)) {
				int choose = sc.nextInt();
				System.out.println("Unsorted Array");
				showArray(arrayA);
				System.out.println("Ascending: " + isAscending(arrayA));
				switch (choose) {
				case 1:
					System.out.println("your choise is Bubble sort");
					sortBubble(arrayA);
					break;
				case 2:
					System.out.println("your choise is Insertion sort");
					sortInsertion(arrayA);
					break;
				case 3:
					System.out.println("your choise is Selection sort");
					sortSelection(arrayA);
					break;
				}
				writeArray(arrayA, "../LD2_Umbrasko_Ds/bin/task/result.txt");
			} catch (Exception e) {
				System.out.println("Error");
			}
		}
	}
}
