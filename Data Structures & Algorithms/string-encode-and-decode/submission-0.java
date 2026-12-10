class Solution {

    public String encode(List<String> strs) {
        StringBuilder res = new StringBuilder();
        for(String s : strs) {
            res.append(s.length());
            res.append('#');
            res.append(s);
        }
        return res.toString();
    }

    public List<String> decode(String s) {
        List<String> res = new ArrayList<>();
        int i=0; 
        while(i<s.length()) {
            int k = i;
            while(s.charAt(i) != '#') {
                i++;
            }
            int len = Integer.parseInt(s.substring(k, i));
            i++;
            String str = s.substring(i, i+len);
            i+=len;
            res.add(str);
        }
        return res;
    }
}
