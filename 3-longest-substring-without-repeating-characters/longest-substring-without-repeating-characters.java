class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character,Integer>mp=new HashMap<>();

        int l=0,h=0,n=s.length(),mx=0;
        while(h<n){
            char ch=s.charAt(h);
            mp.put(ch,mp.getOrDefault(ch,0)+1);
            while(mp.get(ch)>1){
                char c=s.charAt(l);
                mp.put(c,mp.get(c)-1);
                if(mp.get(c)==0){
                    mp.remove(c);
                }
                l++;
            }
            mx=Math.max(mx,h-l+1);
            h++;
        }
        return mx;
    }
}