class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) 
    {
        List<Integer> list=new ArrayList<>();
        int[] freq=new int[101];
        for(int b:bulbs)
            freq[b]++;
        
        for(int i=1;i<=100;i++)
            {
                if(freq[i]%2==1)
                    list.add(i);
            }
        return list;
    }
}