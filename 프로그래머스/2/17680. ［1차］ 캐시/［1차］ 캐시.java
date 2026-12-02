import java.util.*;

class Solution {
    public int solution(int cacheSize, String[] cities) {
        int answer = 0;
        int index = 1;
        
        TreeMap<String, Integer> map = new TreeMap<>();
        
        Queue<String> cache = new LinkedList<>();

        for (String c : cities) {
            c = c.toLowerCase(); 

            if (cache.remove(c)) {
                answer += 1;
            } else {
                answer += 5;
            }
            cache.add(c); 

            if (cache.size() > cacheSize) cache.poll(); 
        }

        return answer;
    }
}