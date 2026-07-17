public class McCarty {
    public static void main(String[] args) {
        int ans = recurse(105);
        System.out.println(ans);
    }
    private static int recurse(int n){
        if(n > 100){
            return n-10;
        }
        return recurse(recurse(n+11));
    }
}
