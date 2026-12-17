public class Maths {
// q1 prime numbers till a given number n using the seive method 
// here n is the number till which we have to find the prime numbers 
// and the array named prime[] is a boolean array having size n+1;

//  false in an array index  means the number is prime 
//  all the values intially in an boolean array are false 
  
  public static void seive(int n, boolean []  prime){
    for (int i = 2; i*i <= n; i++){
       if(!primes[i]){
         for(int j = i * 2; j < = n; j += i){
           primes[j] = true;
         }
       }
    }
    for (int i = 2; i < = n; i++){
      if(!primes[i]){
        System.out.println(i+ " ");
      }
    }
  }
