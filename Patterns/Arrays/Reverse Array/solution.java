import java.util.Arrays;
class Solution {
    static void revArray(int[] arr, int i){
        int n = arr.length;
        if(i >= n - i - 1) return;
        
        int temp = arr[i];
        arr[i] = arr[n - i -1];
        arr[n - i - 1] = temp;
        
        revArray(arr, i+1);
    }
    public void reverseArray(int arr[]) {
        // code here
        revArray(arr,0);
        // System.out.print("[");
        // int n = arr.length;
        // for(int i=0; i<n; i++){
        //     System.out.print(arr[i]);
        //     if(i != n-1){
        //         System.out.print(",");
        //     }
        // }
        // System.out.print("]");
    }
}