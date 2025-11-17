package B_NAVEGADOR.WEBPAGE;

public class Edu extends WebPage {
    public Edu(String url){
        super(url);
    }

    @Override
    public void displayContent() {
        System.out.println("Contingut educatiu de: " + getURL());
    }
}
