package com.core.java.array.logical.basic;

public class CountEvenAndOddNumbers {

    public static void main(String[] args) {

        int[] array = {1, 2, 3, 4, 5, 6};

        int evenCount = 0;
        int oddCount = 0;

//        for (int i = 0; i < array.length; i++) {
//
//            if (array[i] % 2 == 0) {
//                evenCount ++;
//            } else oddCount++;
//        }

        // 2 Pointers
        int start = 0;
        int end = array.length - 1;
        while (start <= end) {
            if (array[start] % 2 == 0) {
                evenCount ++;
            } else oddCount ++;

            if (start != end) {
                if (array[end] % 2 == 0) {
                    evenCount++;
                } else oddCount++;
            }

            start ++;
            end --;
        }

        System.out.println("even count: " + evenCount);
        System.out.println("odd count : " + oddCount);

    }
}
