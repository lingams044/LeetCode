class Solution {
    public String removeDuplicates(String s) {
        String ans="";
        int l=-1;
        for(int i=0;i<s.length();i++){
            if(l==-1 || ans.charAt(l)!=s.charAt(i)){
                ans+=s.charAt(i);
                l++;
            }
            else{
                StringBuilder str = new StringBuilder(ans);
                str.deleteCharAt(l);
                ans=str.toString();
                l--;
            }
        }
        return ans.toString();
        
    }
}