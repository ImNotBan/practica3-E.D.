package A_MAIN;

import B_NAVEGADOR.Browser;
import B_NAVEGADOR.WEBPAGE.*;

public class MAIN_1 {
    public static void main(String[] args) {

        WebPage home = new Tech("caseta.com");
        Browser navegador = new Browser(home);

        navegador.printStatus();

        navegador.visit(new Tech("github.com"));
        navegador.visit(new News("netflix.com"));
        navegador.visit(new Sport("openai.com"));
        navegador.printStatus();

        navegador.back();
        navegador.printStatus();

        navegador.back();
        navegador.printStatus();

        navegador.forward();
        navegador.printStatus();

        navegador.visit(new Edu("ministeri.com"));
        navegador.printStatus();

        navegador.forward();
        navegador.printStatus();
    }
}
