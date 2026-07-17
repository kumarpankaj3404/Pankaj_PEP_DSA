public class Subs {
    public static void main(String[] args) {
        int[] subs = {1,2,5,7,8,10,13,14,28,32,35,36};
        int sum = 0;
        int l = 0,r=0;
        int k = 4;
        while(r < subs.length ){
            while(subs[r] - subs[l] > k){
                sum =  sum - subs[l];
                l++;
            }
            sum = sum + subs[r];
            r++;
        }
        System.out.println(sum);
    }
}
