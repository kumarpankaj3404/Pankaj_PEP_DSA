
public class KokoBanana{
    public static void main(String[] args) {
        int[] arr = {30,11,23,4,20};
        int h = 5;
        int ans = minEatingSpeed(arr, h);
        System.out.println(ans);
    }
    private static int minEatingSpeed(int[] piles, int h) {
        int right = 0;
        for(int i : piles){
            if(right < i) right = i;
        }
        int left = 1;
        while(left < right){
            int mid = left + (right-left)/2;
            int time = TimeTaken(piles , mid);
            if(time > h){
                left = mid + 1;
            }else{
                right = mid;
            }
        }
        return left;
    }
    private static int TimeTaken(int[] piles, int speed){
        int ans = 0;
        for(int ban : piles){
            ans += ban/speed;
            if(ban%speed != 0){
                ans++;
            }
        }
        return ans;
    }
}
