package com.core.java.array.logical.intermediate;

import java.util.Arrays;

public class SortArrayOfZerosOnesAndTwos {

    public static void main(String[] args) {

        int[] array = {2, 0, 1, 2, 1, 0, 1};

        System.out.println("Before SortArrayOfZerosOnesAndTwos: " + Arrays.toString(array));

        int[] newArray = new int[array.length];

        int zeroCount = 0;
        int oneCount = 0;
        int twoCount = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] == 0) {
                zeroCount ++;
            } else if (array[i] == 1) {
                oneCount ++;
            } else twoCount ++;
        }

        int zeroStartIndex = 0;
        int oneStartIndex = zeroCount;
        int twoStartIndex = zeroCount + oneCount;
        for (int i = 0; i < array.length; i++) {
            if (array[i] == 0) {
                newArray[zeroStartIndex] = array[i];
                zeroStartIndex ++;
            } else if (array[i] == 1) {
                newArray[oneStartIndex] = array[i];
                oneStartIndex ++;
            } else {
                newArray[twoStartIndex] = array[i];
                twoStartIndex ++;
            }
        }

        System.out.println("After SortArrayOfZerosOnesAndTwos : " + Arrays.toString(newArray));

    }
}
