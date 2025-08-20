package com.algorithm;

public class LinearSearch {
    public static void main (String[] args) {
        int[] arr={52,64,86,14,65};
        int target= 16;
        System.out.println(target+" : "+linearSerach(arr, target));
    }

    public static int linearSerach(int[] arr, int target){
        for(int i=0; i<arr.length; i++){
            if(arr[i]==target){
                return i;
            }
        }
        return -1;
    }
}
