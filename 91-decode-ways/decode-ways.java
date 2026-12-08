class Solution {
    public boolean isValid(String s, int st, int end)
    {
        if(st==s.length()||end==s.length()+1)
            return false;
        int num=Integer.parseInt(s.substring(st,end));
        if(num==0 || num>26)
            return false;
        if(end-st==2 && s.charAt(st)=='0')
            return false;
        return true;
    }

    public int count(String s,int dp[], int pos)
    {
        if(pos==s.length())
            return dp[pos]=1;
        if(pos>s.length())
            return dp[pos]=0;
        int singleDigit=0, doubleDigit=0;

        if(dp[pos]!=-1)
            return dp[pos];

        if(isValid(s,pos,pos+1))
            singleDigit=count(s,dp,pos+1);
        if(isValid(s,pos,pos+2))
            doubleDigit=count(s,dp,pos+2);

        return dp[pos]=singleDigit+doubleDigit;
    }
    public int numDecodings(String s) {
        if(s.charAt(0)=='0')
            return 0;
        int dp[]=new int[s.length()+1];
        Arrays.fill(dp,-1);
        return count(s,dp,0);
    }
}