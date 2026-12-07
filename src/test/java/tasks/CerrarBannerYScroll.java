package tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class CerrarBannerYScroll implements Task {

    public static CerrarBannerYScroll enLaPagina() {
        return instrumented(CerrarBannerYScroll.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        JavascriptExecutor js = (JavascriptExecutor) driver;

        try {
            Thread.sleep(1200);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Intenta clic en "Entendido" o "x" y hace scroll al final de forma ligera
        js.executeScript(
                "document.querySelectorAll('button, a, span').forEach(el => {" +
                "  const t = (el.innerText || '').trim();" +
                "  if (t === 'Entendido' || t === 'x' || t === '×') { try { el.click(); } catch(e) {} }" +
                "});" +
                "window.scrollTo(0, document.body.scrollHeight);"
        );
    }
}