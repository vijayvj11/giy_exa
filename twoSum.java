// User function Template for Java

class Solution {
    public static int[]  twoSum(int[] arr,int target) {
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
            if(arr[i]+arr[j]==target)
                return new int[]{i,j};
            }
        }
        return new int[]{};
    }
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6};
        for(int num:twoSum(arr,3))
        System.out.println(num);
    }
}