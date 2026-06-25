package ArrayAndString.MergeSortedArray;

import java.util.Arrays;

public class MergeSortedArray {

    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1; // cuối phần tử hợp lệ của nums1
        int j = n - 1; // cuối nums2
        int k = m + n - 1; // cuối nums1

        while (i >= 0 && j >= 0) {
            if (nums1[i] > nums2[j]) {
                nums1[k] = nums1[i];
                i--;
            } else {
                nums1[k] = nums2[j];
                j--;
            }
            k--;
        }

        while (j >= 0) {
            nums1[k] = nums2[j];
            j--;
            k--;
        }
    }

    public static void main(String[] args) {
        int[] nums1 = { 1, 2 };
        int m = 2;

        int[] nums2 = {};
        int n = 0;

        merge(nums1, m, nums2, n);

        System.out.println(Arrays.toString(nums1));
    }
}