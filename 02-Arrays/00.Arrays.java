public class Array0 {
     // q1 traversal of an array 
    public static void traversal (int a[]){
      for(int i = 0 ; i < a.length; i++){
            System.out.println(a[i]);
        }
    }

  // q2 reverse an array 
  public static void reverse(int a[]){
    int low = 0;
    int high = n-1;
    int temp;
    while(low < high){
      temp = a[low];
      a[low] = a[high];
      a[high] = temp;
      low++;
      high--;
    }
    for(int i = 0 ; i < a.length; i++)
      {
        System.out.println(a[i]);
      }
  }

    // q3 linear search
      public static int linearSearch(int a[], int target) {
        for (int i = 0; i < a.length; i++) {
            if (a[i] == target) {
                return i; // Target found at index i
            }
        }
        return -1; // Target not found
    }

   //q4 max and min elemments in an array
  public static void maxmin(int a[]){
    int max = Integer.MIN_VALUE;
    int min = Integer.MAX_VALUE;
    for(int i = 0 ; i <  a.length ; i++)
      {
        if (a[i] < min ){
          min = a[i];
        }
        if (a[i] > max ){
          max = a[i]
            }
      }
        


  
      

    













}
