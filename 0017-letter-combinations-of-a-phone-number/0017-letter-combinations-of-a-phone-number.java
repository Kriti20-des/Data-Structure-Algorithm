class Solution {
    public List<String> letterCombinations(String digits) {
        
        List<String> result = new ArrayList<>();
        if(digits.length() == 0){
            return result;
        }
        String[] map = { " " , " ","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        backtrack(0,digits , "" , map , result);
        return result;
    }
    private void backtrack(int index , String digits , String current, String[] map , List<String> result){
        if(index == digits.length()){
            result.add(current);
            return;
        }
        String letters = map[digits.charAt(index) - '0'];
        for(int i =0 ; i<letters.length() ; i++){
            backtrack(index+1 , digits , current + letters.charAt(i) , map , result);
        }
    }
}