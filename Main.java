import java.util.Random;
import java.util.Scanner;


public class Main {
    private static final int[] zNArray = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String choice = "";
        int target;
        do{
        System.out.println("Menu of Searching and Sorting Testbed.");
        System.out.println("");
        System.out.println("1)   Linear searching");
        System.out.println("2)   Binary searching");
        System.out.println("3)   O(n^2) type of sorting");
        System.out.println("4)   O(n*log(n)) type of sorting");
        System.out.println("5)   Sorting performance");
        System.out.println("");
        System.out.println("q/Q) Quit");
        System.out.println("");
        System.out.print("Your choice: ");
        choice = scanner.nextLine().trim();
        switch( choice.toUpperCase()) {
            case "1":
                System.out.print("In the list are values 0, ..., 9; which value would you like to search with linear search? ");
                target = readInt(scanner);
                System.out.println();
                if(linearSearchAlg(target) == true) {
                    System.out.println("Found");
                } else System.out.println("Not found");
                System.out.println();
                break;
            case "2":
                System.out.print("In the list are values 0, ..., 9; which value would you like to search with binary search? ");
                target = readInt(scanner);
                System.out.println();
                if(binarySearchAlg(target) == true) {
                    System.out.println("Found");
                } else System.out.println("Not found");
                System.out.println();
                break;
            case "3":
                System.out.println();
                slowSorting();
                System.out.println();
                break;
            case "4":
                System.out.println();
                fasterSorting();
                System.out.println();
                break;
            case "5":
                System.out.println("Choice 5 not implemented.");
                System.out.println();
                break;
            case "Q":
                scanner.close();
                break;
            default:
                System.out.println();
                System.out.println("Please select a valid choice! The choices are: 1, 2, 3, 4, 5, Q/q");
                System.out.println();
        }
        } while(!choice.equalsIgnoreCase("Q"));
         scanner.close();
    }
   
    static boolean linearSearchAlg(int target) {
      for(int i=0;i<zNArray.length;i++) {
        if(zNArray[i] == target) {
            return true;
        }
      }
      return false;  
    }

    static boolean binarySearchAlg(int target){
    int left = 0;
    int right = zNArray.length - 1;
    while(left <= right){
        int mid = (left + right) / 2;
        if(zNArray[mid] == target)
            return true;
        else if(zNArray[mid] < target)
            left = mid + 1;
        else
            right = mid - 1;
    }
    return false;
    }

    // Exchange sort (O^n^2)
    static void slowSorting() {
        Random rnd = new Random();
        int n = 10;
        int[] randArray = new int[n];
        System.out.println("Data set before exchange sorting:");
        for(int i = 0; i < n;i++) {
        randArray[i] = rnd.nextInt(100);
        System.out.print(randArray[i] + " ");
        }
        System.out.println();
        for(int i = 0; i < n; i++) {
            for(int j=i+1;j < n;j++) {
            if(randArray[i] > randArray[j]) {
                swapArr(randArray, i, j);
            }
        }
        }
        System.out.println();
        System.out.println("Data set after exchange sorting:");
        for (int i = 0; i < n; i++ ) {
            System.out.print(randArray[i] + " ");
        }
        System.out.println();
    }
    // Quicksort, O(n log n), separated into 3 functions
    static void fasterSorting() {
        Random rnd = new Random();
        int n = 10;
        int[] randArray = new int[n];

        System.out.println("Data set before quicksort:");
        for(int i=0; i <= n-1; i++) {
            randArray[i] = rnd.nextInt(100);
            System.out.print(randArray[i] + " ");
        }
        System.out.println();

        quickSort(randArray, 0, n-1);
        System.out.println("Data set after quicksort:");
        for(int i=0; i <= n-1; i++) {
            System.out.print(randArray[i] + " ");
        }
        System.out.println();
    }

    static void quickSort(int[] arr, int low, int high) {
        if(low < high) {
            int p = partition(arr, low, high);

            quickSort(arr, low, p - 1);
            quickSort(arr, p + 1, high);
        }
    }

    static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        for(int j = low; j <= high-1;j++) {
            if(arr[j] < pivot) {
                i++;
                swapArr(arr, i, j);
            }
        }
        swapArr(arr, i+1, high);
        return i+1;
    }

    static void swapArr(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    static int readInt(Scanner scanner) {
    while (!scanner.hasNextInt()) {
        System.out.print("Please input a number: ");
        scanner.nextLine();
    }
    int value = scanner.nextInt();
    scanner.nextLine();
    return value;
}
}