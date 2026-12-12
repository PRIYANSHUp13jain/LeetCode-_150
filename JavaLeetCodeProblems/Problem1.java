//You are given two integer arrays nums1 and nums2, sorted in non-decreasing order, and two integers m and n, representing the number of elements in nums1 and nums2 respectively.
class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int temp[]=new int[m];
        for(int pt=0;pt<m;pt++){
            temp[pt]=nums1[pt];
        }
        int i=0,j=0,k=0;
        while(i<temp.length && j<nums2.length){
            if(temp[i]<=nums2[j]){
                nums1[k]=temp[i];
                i++;
            }else{
                nums1[k]=nums2[j];
                j++;
            }
            k++;
        }
        while(i<temp.length){
            nums1[k]=temp[i];
            i++;
            k++;
        }
        while(j<nums2.length){
            nums1[k]=nums2[j];
            j++;
            k++;
        }
    }
}