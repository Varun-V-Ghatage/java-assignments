package session1;

import java.util.Scanner;

public class binary_search {
   
      public static int binarySearch(int []arr,int target){
        int left = 0;
        int right = arr.length - 1;
          while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                return mid; 
            }
              if (arr[mid] < target) {
                left = mid + 1; 
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

     public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int[] Barr={1,2,4,5,6,8,9};
              for (int dig : Barr) {
                System.out.print(dig + " ");
            }
            System.out.println();
            System.out.println("Lets check for Binary Search");
            System.out.print("Enter the target element : ");
            int target=sc.nextInt();
            int result = binarySearch(Barr,target);
            if(result!=-1){
                System.out.println("We found the number at index : "+result);
            }else{
                System.out.println("We didnt get the element.");
            }
            sc.close();
     }

}
