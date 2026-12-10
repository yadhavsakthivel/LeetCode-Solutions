class Solution {
    public int distributeCandies(int[] candyType) {
        HashSet<Integer>sets=new HashSet<>();
        for(int candy: candyType)
        {
            sets.add(candy);
        }

        ArrayList<Integer>ans=new ArrayList<>(sets);
        int count=0;
        for(int i=0; i<ans.size(); i++)
        {
            if(count<candyType.length/2)
            {
                count++;
            }
        }
        return count;
    }
}