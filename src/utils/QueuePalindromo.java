package utils;
import java.util.Stack;

public class QueuePalindromo {
    public boolean isPalindromo(String text){
        Stack<Character> nuevo = new Stack<>();

        for(int i = 0; i < text.length(); i++){
            nuevo.push(text.charAt(i));
        }
        for(int i = 0; i < text.length(); i++){
            if(text.charAt(i) != nuevo.pop()){ // charAt es para agarrar una posicion en especifico
                return false;
            }
        }
        return true;

    }
}
