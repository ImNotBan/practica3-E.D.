package B_NAVEGADOR.WEBPAGE;

public class Tech extends WebPage {
    public Tech(String url){
        super(url);
    }

    @Override
    public void displayContent() {
        System.out.println("Contingut tecnologic de: " + getURL());
    }
}
