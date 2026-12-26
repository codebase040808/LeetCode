class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> arr=new ArrayList<>();
        int[] count=new int[101];
        for(int i=0;i<bulbs.size();i++)
        {
            count[bulbs.get(i)]++;
        }
        for(int i=0;i<count.length;i++)
        {
            if(count[i]%2==1)
            {
                arr.add(i);
            }
        }
        return arr;
    }
}