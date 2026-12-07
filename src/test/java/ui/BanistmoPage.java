package ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class BanistmoPage {

    public static final Target BOTON_ENTENDIDO_BANNER = Target.the("botón Entendido del aviso de privacidad")
            .located(By.xpath("//button[contains(translate(normalize-space(.), 'áéíóú', 'aeiou'), 'entendido')] | //a[contains(translate(normalize-space(.), 'áéíóú', 'aeiou'), 'entendido')] | //*[@role='button' and contains(translate(normalize-space(.), 'áéíóú', 'aeiou'), 'entendido')]"));

    public static final Target BOTON_CERRAR_BANNER = Target.the("botón X para cerrar el aviso de privacidad")
            .located(By.xpath("//*[contains(translate(normalize-space(.), 'áéíóú', 'aeiou'), 'aviso de privacidad')]/ancestor::*[self::div or self::section][1]//button[normalize-space()='×' or normalize-space()='x' or normalize-space()='X' or contains(@aria-label,'close') or contains(@aria-label,'cerrar')]"));

    public static final Target ENLACE_APRENDER_ES_FACIL = Target.the("enlace Aprender es fácil en footer")
            .located(By.xpath("//footer//*[contains(translate(normalize-space(.), 'ÁÉÍÓÚáéíóú', 'AEIOUaeiou'), 'Aprender es facil')] | //*[contains(translate(normalize-space(.), 'ÁÉÍÓÚáéíóú', 'AEIOUaeiou'), 'Aprender es facil')]/ancestor-or-self::a[1] | //*[contains(translate(normalize-space(.), 'ÁÉÍÓÚáéíóú', 'AEIOUaeiou'), 'Aprender es facil')]"));

    public static final Target DESCUBRE_MAS_LEGALES = Target.the("botón o enlace de Legales")
            .located(By.xpath("//a[contains(translate(@href,'ÁÉÍÓÚáéíóú','AEIOUaeiou'),'legal')] | //*[contains(translate(normalize-space(.), 'ÁÉÍÓÚáéíóú', 'AEIOUaeiou'), 'Legales')]/following::a[1] | //*[contains(translate(normalize-space(.), 'ÁÉÍÓÚáéíóú', 'AEIOUaeiou'), 'Legales')]/ancestor::*[self::div or self::section or self::article][1]//a"));

    public static final Target ACCESO_FATCA_CRS = Target.the("acceso a FATCA & CRS")
            .located(By.xpath("//a[contains(translate(@href,'ÁÉÍÓÚáéíóú','AEIOUaeiou'),'fatca') or contains(translate(@href,'ÁÉÍÓÚáéíóú','AEIOUaeiou'),'crs')] | //*[contains(translate(normalize-space(.), 'ÁÉÍÓÚáéíóú', 'AEIOUaeiou'), 'FATCA') and contains(translate(normalize-space(.), 'ÁÉÍÓÚáéíóú', 'AEIOUaeiou'), 'CRS')]"));

    public static final Target PDF_PERSONA_JURIDICA = Target.the("PDF Persona Jurídica FATCA y CRS")
            .located(By.xpath("//a[contains(@href,'.pdf') and (contains(translate(@href,'ÁÉÍÓÚáéíóú','AEIOUaeiou'),'fatca') or contains(translate(@href,'ÁÉÍÓÚáéíóú','AEIOUaeiou'),'crs') or contains(translate(@href,'ÁÉÍÓÚáéíóú','AEIOUaeiou'),'juridic') or contains(translate(@href,'ÁÉÍÓÚáéíóú','AEIOUaeiou'),'autocert'))]"));
}