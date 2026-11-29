class Solution {
    public boolean wordPattern(String pattern, String s) {
        Map<String, Character> patternMap = new HashMap<>();
        Map<Character, String> sMap = new HashMap<>();

        int i = 0;
        String[] arrStr = s.split(" ");
        if(arrStr.length != pattern.length()) return false;
        for(String str: arrStr) {
            if(!patternMap.containsKey(str)) {
                patternMap.put(str, pattern.charAt(i));
            } else {
                if(!patternMap.get(str).equals(pattern.charAt(i))) return false;
            }
            i++;
        }

        int j = 0;
        for(Character c: pattern.toCharArray()) {
            if(!sMap.containsKey(c)) {
                sMap.put(c, arrStr[j]);
            } else {
                if(!sMap.get(c).equals(arrStr[j])) return false;
            }
            j++;
        }
        return true;

    }
}