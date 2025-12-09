package com.searchdemo;

public class binarysearch {

public static int binarySearch(int[] arr, int key) {
    int left = 0, right = arr.length - 1;

    while (left <= right) {
        int mid = (left+right) / 2;
        if (arr[mid] == key) {
            return mid; // found
        } else if (arr[mid] < key) {
            left = mid + 1; // search right
        } else {
            right = mid - 1; // search left
        }
    }
    return -1; // not found
}

public static void main(String[] args) {
    int[] arr = {2, 4, 6, 8, 10, 12};
    int key = 8;
    int result = binarySearch(arr, key);

    if (result != -1) {
        System.out.println("Element found at index: " + result);
    } else {
        System.out.println("Element not found");
    }
}
}