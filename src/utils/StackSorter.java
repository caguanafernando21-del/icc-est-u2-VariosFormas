package utils;
import java.util.Stack;

public class StackSorter {

    public void sortStack(Stack<Integer> stack){

        Stack<Integer> nuevo = new Stack<>();

        while(!stack.isEmpty()){
            int temp = stack.pop();
            while(!nuevo.isEmpty() && nuevo.peek() < temp ){// peek sacar el elemtno que esta hasta arriba
                stack.push(nuevo.pop());
            }   
                nuevo.push(temp);  
        }
        while(!nuevo.isEmpty()){
            stack.push(nuevo.pop());
        }
    }
}