import java.util.Stack;

public class Main {
    public static void main(String[] args){

        // Pilas
        // stack = LIFO data structure. Last-In First-Out
        // stores objects into a sort of "vertical tower"
        // push() to add to the top
        // pop() to remove from the top

        // uses of stacks?
        // 1. undo/redo features in text editors
        // 2. moving back/forward through browser history
        // 3. backtracking algorithms (maze, file directories)
        // 4. calling functions (call stack)

        Stack<String> stack = new Stack<>();

        stack.push("Sandia");
        stack.push("Naranja");
        stack.push("Coco");
        stack.push("Uva");
        stack.push("Mora");
        stack.push("Fresa");

        System.out.println(stack.empty());
        stack.pop(); // remove top object
        System.out.println(stack);

        String myFavFruit = stack.pop(); //remove and reassign the top object
        System.out.println(myFavFruit);
        System.out.println(stack);

        System.out.println(stack.peek()); //select the top object

        System.out.println(stack.search("Naranja")); // search position

        for(int i = 0; i < 100000000; i++){
            System.out.println("hello"); // this won't work, error out of memory
        }

    }
}
