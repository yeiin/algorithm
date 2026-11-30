import java.util.*;

class Solution {
    public String[] solution(String[] record) {
        Map<String, String> map = new HashMap<>();
        
        for(String r: record){
            String[] arr = r.split(" ");
            if(arr[0].equals("Enter")||arr[0].equals("Change")){
                map.put(arr[1], arr[2]);
            }
        }
        
        List<String> answerlist = new ArrayList<>();
        for(String r: record){
            String temp="";
            String[] arr = r.split(" ");            
            if(arr[0].equals("Enter")){
                temp = map.get(arr[1])+"님이 들어왔습니다.";
            }else if(arr[0].equals("Leave")){
                temp = map.get(arr[1])+"님이 나갔습니다.";
            }else{
                continue;
            }
            
            answerlist.add(temp); 
        }
        
        String[] answer = new String[answerlist.size()];
        
        for(int i=0; i<answerlist.size(); i++){
            answer[i] = answerlist.get(i);
        }
        
        
        return answer;
    }
}