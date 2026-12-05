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
        // In Java, an ArrayList is a resizable array found in the java.util package.
        // Unlike standard arrays, it dynamically grows and shrinks as you add or remove elements.

        // 1. Create an ArrayList of Strings
        ArrayList<String> languages = new ArrayList<>();

        // 2. ADD: Append elements (or insert at a specific index)
        languages.add("Java");
        languages.add("Python");
        languages.add("C++");
        languages.add(1, "JavaScript"); // Inserts at index 1, shifting others right
        System.out.println("After add: " + languages); 
        // Output: [Java, JavaScript, Python, C++]

        // 3. GET: Retrieve an element by its index (0-based)
        String secondLang = languages.get(1);
        System.out.println("Element at index 1: " + secondLang); 
        // Output: JavaScript

        // 4. SET: Update/replace an existing element at a specific index
        languages.set(2, "Go"); // Replaces "Python" with "Go"
        System.out.println("After set: " + languages); 
        // Output: [Java, JavaScript, Go, C++]

        // 5. REMOVE: Delete an element by index OR by object value
        languages.remove(3);           // Removes by index ("C++")
        languages.remove("JavaScript"); // Removes by value
        System.out.println("After remove: " + languages); 
        // Output: [Java, Go]
    }
}
