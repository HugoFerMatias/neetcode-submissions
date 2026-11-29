class Solution {
    public int maxNumberOfBalloons(String text) {

        Map<Character, Integer> freq = new HashMap<>();
        if(text.length() < 7) return 0;
        String balloon = "balloon";

        for(int i = 0; i < text.length(); i++) {
            freq.put(text.charAt(i), freq.getOrDefault(text.charAt(i), 0) + 1);
        }

        int minBalloons = text.length();
        for(Character c: balloon.toCharArray()) {
            int f = freq.getOrDefault(c, 0);
            if(c == 'o' || c == 'l') {
                f /= 2;
            }
            minBalloons = Math.min(minBalloons, f);
            }
        return minBalloons;
        }
        
    }
