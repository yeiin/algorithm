import java.util.*;

class Solution {

    char invalid = '*';

    public char check(char c) {
        if ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z')) return Character.toUpperCase(c);
        return invalid;
    }

    // 문자열을 두 글자씩 끊어서 영문자 쌍만 리스트로 만듦
    public List<String> makePairs(String str) {
        List<String> list = new ArrayList<>();
        char[] arr = str.toCharArray();

        for (int i = 0; i < arr.length - 1; i++) {
            char first = check(arr[i]);
            char second = check(arr[i + 1]);
            if (first == invalid || second == invalid) continue;

            list.add("" + first + second);
        }
        return list;
    }

    public int solution(String str1, String str2) {
        List<String> list1 = makePairs(str1);
        List<String> list2 = makePairs(str2);

        List<String> inter = new ArrayList<>();
        List<String> union = new ArrayList<>();

        for (String s : list1) {
            if (list2.remove(s)) {
                inter.add(s);
            }
            union.add(s);
        }
        union.addAll(list2);   // 짝 못 찾고 남은 것들

        if (union.isEmpty()) return 65536;
        return inter.size() * 65536 / union.size();
    }
}