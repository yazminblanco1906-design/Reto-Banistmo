package tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.JavaScriptClick;
import net.serenitybdd.screenplay.waits.WaitUntil;
import ui.BanistmoPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;

public class IrAFatcaCrs implements Task {

    public static IrAFatcaCrs desdeLegales() {
        return instrumented(IrAFatcaCrs.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                CerrarBannerYScroll.enLaPagina(),
                WaitUntil.the(BanistmoPage.DESCUBRE_MAS_LEGALES, isPresent()).forNoMoreThan(15).seconds(),
                JavaScriptClick.on(BanistmoPage.DESCUBRE_MAS_LEGALES),
                CerrarBannerYScroll.enLaPagina(),
                WaitUntil.the(BanistmoPage.ACCESO_FATCA_CRS, isPresent()).forNoMoreThan(15).seconds(),
                JavaScriptClick.on(BanistmoPage.ACCESO_FATCA_CRS)
        );
    }
}
