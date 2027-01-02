class Solution {
    public int secondHighest(String s) {
        int[] count=new int[10];
        for(int i=0;i<s.length();i++)
        {
            if((int)s.charAt(i)>=48 && (int)s.charAt(i)<=57)
            {
                count[(int)s.charAt(i)-48]++;
            }
        }
        for(int i=9;i>=0;i--)
        {
            if(count[i]!=0)
            {
                count[i]=0;
                break;
            }
        }
        for(int i=9;i>=0;i--)
        {
            if(count[i]!=0)
            {
                return i;
            }
        }
        return -1;
    }
}