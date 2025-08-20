package com.algorithm;

public class InsertionSort {
    public static void main (String[] args) {
        int[] arr={24,8,316,74,55,1,6,645};
        sortArray(arr);
    }

    private static void sortArray (int[] arr) {
        for(int i=1; i<arr.length;++i){
            int k=arr[i];
            int j=i-1;
            while(j>=0 && arr[j]>k){
                arr[j+1]=arr[j];
                j=j-1;
            }
            arr[j+1]=k;
        }

        for(int i: arr){
            System.out.print(i+" ");
        }
    }
}
