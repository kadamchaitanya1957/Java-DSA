import java.util.*;
public class cyclic_count{
  public static void main(String[] args){  
    count sort
    int [] a = {5,2,1,7,4,4,6,0,6,1,3,9,8};

    // find the max number in this array 
    int max = a[0];
    for(int n: a){
      if(max < n){
        max = n;
      }
    }

    // creatiing a frequency array:
    int[] countArray = new int[max + 1];

    for(int n: a){
      countArray[n]++;
    }

    //printing the frequency array
     System.out.println(Arrays.toString(countArray));

    // placing the sorted array in place:
    int index = 0;
    for(int i=0; i<=max; i++){
      while(countArray[i]>0){
        a[index]=i;
        index++;
        countArray[i]--;
      }
    }
    // printing the sorted array:
    System.out.println(Arrays.toString(a));


    //cycle sort
    int[] a ={3,5,2,1,4};
    int temp;
    int i = 0;
    while(i < a.length){
      int correct = a[i]-1;
      if(a[i]!=a[correct]){
       temp = a[i];
       a[i] = a[correct];
        a[correct] = temp; 
      }
      else{
        i++;
      }
    }
     System.out.println(Arrays.toString(a));
   }
}
