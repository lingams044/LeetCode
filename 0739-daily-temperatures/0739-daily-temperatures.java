class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n=temperatures.length;
        int[] res = new int[n];
        Stack<Integer> s = new Stack<>();
        s.push(n-1);
        res[n-1]=0;
        for(int i=n-2;i>=0;i--){
            if(!s.isEmpty()){
             int index=s.peek();
            if(temperatures[index]>temperatures[i]){                
            //int index=s.peek();
                res[i]=index-i;
                s.push(i);
            }else{
                while(!s.isEmpty() && temperatures[s.peek()]<=temperatures[i]){ s.pop(); }
                if(!s.isEmpty()){
                int ind = s.peek();
                res[i]=ind-i;
                }
                s.push(i);
            }
            }
        
        }
        return res;
    }
}