class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()) return false;
        int arr[]=new int[26];
        for(char ch:s.toCharArray()){
            int ind=ch-'a';
            arr[ind]++;
        }
        for(char ch:t.toCharArray()){
            int ind=ch-'a';
            arr[ind]--;
            
        }
        for(int i=0;i<26;i++){
            if(arr[i]!=0){
                return false;
            }
        }
        
        return true;
    }
}