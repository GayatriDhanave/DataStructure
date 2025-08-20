package com.algorithm;

public class BubbleSort {
    public static void main (String[] args) {
        int[] arr={24,82,36,75,55,};
        sortArray(arr);
    }

    private static void sortArray (int[] arr) {
        for (int i=0; i< arr.length; i++){
            boolean flag=false;
            for(int j=0; j<arr.length-1-i; j++){
                if (arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    flag=true;
                }
            }
        }

        for(int i: arr){
            System.out.print(i+" ");
        }
    }
}
