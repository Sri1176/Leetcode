class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer>l=new ArrayList<Integer>();
        int a[]=new int[101];
        for(int i=0;i<bulbs.size();i++){
            a[bulbs.get(i)]++;
        }
        for(int i=0;i<101;i++){
            if(a[i]%2==1)
            l.add(i);
        }
         return l;
    }
}