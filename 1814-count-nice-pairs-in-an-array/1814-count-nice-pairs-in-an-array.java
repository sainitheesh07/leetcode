class Solution {
    int rev(int n){
        int res=0;
        while(n>0){
            res=(res*10)+(n%10);
            n/=10;
        }
        return res;
    }
    public int countNicePairs(int[] nums) {
        HashMap<Integer,Integer> hp=new HashMap<>();
        int[] arr=new int [nums.length];
        for(int i=0;i<nums.length;i++){
            int val=nums[i]-rev(nums[i]);
            hp.put(val,hp.getOrDefault(val,0)+1);
        }
        long count=0;
        for(Integer i:hp.keySet()){
            count+=((long)(hp.get(i)-1)*(long)(hp.get(i)))/2;
            count%=1000000007;
        }
        return (int)count;
    }
}