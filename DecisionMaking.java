// User function Template for Java
class Solution {
    public static String compareNM(int n, int m) {
        if(n < m){
            return "lesser";
        }
        else if(n > m){
            return "greater";
        }
        else{
            return "equal";
        }
    }
}

public class DecisionMaking{
    public static void main(String[] args){
    // int n, m;
    String result = Solution.compareNM(4, 8);
    System.out.println(result);
}
}
