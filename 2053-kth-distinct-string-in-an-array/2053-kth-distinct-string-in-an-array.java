class Solution {
    public String kthDistinct(String[] arr, int k) {
      HashMap<String,Integer> map= new HashMap<>();
      for(String s: arr){
        map.put(s,map.getOrDefault(s,0)+1);
      }
      int j=0;
      String y="";
      for(String s:arr){
        int n=map.get(s);
        if(n==1)
        j++;
        if(j==k){
        y=s;
        break;
        }
      }
      return y;
}
}