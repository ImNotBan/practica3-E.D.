package B_NAVEGADOR.WEBPAGE;

public class News extends WebPage {
    public News(String url){
        super(url);
    }

    @Override
    public void displayContent() {
        System.out.println("Contingut de noticies noves de: " + getURL());
    }
}
