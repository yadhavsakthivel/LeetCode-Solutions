class Solution {
    public boolean isValid(String word) {
        int n=word.length();
        if(n<3)
        {
            return false;
        }
        boolean vow=false;
        boolean cons=false;
        for(int i=0; i<n; i++)
        {
            char ch=word.charAt(i);
            if((ch>='0' && ch<='9') || (ch>='a' && ch<='z') || (ch>='A' && ch<='Z'))
            {
                if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' || ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U')
                {
                    vow=true;
                }
                else if((ch>='a' && ch<='z') || (ch>='A' && ch<='Z'))
                {
                    cons=true;
                }
            }
            else
            {
                return false;
            }
        }
        if(vow==true && cons==true)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}