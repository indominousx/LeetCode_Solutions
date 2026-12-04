class Solution {
    public int firstMatchingIndex(String s) {
        char[] carr = s.toCharArray();
        // for(int i=0;i<s.length();i++){
        //     if(carr[i]==carr[s.length()-1-i])
        //         return i;
        //     }
        // return -1;
        int l=0;
        int r=s.length()-1;
        while(l<=r){
            if(carr[l]==carr[r]) return l;
            l+=1;
            r-=1;
        }
        return -1;
    }
}