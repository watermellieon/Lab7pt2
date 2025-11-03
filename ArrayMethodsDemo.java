import java.util.Arrays;

/**
 * 
 * ArrayMethodsDemo demonstrates various array operations including
 * copying, searching, and reversing arrays.
 * 
 * @author Ellie Russo, erusso@student.sdccd.edu
 * @version 1.0
 * @since 11/3/2025
 */

public class ArrayMethodsDemo {
    private int[] myArray;

    // Constructor to initialize the array
    public ArrayMethodsDemo(int[] inputArray) {
        myArray = inputArray;
    }

    /**
     * Returns the instance variable array.
     * @return the current myArray
     */
    public int[] getArray() {
        return myArray;
    }

    /**
     * Creates and returns a copy of myArray using Arrays.copyOf().
     * @return a copy of myArray
     */
    public int[] copyArray() {
        return Arrays.copyOf(myArray, myArray.length);
    }

    /**
     * Returns the index of the last occurrence of the given key,
     * or -1 if the key is not found.
     * @param key value to search for
     * @return the last index of key or -1 if not found
     */
    public int findLast(int key) {
        for (int i = myArray.length - 1; i >= 0; i--) {
            if (myArray[i] == key) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Returns an array of all indexes where the key occurs in myArray.
     * If the key is not found, returns an empty array.
     * @param key the value to search for
     * @return array of all indexes where key occurs
     */
    public int[] findAll(int key) {
        int count = 0;
        for (int i = 0; i < myArray.length; i++) {
            if (myArray[i] == key) {
                count++;
            }
        }

        if (count == 0) {
            return new int[0];
        }

        int[] indexes = new int[count];
        int pos = 0;
        for (int i = 0; i < myArray.length; i++) {
            if (myArray[i] == key) {
                indexes[pos++] = i;
            }
        }
        return indexes;
    }

    /**
     * Reverses the given integer array and returns it.
     * @param inArray array to reverse
     * @return the reversed array
     */
    public int[] reverseArray(int[] inArray) {
        int left = 0, right = inArray.length - 1;
        while (left < right) {
            int temp = inArray[left];
            inArray[left] = inArray[right];
            inArray[right] = temp;
            left++;
            right--;
        }
        return inArray;
    }

    /**
     * Main method to test all array methods.
     */
    public static void main(String[] args) {
        int[] numbers = { 3, 5, 7, 5, 9, 5, 2 };

        ArrayMethodsDemo demo = new ArrayMethodsDemo(numbers);

        System.out.println("Original Array: " + Arrays.toString(demo.getArray()));

        int[] copy = demo.copyArray();
        System.out.println("Copied Array:   " + Arrays.toString(copy));

        int key = 5;
        System.out.println("Last index of " + key + ": " + demo.findLast(key));

        int[] allIndexes = demo.findAll(key);
        System.out.println("All indexes of " + key + ": " + Arrays.toString(allIndexes));

        int[] reversed = demo.reverseArray(Arrays.copyOf(numbers, numbers.length));
        System.out.println("Reversed Array: " + Arrays.toString(reversed));
    }
}