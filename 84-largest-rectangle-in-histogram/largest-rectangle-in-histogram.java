class Solution {
    public int[] nsl(int[] nums) {
        Stack<Integer>st=new Stack<>();
        int []arr=new int[nums.length];
        int n=nums.length;
        Arrays.fill(arr,n);
      
        for(int i=0;i<nums.length;i++){

            while(!st.empty() && nums[st.peek()]>nums[i%n]){
                arr[st.peek()]=i;
                st.pop();
            }
            st.push(i%n);
        }
        return arr;
    }
    public int[] nsr(int[] nums) {
        Stack<Integer>st=new Stack<>();
        int []arr=new int[nums.length];
           int n=nums.length;
        Arrays.fill(arr,-1);
     
        for(int i=nums.length-1;i>=0;i--){

            while(!st.empty() && nums[st.peek()]>nums[i%n]){
                arr[st.peek()]=i;
                st.pop();
            }
            st.push(i%n);
        }
        return arr;
    }
    public int largestRectangleArea(int[] h) {
        int n=h.length;
        int []a=new int [n];
        int b[]=new int [n];
        a=nsl(h);
        b=nsr(h);
        int ans=0;
        for(int i=0;i<n;i++){
            ans=Math.max(ans,(Math.abs(a[i]-b[i])-1)*h[i]);
        }
        return ans;

    }
}