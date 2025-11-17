package B_NAVEGADOR.WEBPAGE;

public class Sport extends WebPage {
    public Sport(String url){
        super(url);
    }

    @Override
    public void displayContent() {
        System.out.println("Contingut esportiu de: " + getURL());
    }
}
