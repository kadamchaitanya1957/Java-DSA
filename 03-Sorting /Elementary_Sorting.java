import java.util.*;
public class Elementary_Sorting{
  
  public static void bubble_sort(int[]a){                           
                                                            
    int temp;
    int [] a = {5,4,3,2,1 };
   for(int i = 0 ; i<a.length-1 ; i++){
     System.out.println("pass:"+(i+1));          
     for(int j = 1; j<= (a.length - 1) - i; j++ ){
     if(a[j]<a[j-1]){
       temp = a[j];
       a[j] = a[j-1];
       a[j-1] = temp;
     } 
     for(int k=0 ;k<a.length;k++){ 
     System.out.print(a[k]+",");
     }
     System.out.println("");
     }
   }
//input: 5,4,3,2,1
//output: 
// pass:1
// 4,5,3,2,1,
// 4,3,5,2,1,
// 4,3,2,5,1,
// 4,3,2,1,5,
// pass:2
// 3,4,2,1,5,
// 3,2,4,1,5,
// 3,2,1,4,5,
// pass:3
// 2,3,1,4,5,
// 2,1,3,4,5,
// pass:4
// 1,2,3,4,5,
// }
-----------------------------------------------------------------------------------------------------------------------------------------------------------

  public static void selection_sort(int[] a){
  int []a = {5,4,3,2,1};
  int temp;
  int max;
   for(int i=a.length-1; i>0;i--){
     max = 0;
    System.out.println("pass:"+(a.length-i));
    for(int j = 0; j<=i; j++){
      if(a[j]>a[max]){
        max = j;
      }
    }
    temp = a[i];
    a[i]=a[max];
    a[max]=temp;
    
    for(int k = 0;k<a.length;k++){
      System.out.print(a[k]+",");
    }
    System.out.println();
   }
   }
}
// input: 5,4,3,2,1 
// output:
// pass:1
// 1,4,3,2,5,
// pass:2
// 1,2,3,4,5,
// pass:3
// 1,2,3,4,5,
// pass:4
// 1,2,3,4,5,
------------------------------------------------------------------------------------------------------------------------------------------

  public static void insertion_sort(int[] a){
    
  int[] a = {5,4,3,2,1,};
  int temp; 
  int min;
  for(int i = 0; i<=a.length - 2; i++){
     System.out.println("pass:"+(i+1));  
    for(int j = 1; j<a.length; j++){
      if(a[j]<a[j-1]){
         temp = a[j-1];
         a[j-1] = a[j];
         a[j] = temp; 
      }
      for(int k = 0; k<a.length; k++ ){
         System.out.print(a[k]+",");
      }
      System.out.println();
    }
  }
}
// input: [5,4,3,2,1]
// output:
//   pass:1
// 4,5,3,2,1,
// 4,3,5,2,1,
// 4,3,2,5,1,
// 4,3,2,1,5,
// pass:2
// 3,4,2,1,5,
// 3,2,4,1,5,
// 3,2,1,4,5,
// 3,2,1,4,5,
// pass:3
// 2,3,1,4,5,
// 2,1,3,4,5,
// 2,1,3,4,5,
// 2,1,3,4,5,
// pass:4
// 1,2,3,4,5,
// 1,2,3,4,5,
// 1,2,3,4,5,
// 1,2,3,4,5,
--------------------------------------------------------------------------------------------------------------------------------------------------------------------

/*
 * ===================================================================================================
 *  SORTING ALGORITHMS : BUBBLE vs. INSERTION vs. SELECTION SORT
 * ===================================================================================================
 *
 *  Feature          | Bubble Sort                | Insertion Sort             | Selection Sort
 *  -----------------+----------------------------+----------------------------+----------------------
 *  Core Idea        | Repeatedly swaps adjacent  | Builds sorted array one    | Finds minimum element
 *                   | elements if out of order;  | item at a time by shifting | in unsorted part and
 *                   | bubbles max to the end.    | larger elements right.     | swaps it to the front.
 *  -----------------+----------------------------+----------------------------+----------------------
 *  Best Time        | O(n)  (with early-exit)    | O(n)  (already sorted)     | O(n^2)
 *  Average Time     | O(n^2)                     | O(n^2)                     | O(n^2)
 *  Worst Time       | O(n^2)                     | O(n^2)                     | O(n^2)
 *  Space Complexity | O(1)  (In-place)           | O(1)  (In-place)           | O(1)  (In-place)
 *  -----------------+----------------------------+----------------------------+----------------------
 *  Stability        | Stable                     | Stable                     | Unstable (std swap)
 *  Adaptive?        | Yes (stops if 0 swaps)     | Yes (fast if nearly sorted)| No (always full scan)
 *  Max Swaps/Writes | O(n^2) swaps               | O(n^2) shifts              | O(n) swaps (<= n - 1)
 *  -----------------+----------------------------+----------------------------+----------------------
 *  Best Use Case    | Educational / teaching     | Small or nearly sorted     | Expensive memory writes
 *                   | basic sorting mechanics.   | arrays (used in Timsort).  | (minimizes swaps).
 *
 * ===================================================================================================
 */
  

  
  
