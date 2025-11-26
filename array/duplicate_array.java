

import java.util.HashSet;

public class duplicate_array {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 4, 3, 5};
        System.out.println("Duplicate elements in the array:");
        
        HashSet<Integer> duplicates = new HashSet<>();
        HashSet<Integer> seen = new HashSet<>();
        
        for (int num : arr) {
            if (seen.contains(num)) {
                duplicates.add(num);
            } else {
                seen.add(num);
            }
        }
        
        for (int dup : duplicates) {
            System.out.println(dup);
        }
    }
}
