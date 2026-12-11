public class String_basics{
  public static void main(String[] args){
    String a  = "chaitanya";
    //to reverse a string 

    // using a string-builer it's easy however string-builders are needed to be declared 
    // unlike string builders which are mutable and have so many methods predefined,
    // this is a proper string. Hence it is immutable and we cannot change it at all 
    // however we can create a new string object that will contain its reversed version.
    
    String reversed = new StringBuilder(a).reverse().toString();   
    System.out.println(reversed);    

    // now without using the string builder but by the two pointer approch 

    char[] chars = a.toCharArray();
    int left = 0;
    int right = chars.length - 1;
    char temp;

    while(left < right){
      temp = chars[left];
      chars[left] = chars[right];
      chars[right] = temp;
      left++;
      right--;
    }
    String reversed = new String(chars);
    System.out.println("Reversed: "+reversed);       

---------------------------------------------------------------------------------------------------------------------------------------------------

//pallindrome check :

  //Stringbuilder method :
  String str =  ababa;
  String rev = StringBuilder(str).reverse().toString();
  boolean isPalindrome = str.equals(rev);
    System.out.println("Is Palindrome: " + isPalindrome);

  // two pointer :
    char[] chars = str.toCharArray();
    int start = 0;
    int end = chars.length - 1;
    while(start < end ){
      if (char[start] != char[end]){
        return false
          }
      else{
         start++;
         end--;
      }
    }
    return true;
-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

  // frequency count:

 // Frequency count (for lowercase English letters)
    String str = "chaitanya";
    int[] freq = new int[26];

    for (int i = 0; i < str.length(); i++) {
      char ch = str.charAt(i);
      freq[ch - 'a']++;
    }

    // Print characters that appeared at least once
    for (int i = 0; i < 26; i++) {
      if (freq[i] > 0) {
        System.out.println((char) (i + 'a') + " : " + freq[i]);
      }
    }

-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

// concatenation: strings vs stringbuilders

  // 1. Repeated concatenation using '+' with String (O(n^2) time)
  
    long startString = System.nanoTime();
    String str = "";
    for (int i = 0; i < 10000; i++) {
      str += 'a'; // Creates a brand-new String object on every iteration
    }

    // 2. Repeated appending using StringBuilder.append() (O(n) time)
    
    StringBuilder sb = new StringBuilder();
    for (int i = 0; i < 10000; i++) {
      sb.append('a'); // Modifies the internal char[] buffer in place
    }
    String result = sb.toString();
----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

// Anagrams : Two strings are anagrams if they contain the same characters with the same counts, even if the order differs.
// Baisic way to approach will be arrange all elements in sorted order so all of them are aplhabetically arranged

    String s1 = "silent";
    String s2 = "listen";
      if(s1.length() != s2.length()){
         System.out.println("not an anagram");
         return;
      }

      char[] chars1 = s1.toLowerCase().toCharArray();
      char[] chars2 = s2.toLowercase().toCharArray();
         Arrays.sort(chars1);
         Arrays.sort(chars2);
        for(int i = 0; i<chars1.length; i++){
            if(chars1[i] != chars2[i] ){
           System.out.println("not an anagram"); 
           return;   
            }
        
        }
       System.out.println("valid anagram");
---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

  
  
  
