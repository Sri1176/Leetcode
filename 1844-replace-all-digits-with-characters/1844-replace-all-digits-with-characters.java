class Solution {
    public String replaceDigits(String s) {
        int n=s.length();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
             char ch=s.charAt(i);
             if(i%2==0)
                sb.append(ch);
            else{
                char x=(char)(s.charAt(i-1)+s.charAt(i)-48);
                sb.append(x);
            }  

        }
        return sb.toString();
    }
}