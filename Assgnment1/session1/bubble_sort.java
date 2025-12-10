package session1;
public class bubble_sort {
    public static void main(String[] args) {
        //Bubble Sort
            int []Bblarr={3,6,45,61,43,7,8,9,78,34};
             System.out.println("The unSorted array:");
            for (int num : Bblarr) {
                System.out.print(num + " ");
            }
            System.out.println();
            bubbleSort(Bblarr);
            System.out.println("Sorted array:");
            for (int num : Bblarr) {
                System.out.print(num + " ");
            }
            System.out.println();
           
    }
  
     public static void bubbleSort(int[] arr) {
        int n = arr.length;
        boolean swapped;

       
        for (int i = 0; i < n - 1; i++) {
            swapped = false;

            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }
    }

}
