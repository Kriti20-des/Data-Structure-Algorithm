class Solution {
    public int minimumRecolors(String blocks, int k) {
        
        int i =0 ;
        int whiteCount = 0;
        int minRecolors = Integer.MAX_VALUE;

        for(int j=0; j<blocks.length() ; j++){
            if(blocks.charAt(j) == 'W'){
                whiteCount++;
            }
            if(j-i+1 == k){
                minRecolors = Math.min(minRecolors , whiteCount);
                if(blocks.charAt(i) == 'W'){
                    whiteCount--;
                }
                i++;
            }
        }
        return minRecolors;
    }
}