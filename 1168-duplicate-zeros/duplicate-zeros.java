class Solution {
    public void duplicateZeros(int[] arr) {
        int possibleZDupli=0;
        int lastIndex=arr.length-1;
        for(int i=0;i<=lastIndex-possibleZDupli;i++)
        {
            if(arr[i]==0)
            {
                 if(i==lastIndex-possibleZDupli)
                 {
                   arr[lastIndex]=0;
                   lastIndex--;
                   break;
                 }
                possibleZDupli++;
            }
        }
        int newLastIndex=lastIndex-possibleZDupli;
        for(int i=newLastIndex;i>=0;i--)
        {
            if(arr[i]==0)
            {
             arr[i+possibleZDupli]=0;
             possibleZDupli--;
             arr[i+possibleZDupli]=0;
            }
            else
            {
                arr[i+possibleZDupli]=arr[i];
            }
        }
    }
}