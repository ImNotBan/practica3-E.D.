package B_NAVEGADOR.WEBPAGE;

public abstract class WebPage {
    protected String url;

    public WebPage(String url) {
        this.url = url;
    }

    public String getURL() {
        return url;
    }

    // cada subclasse definirà com mostra el seu contingut
    public abstract void displayContent();

    // per poder imprimir les url al status
    @Override
    public String toString() {
        return url;  // mostrarà la URL quan imprimeixis una pàgina
    }

}
