package B_NAVEGADOR;

import B_NAVEGADOR.WEBPAGE.*;

public class Browser {

    // dues piles per a poder navegar
    private final Stack<WebPage> backStack = new Stack<>();
    private final Stack<WebPage> forwardStack = new Stack<>();

    private WebPage currentPage;

    public Browser(WebPage casa) {
        if(casa == null) throw new IllegalArgumentException("Casa buida");
        this.currentPage = casa;
    }

    public void visit(WebPage page){
        if(page == null){
            return;
        }
        backStack.push(currentPage);
        currentPage = page;
        forwardStack.clear();
    }

    public void back() {
        if (backStack.isEmpty()){
            return;
        }
        forwardStack.push(currentPage);
        currentPage = backStack.pop();
    }

    public void forward() {
        if (forwardStack.isEmpty()) return;
        backStack.push(currentPage);
        currentPage = forwardStack.pop();
    }

    public WebPage getCurrentPage() {
        return currentPage;
    }

    public void printStatus() {
        System.out.println("ESTAT NAVEGADOR");
        System.out.println("Pàgina actual: " + currentPage);

        if (backStack.isEmpty()) {
            System.out.println("No hi ha pàgines per anar enrere.");
        } else {
            System.out.println("Back: " + backStack);
        }

        if (forwardStack.isEmpty()) {
            System.out.println("No hi ha pàgines per anar endavant.");
        } else {
            System.out.println("Forward: " + forwardStack);
        }

        System.out.println("============================");
    }


}
