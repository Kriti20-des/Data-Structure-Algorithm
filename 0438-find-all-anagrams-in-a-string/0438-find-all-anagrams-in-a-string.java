class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        
        ArrayList<Integer> ans = new ArrayList<>();
        int[] sFreq = new int[26];
        int[] pFreq = new int[26];

        int k = p.length();
        int i =0;
        if(s.length() < k){
            return ans;
        }
        for(int x=0; x<k ; x++){
            pFreq[p.charAt(x) - 'a']++;
        }
        for(int j=0; j<s.length() ; j++){
            sFreq[s.charAt(j) - 'a']++;

            if (j - i + 1 == k) {
               if (Arrays.equals(pFreq, sFreq)) {
                    ans.add(i);
                }
                sFreq[s.charAt(i) - 'a']--;
                i++;
            }    
        }
        return ans;
    }
}