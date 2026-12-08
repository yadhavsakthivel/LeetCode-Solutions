class Solution {
    public char repeatedCharacter(String s) {
        HashMap<Character, Integer>map=new HashMap<>();
        int n=s.length();
        for(int i=0; i<n; i++)
        {
            char ch=s.charAt(i);
            if(map.containsKey(ch))
            {
                return ch;
            }
            map.put(ch, 1);
        }
        return ' ';


        /*int n=s.length();
        for(int i=1; i<n; i++)
        {
            for(int j=0; j<i; j++)
            {
                if(s.charAt(i)==s.charAt(j))
                {
                    return s.charAt(i);
                }
            }
        }
        return ' ';*/
    }
}