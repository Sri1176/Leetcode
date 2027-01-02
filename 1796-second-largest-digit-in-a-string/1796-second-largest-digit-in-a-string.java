class Solution {
    public int secondHighest(String s) {
        int m1=0;
        int m2=0;
        for(int i=0;i<s.length();i++){
            int x=(int)(s.charAt(i));
            if(x>=97 && x<=122){
                continue;
            }
            else{
            if(x>m1){
                m2=m1;
                m1=x;
            }
            else if (x<m1 && x>m2){
                m2=x;
            }
            }
        }
        if(m2==0)return -1;
        return m2-48;
    }
}