import java.util.*;

public class Anagram_{

    public static boolean isAnagram(String s, String t){
        if(s.length() != t.length()){
            return false;
        }

        HashMap<Character, Integer> map = new HashMap<>();

        for(char c : s.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }

        for(char c : t.toCharArray()){
            map.put(c,map.getOrDefault(c,0)-1);

            if(map.get(c) < 0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        String t = sc.next();

        boolean result = isAnagram(s,t);

        System.out.println(result);

        sc.close();
    }
}