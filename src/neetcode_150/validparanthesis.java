package neetcode_150;

import java.util.Map;
import java.util.Stack;

public class validparanthesis {
    public boolean isValid(String s) {
        if (!(s.length() % 2 == 0) || s.length() == 0){
            return false;
        }
        Stack<Character> stack = new Stack<>();
        Map<Character, Character> charMap = Map.of(')', '(', ']', '[','}','{');
        for (Character c : s.toCharArray()) {
            if (charMap.keySet().contains(c)) {
                if ( stack.size() > 0 && stack.pop() == charMap.get(c)){
                    continue;
                }
                return false;
            }
            else {
                stack.add(c);
            }
        }
        if (stack.size() > 0) {
            return false;
        }
        return true;
    }
}
