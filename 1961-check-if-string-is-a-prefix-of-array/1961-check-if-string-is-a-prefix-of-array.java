class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<words.length;i++){
            String s1=words[i];
            for(int j=0;j<s1.length();j++){
                sb.append(s1.charAt(j));
            }
            if(sb.toString().equals(s))return true;
        }
        return false;
    }
}