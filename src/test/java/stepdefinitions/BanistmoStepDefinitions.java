package stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import questions.ElPdfDescargadoEsCorrecto;
import tasks.DescargarPdfPersonaJuridica;
import tasks.IrAFatcaCrs;
import tasks.NavegarAFinanzasPersonales;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.is;

public class BanistmoStepDefinitions {

    @Before
    public void prepararEscenario() {
        OnStage.setTheStage(new OnlineCast());
        OnStage.theActorCalled("Analista");
    }

    @Dado("que el usuario ingresa a la página de Banistmo Personas")
    public void queElUsuarioIngresaALaPaginaDeBanistmoPersonas() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                NavegarAFinanzasPersonales.eIrAAprenderEsFacil()
        );
    }

    @Cuando("navega hasta la sección de Autocertificación fiscal FATCA y CRS")
    public void navegaHastaLaSeccionDeAutocertificacionFiscalFatcaYCrs() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                IrAFatcaCrs.desdeLegales()
        );
    }

    @Y("selecciona el documento PDF {string}")
    public void seleccionaElDocumentoPdf(String nombrePdf) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                DescargarPdfPersonaJuridica.enFatcaCrs()
        );
    }

    @Entonces("debe validar que el documento PDF descargado es el correcto")
    public void debeValidarQueElDocumentoPdfDescargadoEsElCorrecto() {
        OnStage.theActorInTheSpotlight().should(
                seeThat(ElPdfDescargadoEsCorrecto.enCarpetaDescargas(), is(true))
        );
    }
}