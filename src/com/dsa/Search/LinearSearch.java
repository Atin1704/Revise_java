package com.dsa.Search;

import java.util.List;

public class LinearSearch {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int target = 3;
        boolean result = LinearSearchResult(arr, target,1,3);
        System.out.println("Is target found? " + result);

    }

    public static boolean LinearSearchResult(int[] arr,int target) {
        for (int i = 0; i < arr.length; i++) {

                if (arr[i] == target) {
                    return true;
                }
            }
            return false;
        }


    public static boolean SearchinString(String str, char target) {
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == target) {
                return true;
            }
        }
        return false;

    }

    public static boolean SearchinList(List<Integer> list, int target) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) == target) {
                return true;
            }
        }
        return false;}

    public static boolean LinearSearchResult(int[] arr,int target,int start,int end) {
        for (int i = start; i < end; i++) {

            if (arr[i] == target) {
                return true;
            }
        }
        return false;
    }





}




