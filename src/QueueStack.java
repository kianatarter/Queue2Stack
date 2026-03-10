import java.util.Stack;

public class QueueStack {
    private static Stack<String> stack1 = new Stack<>();
    private static Stack<String> stack2 = new Stack<>();

    private static void Enqueue (String s){
        // move all elements from stack 1 to stack 2
        while (!stack1.isEmpty()){
            stack2.push(stack1.pop());
        }
        // add an element to the top of stack 2
        stack1.push(s);

        // move all elements from stack 2 to stack 1 to be in correct order
        while (!stack2.isEmpty()){
            stack1.push(stack2.pop());
        }
    }

    private static String Dequeue (){
        // delete the first element of the stack
        return stack1.pop();
    }


    public static void main(String[] args) {
        Enqueue("a");
        Enqueue("b");
        Enqueue("c");

        System.out.println("Before Enqueue: ");
        System.out.println(stack1 + "\n");

        Enqueue("d");
        System.out.println("After Enqueuing 'd': ");
        System.out.println(stack1 + "\n");

        System.out.println("After Dequeuing 'a': ");
        Dequeue();
        System.out.println(stack1 + "\n");
    }
}
