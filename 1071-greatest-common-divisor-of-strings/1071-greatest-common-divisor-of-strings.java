class Solution {
    public String gcdOfStrings(String str1, String str2) {
        
        int min = Math.min(str1.length() , str2.length());
        for(int i = min ; i>= 1 ; i--){
            String candidate = str1.substring(0,i);

            if(isDivisible(str1 , candidate) && isDivisible(str2, candidate)){
                return candidate ;
            }
        }
        return "";
    }

    private boolean isDivisible(String str , String candidate){
        if(str.length() % candidate.length() != 0){
            return false ;
        }
        StringBuilder sb = new StringBuilder();
        while(sb.length() < str.length()){
            sb.append(candidate);
        }
        return sb.toString().equals(str);
    }
}