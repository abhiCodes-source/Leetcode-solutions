class Solution {
    public boolean checkString(String s) {
        int n=s.length();
        boolean flag=false;
        int idx=0;
        int i=0;
        for(i=0;i<n;i++){
            if(s.charAt(i)=='b'){
                idx=i;
                break;
            }
        }
        if(i==n) return true;
        for(i=idx+1;i<n;i++){
            if(s.charAt(i)=='a'){
                return false;
            }            
        }
        return true;
    }
}