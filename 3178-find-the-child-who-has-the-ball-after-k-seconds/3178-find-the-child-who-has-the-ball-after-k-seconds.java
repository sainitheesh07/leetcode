class Solution {
    public int numberOfChild(int n, int k) {
        n--;
        int complete=k/n;
        int remain=k%n;

        if(complete%2==0) return remain;
        else return n-remain;
    }
}