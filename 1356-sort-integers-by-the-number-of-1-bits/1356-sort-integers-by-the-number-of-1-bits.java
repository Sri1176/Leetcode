class Solution {
    public int[] sortByBits(int[] arr) {
        int n= arr.length;
        Integer a[]=new Integer[n];
        Arrays.sort(arr);
        HashMap<Integer,Integer>map=new HashMap<>();
        Integer[] boxed = new Integer[n];
        for (int i = 0; i < n; i++) {
            boxed[i] = arr[i];
            map.put(arr[i],i);
        }
        for(int i=0;i<arr.length;i++){
              int num=arr[i];
              int count=0;
              while(num!=0){
                   int res=num%2;
                   if(res==1)
                   count++;
                   num=num/2;
              }
              a[i]=count;
        }
        Arrays.sort(boxed,(b,c)->Integer.compare(a[map.get(b)],a[map.get(c)]));
        for (int i = 0; i < n; i++) {
            arr[i] = boxed[i];
        }

        return arr;
        
        
    }
}