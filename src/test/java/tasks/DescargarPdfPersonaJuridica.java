package tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.JavaScriptClick;
import net.serenitybdd.screenplay.waits.WaitUntil;
import ui.BanistmoPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;

public class DescargarPdfPersonaJuridica implements Task {

    public static DescargarPdfPersonaJuridica enFatcaCrs() {
        return instrumented(DescargarPdfPersonaJuridica.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                CerrarBannerYScroll.enLaPagina(),
                WaitUntil.the(BanistmoPage.PDF_PERSONA_JURIDICA, isPresent()).forNoMoreThan(15).seconds(),
                JavaScriptClick.on(BanistmoPage.PDF_PERSONA_JURIDICA)
        );
        try {
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
