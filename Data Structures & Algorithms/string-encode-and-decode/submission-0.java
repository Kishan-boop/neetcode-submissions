
class Solution {
    public String encode(List<String> strs) {
        StringBuilder encoded = new StringBuilder();
        
        for (String s : strs) {
            encoded.append(s.length()).append(":").append(s);
        }
        
        return encoded.toString();
    }
    public List<String> decode(String str) {
        List<String> decoded = new ArrayList<>();
        int i = 0;
        while (i < str.length()) {
            int delimiterPos = str.indexOf(':', i);
            int length = Integer.parseInt(str.substring(i, delimiterPos));
            i = delimiterPos + 1;
            String s = str.substring(i, i + length);
            decoded.add(s);
           i += length;
        }
        
        return decoded;
    }
}