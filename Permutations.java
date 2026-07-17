import java.util.ArrayList;
import java.util.List;

public class Permutations {
    public static void main(String[] args) {
        int[] arr = {1,2,3};

        List<List<Integer>> permutations = findPermutation(arr);
        System.out.println(permutations);
    }
    private static List<List<Integer>> findPermutation(int[] arr){
        List<List<Integer>> result = new ArrayList<>();
        backtrack(arr, result, new ArrayList<>());
        return result;
    }
    private static void backtrack(int[] arr, List<List<Integer>> result, List<Integer> current){
        if(current.size() == arr.length){
            result.add(new ArrayList<>(current));
            return;
        }
        for(int i=0;i<arr.length;i++){
            if(current.contains(arr[i])){
                continue;
            }
            current.add(arr[i]);
            backtrack(arr, result, current);
            current.remove(current.size()-1);
        }
    }
}
