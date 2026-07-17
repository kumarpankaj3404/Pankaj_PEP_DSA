
public class Change {
    public static void main(String[] args) {
        int[] coins = {1,2,5,10,20,50,100};
        int change = 333;
        int changes = minChange(coins , 0 , change,6);
        System.out.println(changes);
    }
    private static int minChange(int[] coins , int total, int change,int n){
        if(change == 0){
            return total;
        }
        if(change / coins[n] > 0){
            total += change / coins[n];
            change = change % coins[n];
        }
        int res = minChange(coins, total, change, n-1);
        return res;
    }
}
