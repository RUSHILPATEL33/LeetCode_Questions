class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> ans = new ArrayList<>();
        if(s==null || p==null || s.length()<p.length()){
            return ans;
        }

        int[] pFreq = new int[26];
        int[] window = new int[26];

        for (int i = 0; i < p.length(); i++) {
            pFreq[p.charAt(i) - 'a']++;
            window[s.charAt(i) - 'a']++;
        }
        if(matches(pFreq,window)){
            ans.add(0);
        }
        for(int i =p.length();i<s.length();i++){
            window[s.charAt(i)-'a']++;
            window[s.charAt(i-p.length())-'a']--;

            if(matches(pFreq,window)){
                ans.add(i-p.length()+1);
            }
        }
        return ans;
    }
    private boolean matches(int[] pFreq,int[] window){
        for(int i =0;i<26;i++){
            if(pFreq[i]!=window[i]){
                return false;
            }
        }
        return true;
    }
}