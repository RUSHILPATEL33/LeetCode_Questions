class Solution {
    public int maxVowels(String s, int k) {
        int count =0;
        int n = s.length();
        for(int i =0;i<k;i++){
            if(isVowel(s.charAt(i))){
                count++;
            }
        }
        int maxcnt =count;
        for(int i =k;i<n;i++){
            if(isVowel(s.charAt(i))){
                count++;
            }
            if(isVowel(s.charAt(i-k))){
                count--;
            }
            if(count>maxcnt){
                maxcnt = count;
            }
        }
         return maxcnt;
    }
    public boolean isVowel(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }
}