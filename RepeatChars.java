
public class RepeatChars {
    public static void main(String[] args) {
        String str = "AABABBA";
        int k = 2;
        int ans = findLong(str,k);
        System.out.println(ans);
    }
    private static int findLong(String str,int k){
        int[] count = new int[26];
        int ans = 0;
        int max = 0;
        int l = 0;
        int r = 0;
        while( r < str.length() ){
            ++count[str.charAt(r) - 'A'];
            max = Math.max(max,count[str.charAt(r) - 'A']);
            while((max + k) < ((r - l) + 1)){
                --count[str.charAt(l) - 'A'];
                ++l;
            }
            ans = Math.max(ans, r-l + 1);
            r++;
        }
        return ans;
    }
}
