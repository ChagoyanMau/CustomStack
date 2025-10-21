package CustomStack;

public class App {
    public static void main(String[] args) {
        System.out.println("Hello word");
        ArrayStack<Integer> myStack=new ArrayStack<>();
        myStack.push(2);
        myStack.push(3);
        myStack.push(4);
        myStack.push(5);
        
        //imprimir después de agregar elementos
        myStack.println();
        
        //quitar un elemento
        myStack.pop();
        
        //imprimir después de pop
        myStack.println();
        
        //vaciar el stack con clear
        myStack.clear();
        System.out.println("Después de clear:");
        myStack.println();
    }
}