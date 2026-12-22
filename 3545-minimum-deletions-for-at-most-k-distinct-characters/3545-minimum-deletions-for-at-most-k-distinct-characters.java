class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer>map=new HashMap<>();
        int count=0;
        for(int i=0;i<s.length();i++){
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i),0)+1); 
        }
        int x=map.size();
        Integer a[]=new Integer[x];
        int i=0;
        for(Character ch:map.keySet()){
            a[i]=map.get(ch);
            i++;
        }
        Arrays.sort(a);
         i=0;
        while(x>k && i<a.length){
           count+=a[i];
           i++;
           x--;
        }
        return count;



    }
}