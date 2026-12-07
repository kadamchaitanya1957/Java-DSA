import java.util.*;
 public class Array {

     
    public static int binarysearch(int a[],int find){

       //q1 Search for an element with binary search

       int beg = 0;
       int end = a.length - 1;
       int mid = (beg + end)/2;
        while(beg <= end){
           if( a[mid] == find){
            return mid;
        }                                    
           if(a[mid] < find){ 
             beg = mid + 1;

           }
           else{
             end = mid - 1;
           }
           mid = (beg + (end-beg))/2;
        }
       
        return -1;
    }
-------------------------------------------------------------------------------------------------------------------------

// binary search in matrices : 
// 1.for rows sorted and columns sorted independently

   int[][] arr  = {
        {10,20,30,40},
        {15,25,35,45},
        {28,29,37,49},
        {33,34,38,50}
     };
     
     System.out.println(Arrays.toString(search(arr,37)));
    }
    public static int[] search(int[][] matrix,int target){
      for rows sorted and columns sorted independently
      int r = 0;
      int c = matrix.length-1;
      while(r < matrix.length && c >= 0){
         if(matrix[r][c]==target){
            return new int[]{r,c};
         }
         else if(matrix[r][c] < target){
            r++;
         }
         else{
            c--;
         }
      }
      return new int[]{-1,-1};
 -------------------------------------------------------------------------------------------------------------------------
     
     
    // for an entirely sorted matrix
     int[][] arr = {
      {1,2,3,4},
      {5,6,7,8},
      {9,10,11,12},
      {13,14,15,16},
     };
      System.out.println(Arrays.toString(search(arr,16)));
     public static int[] search(int[][] matrix,int target){
      int rows = matrix.length;
      int cols = matrix[0].length;

      if(rows == 1){
         return binarysearch(matrix ,0,0,cols-1,target);
      }
      int rstart = 0;
      int rend = rows - 1 ;
      int cmid = cols / 2;

      while(rstart < (rend - 1)){
         int mid = rstart + (rend - rstart)/2;
         if(matrix[mid][cmid] == target){
            return new int[]{mid,cmid};
         }
         else if(matrix[mid][cmid] < target){
            rstart = mid;
         }
         else{
            rend = mid;
         }
        
      }
      // the two rows remaining check wether the mid column jas the target 
      if (matrix[rstart][cmid] == target ){
            return new int []{rstart, cmid};
         }
      
       if (matrix[rstart+1][cmid] == target ){
            return new int []{rstart+1, cmid};
         }

        // if not then ,
        if( target <= matrix[rstart][cmid - 1]){
         return binarysearch(matrix,rstart,0,cmid-1,target);
        }
        if( target >= matrix[rstart][cmid + 1]  && target <= matrix[rstart][cols-1] ){
         return binarysearch(matrix,rstart,cmid+1,cols-1,target);
        }
        if( target <= matrix[rstart + 1][cmid - 1]){
         return binarysearch(matrix,rstart+1,0,cmid-1,target);
        }
       else{
          return binarysearch(matrix,rstart+1,cmid+1,cols-1,target);
       }
      
    }

    public static int[] binarysearch(int[][] matrix,int row, int cstart , int cend ,int target){
      while(cstart <= cend){
         int mid = cstart + (cend - cstart)/2;
         if(matrix[row][mid] == target){
            return new int[]{row,mid};
         }
         if(matrix[row][mid] < target){
            cstart = mid + 1;
         }      
         else{
            cend = mid - 1;
         }
      }
      return new int[]{-1,-1};
    }
 } 
   

-------------------------------------------------------------------------------------------------------------------------
     // q2 Pairs in an array 

     public static void pairs(int a[]){
        for(int i = 0; i < a.length; i++){
            int curr = a[i];
            for(int j = i+1; j<a.length; j++){
                System.out.print("("+ curr + "," + a[j] +")");
            }
            System.out.println();
        }
     }

     // q3 Print all subarrays find their individual sums, max sum and min sum.
     //Brute force method
     
    public static void subarray(int a[]){
        int totsubarrays = (((a.length)*(a.length+1))/2);
        int sumarr[] = new int[totsubarrays];
        int count = 0;
        for(int i=0; i<a.length; i++){
            for( int j = i; j<a.length; j++){
                int sum = 0;
                for(int k = i; k<= j; k++){
                    sum = sum + a[k];
                    System.out.print(a[k]+" ");
                    
                }
              sumarr[count] = sum;
              count++;
              System.out.println();
            }
            System.out.println();

        }
        System.out.println("The sum of subarray's:");
        for(count=0; count<sumarr.length; count++){
            System.out.print(sumarr[count]+" ");
        }
        System.out.println();
        int max = sumarr[0];
        int min = sumarr[0];
        for(int i=1; i<sumarr.length; i++){
               if( max < sumarr[i]){
                max = sumarr[i];
               } 
        }
        System.out.println("The max sum of subarray's is: "+max);
         for(int i=1; i<sumarr.length; i++){
               if( min > sumarr[i]){
                min = sumarr[i];
               } 
        }
        System.out.println("The min sum of subarray's is: "+min);

    }
 
    
    public static void main(String args[]){
        int a[] = {2,4,6,8,10}; 
        subarray(a);
      
    }
 }
