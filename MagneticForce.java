import java.util.*;
public class MagneticForce {
    public static void main(String[] args) {
        int[] arr = {5, 4, 3, 2, 1, 1000000000};
        int magnet = 2;
        int ans = calculateMinimum(arr,magnet);
        System.out.println(ans);
    }
    private static int calculateMinimum(int[] arr,int mag){
        Arrays.sort(arr);
        if(mag == 2){
            return (arr[arr.length - 1] - arr[0]);
        }
        int l = 1;
        int m = arr[arr.length - 1] - arr[0] ;
        int ans = 0;
        while(l <= m){
            int mid = l + (m-l)/2;
            if(placeBalls(arr,mag,mid)){
                ans = mid;
                l = mid+1;
            }else{
                m = mid-1;
            }
        }
        return ans;
    }

    private static boolean  placeBalls(int[] arr, int m, int dist){
        int count = 1;
        int lpos = arr[0];
        for(int i = 1; i < arr.length; i++){
            if(arr[i] - lpos >= dist){
                count++;
                lpos = arr[i];
            }
            if(count >= m){
                return true;
            }
        }
        return false;
    }
}
