package com.algorithm;

public class SelectionSort {
    public static void main (String[] args) {
        int[] arr={24,8,316,74,55,};
        sortArray(arr);
    }

    private static void sortArray (int[] arr) {
        for(int i=0; i<arr.length;i++){
            int min=i;
            for(int j=i+1; j<arr.length; j++){
                if(arr[j]<arr[min]){
                    min=j;
                }
            }
            int temp=arr[i];
            arr[i]=arr[min];
            arr[min]=temp;
        }
        for(int i:arr){
            System.out.print(i+" ");
        }
        String str="abc";
    }
}

