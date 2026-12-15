class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> hm=new HashMap<>();
        for(int i=0;i<strs.length;i++){
            String s=strs[i];
            char ch[]=s.toCharArray();
            Arrays.sort(ch);
            String str=new String(ch);
            if(hm.containsKey(str)){
                hm.get(str).add(s);
            }
            else{
                List<String> li=new ArrayList<>();
                li.add(s);
                hm.put(str,li);
            }

        }

        List<List<String>> res=new ArrayList<>();
        for(String s:hm.keySet())
        res.add(new ArrayList<>(hm.get(s)));


        return res;
    }
    
}
