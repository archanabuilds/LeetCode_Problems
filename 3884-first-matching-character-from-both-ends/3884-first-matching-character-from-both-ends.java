class Solution {
    public int firstMatchingIndex(String s) {
        char[] ch = s.toCharArray();
       int l = s.length();
        for(int i = 0; i < l ; i++)
        {
            if(ch[i] == ch[l-i-1])
            {
                return i;
            }
        }
        return -1;
    }
}