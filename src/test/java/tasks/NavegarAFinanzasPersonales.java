package tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.JavaScriptClick;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.waits.WaitUntil;
import ui.BanistmoPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;

public class NavegarAFinanzasPersonales implements Task {

    public static NavegarAFinanzasPersonales eIrAAprenderEsFacil() {
        return instrumented(NavegarAFinanzasPersonales.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Open.url("https://www.banistmo.com/personas"),
                CerrarBannerYScroll.enLaPagina(),
                WaitUntil.the(BanistmoPage.ENLACE_APRENDER_ES_FACIL, isPresent()).forNoMoreThan(15).seconds(),
                JavaScriptClick.on(BanistmoPage.ENLACE_APRENDER_ES_FACIL)
        );
    }
}