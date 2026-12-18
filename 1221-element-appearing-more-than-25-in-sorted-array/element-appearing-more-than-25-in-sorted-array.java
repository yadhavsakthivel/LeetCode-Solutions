class Solution {
    public int findSpecialInteger(int[] arr) {
        int n=arr.length;
        int ans=0;
        int max=0;
        for(int i=0; i<n; i++)
        {
            int count=0;
            for(int j=0; j<n; j++)
            {
                if(arr[i]==arr[j])
                {
                    count++;
                }
            }
            if(count>max)
            {
                max=count;
                ans=arr[i];
            }
        }
        if(ans>25/100*n)
        {
            return ans;
        }
        else
        {
            return -1;
        }
    }
}









/*
class Solution {
    public int findSpecialInteger(int[] arr) {
        int n=arr.length;

        for(int i=0; i<n; i++)
        {
            int count=1;

            for(int j=i+1; j<n; j++)
            {
                if(arr[i]==arr[j])
                {
                    count++;
                }
                else
                {
                    break;
                }
            }

            if(count*4>n)
            {
                return arr[i];
            }
        }

        return -1;
    }
}*/
/*
int n=arr.length;
        int count=0;
        for(int i=1; i<n; i++)
        {
            if(arr[i]==arr[i-1])
            {
                count++;
            }
            else
            {
                count=0;
            }
            if(count>n/4.0)
            {
                return arr[i];
            }
        }
        return arr[0];
*/