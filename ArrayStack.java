package CustomStack;

import java.util.Arrays;

public class ArrayStack<T> implements MyStack<T> {

    private Object[] data;
    private int top;

    public ArrayStack(){
        this(10);
    }
    public ArrayStack(int initialCapacity){
        this.data = new Object[initialCapacity];
    }

    @Override
    public void push(T value) {
        //top vale 0
        this.data[top++]= value;
        //top vale 1
    }

    @Override
    public T pop() {
       if (isEmpy()) {
        System.out.println("No hay elementos de stack");
        return null;
       }
       T value= (T) data[--top];
       data[top]= null;
       return value;
    }

    @Override
    public T peek() {
       if (isEmpy()) {
        System.out.println("La pila esta vacia, no puedes obtener ningun elemento");
        return null;
        
       }
       return(T) data[top];
    }

    @Override
    public boolean isEmpy() {
       return top==0;
    }

    @Override
    public int size() {
        return top;
    }
    @Override
    public void clear() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'clear'");
    }

    public void addCapacity(){
        if (top==data.length) {//Si el arreglo esta lleno, vamos a aunmentar la capacidad
            int newCap=data.length*2;
            //vamos a crear un nuevo arreglo y pasarle los datos que estan actualmente al nuevo
            data= Arrays.copyOf(data, newCap);

        }
    }
    @Override
    public void println() {
        if (isEmpy()) {
            System.out.println("Stack vacío");
            return;
        }
        
        System.out.print("Stack: ");
        for (int i = 0; i < top; i++) {
            System.out.print(data[i]);
            if (i < top - 1) {
                System.out.print(" -> ");
            }
        }
        System.out.println();
    }
}
    
