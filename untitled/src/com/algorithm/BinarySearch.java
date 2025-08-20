package com.algorithm;

public class BinarySearch {
    public static void main (String[] args) {
        int[] arr={5,21,55,88,98};
        int target= 55;
        System.out.println(target+" : "+binarySerach(arr, target));
    }

    private static int binarySerach (int[] arr, int target) {
        int low=0;
        int high=arr.length-1;

        while (low<=high){
            int mid=low+(high-low)/2;
            if(arr[mid]==target){
                return mid;
            }
            else  if(arr[mid]<target){
                low=mid+1;
            }
            else {
                high=mid+1;
            }
        }
        return -1;
    }
}
