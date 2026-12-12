class Solution {
    public int[] nextGreaterElements(int[] nums) {
        Stack<Integer>st=new Stack<>();
        int []arr=new int[nums.length];
        Arrays.fill(arr,-1);
        int n=nums.length;
        for(int i=0;i<nums.length*2;i++){

            while(!st.empty() && nums[st.peek()]<nums[i%n]){
                arr[st.peek()]=nums[i%n];
                st.pop();
            }
            st.push(i%n);
        }
        return arr;
    }
}