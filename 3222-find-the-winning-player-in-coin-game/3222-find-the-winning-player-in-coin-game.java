class Solution {
    public String winningPlayer(int x, int y) {
        int z=y/4;
        int min=Math.min(x,z);
        if(min==x){
               if(x%2==1)return "Alice";
               else return "Bob";
        }
         else{
            if(z%2==1)return "Alice";
            else return "Bob";
        }
    }
}