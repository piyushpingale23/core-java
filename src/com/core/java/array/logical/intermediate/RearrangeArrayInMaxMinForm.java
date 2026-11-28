
package com.core.java.array.logical.intermediate;

import java.util.Arrays;

public class RearrangeArrayInMaxMinForm {

    public static void main(String[] args) {

        int[] array = {1, 2, 3, 4, 5, 6, 7};

        System.out.println("Before RearrangeArrayInMaxMinForm: " + Arrays.toString(array));

        int[] newArray = new int[array.length];

        int left = 0;
        int right = array.length - 1;
        int index = 0;

        while (left <= right) {

            // Pick maximum element.
            newArray[index] = array[right];
            index++;
            right--;

            // Pick minimum element.
            if (left <= right) {
                newArray[index] = array[left];
                index++;
                left++;
            }
        }

        System.out.println("After RearrangeArrayInMaxMinForm : " + Arrays.toString(newArray));
    }
}
