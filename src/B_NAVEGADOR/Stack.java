package B_NAVEGADOR;

public class Stack <T> implements StackInterface<T>{

    private Node<T> top;

    // el chat m'ha recomanat aquesta variable per tenir mes control sobre les variables de la pila
    private int size;

    private static class Node<T>{
        T data;
        Node<T> next;

        Node(T data){
            this.data = data;
        }
    }

    public void push (T item){
        Node<T> newNode = new Node<>(item);
        newNode.next = top;
        top = newNode;
        size++;
    }

    public T pop() {
        if (isEmpty()) return null;
        T data = top.data;
        top = top.next;
        size--;
        return data;
    }

    // funcio que no es necessaria pero ens ajuda per veure si funciona o no
    public T peek() {
        return (top != null) ? top.data : null;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public void clear() {
        top = null;
        size = 0;
    }

    public int size() {
        return size;
    }

    // aixo es per imprimir les url sense que surti res estrany
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Node<T> n = top;
        while (n != null) {
            sb.append(n.data);          // crida al toString() de cada element (ara WebPage torna la URL)
            if (n.next != null) sb.append(", ");
            n = n.next;
        }
        sb.append("]");
        return sb.toString();
    }
}
