class Solution {
    public List<List<String>> groupAnagrams(String[] str) {
        List<List<String>> ans=new ArrayList<>();
        int n =str.length;
        HashMap<String, List<String>> hash = new HashMap<>();
        for(int i =0;i<n;i++){
            String sig=getSignature(str[i]);
            if(!hash.containsKey(sig)) hash.put(sig,new ArrayList<>());
            hash.get(sig).add(str[i]);
        }
        ans.addAll(hash.values());
        return ans;
    }
    private String getSignature(String s){
        int hash[]=new int[26];
        for(char ch :s.toCharArray()){
            hash[ch-'a']++;
        }

        StringBuilder sb=new StringBuilder();
        for(int i =0;i<26;i++){
            if(hash[i]!=0){
                sb.append((char)(i+'a')).append(hash[i]);
            }
        }
        return sb.toString();
    }
}