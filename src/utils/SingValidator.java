package utils;
import java.util.Stack;

public class SingValidator {
    
    public boolean isValid(String s){
        Stack<Character> nuevo = new Stack<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                nuevo.push(c);
            } 
            else if (c == ')' || c == '}' || c == ']') {
                
                if (nuevo.isEmpty()) {
                    return false;
                }
                
                char top = nuevo.pop(); 
                
                if (c == ')' && top != '(') {
                    return false;
                }
                if (c == '}' && top != '{') {
                    return false;
                }
                if (c == ']' && top != '[') {
                    return false;
                }
            } 
        }
        
        return nuevo.isEmpty();
    }
}
    

