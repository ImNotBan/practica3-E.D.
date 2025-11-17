package C_CUES;

public class ListCua<E> implements CuaInterface<E> { // Linked List

    // Punter inicial i final per fer FIFO
    private NodeLLista<E> inici; // els elements s'eliminen del principi
    private NodeLLista<E> fi; // els elements s'afegeixen pel final
    private int size = 0;

    private static class NodeLLista<E> { // Crea el node i assigna l'element a dins
        E element;
        NodeLLista<E> next;
        NodeLLista(E element) { this.element = element; } // Constructor
    }

    @Override
    public void inserir(E x) {
        NodeLLista<E> nou =  new NodeLLista<E>(x);
        if (isEmpty()) { // si la cua està buida (encara no ha entrat cap element) (només un cas en teoria)
            fi = nou;
            inici = nou;
        }
        else { // si no ho està (majoria dels casos) linkea l'element actual amb el nou
            fi.next = nou;
            fi = nou;
        }
        size++;
    }

    @Override
    public E treure() {
        if (isEmpty()) return null;
        E valor = inici.element;
        inici = inici.next;
        if (isEmpty()) fi = null;
        size--;
        return valor;
    }

    @Override
    public boolean isEmpty() {
        return inici == null; // si el primer element de la cua és null, retorna true
    }

    @Override
    public int size() { // útil per a saber la mida (mida maxima = 100)
        return size;
    }

    // Opcional: peek()
}
