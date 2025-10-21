package CustomStack;

//Contrato-->Para implementar los metodos que estan en la interfaz
public interface MyStack<T> {

    public void push (T value);
    T pop();
    T peek();
    boolean isEmpy();
    int size();
    void clear();
    void println();

}
