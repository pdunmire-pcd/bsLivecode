import java.util.ArrayList;
import java.util.List;

public class BSPractice {
    public static void main(String[] args) {
        List<Integer> nums = new ArrayList<>(List.of(3, 4, 4, 7, 9, 10, 15));

        System.out.println("-----Should all be true-----");
        System.out.println(contains(nums, 3));
        System.out.println(contains(nums, 4));
        System.out.println(contains(nums, 7));
        System.out.println(contains(nums, 9));
        System.out.println(contains(nums, 10));
        System.out.println(contains(nums, 15));
        System.out.println("-----Should all be false-----");
        System.out.println(contains(nums, 1));
        System.out.println(contains(nums, 2));
        System.out.println(contains(nums, 5));
        System.out.println(contains(nums, 8));
        System.out.println(contains(nums, 12));
        System.out.println(contains(nums, 16));
        System.out.println(contains(nums, 16));
        
    }

    // Precondition: items must be sorted
    // Must run in O(log(n)) time where n = items.size()
    public static <T extends Comparable<T>> boolean contains(List<T> items, T toFind) {
        //low pointer = 0
        int low = 0;
        
        //high pointer (the different indices) item size - 1
        int high = items.size() - 1;

        //keep on searching until low pointer is greater than high pointer
        // while loop...
        while (low <= high) {
        //  find midpoint = low + (high - low) / 2
            int midpoint = low + (high - low) / 2;
        //  mid_item = items[mid_idx]
            T mid_item = items.get(midpoint);
        //  compare mid_item to toFind if mid_item == toFind, return true
            if (mid_item.compareTo(toFind) == 0) {
                return true;
            // if mid_item < toFind, low = mid_idx + 1
            } else if (mid_item.compareTo(toFind) < 0) {
                low = midpoint + 1;
            // else mid_item > toFind, high = mid_idx - 1
            } else {
                high = midpoint - 1;
            }
        }
        //return false
        return false;
    }
}