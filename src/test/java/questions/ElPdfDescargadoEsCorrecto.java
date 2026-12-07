package questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Comparator;

public class ElPdfDescargadoEsCorrecto implements Question<Boolean> {

    public static ElPdfDescargadoEsCorrecto enCarpetaDescargas() {
        return new ElPdfDescargadoEsCorrecto();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        Path downloadsDir = Paths.get(System.getProperty("user.home"), "Downloads");
        File carpeta = downloadsDir.toFile();

        File pdfReciente = null;
        for (int intento = 0; intento < 15; intento++) {
            File[] archivosPdf = carpeta.listFiles((dir, name) ->
                    name.toLowerCase().endsWith(".pdf") && !name.toLowerCase().endsWith(".crdownload"));

            if (archivosPdf != null && archivosPdf.length > 0) {
                pdfReciente = Arrays.stream(archivosPdf)
                        .max(Comparator.comparingLong(File::lastModified))
                        .orElse(null);

                if (pdfReciente != null && pdfReciente.lastModified() >= System.currentTimeMillis() - 30000) {
                    break;
                }
            }
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        if (pdfReciente == null || !pdfReciente.exists()) {
            return false;
        }

        try (PDDocument documento = Loader.loadPDF(pdfReciente)) {
            PDFTextStripper stripper = new PDFTextStripper();
            String texto = stripper.getText(documento).toUpperCase();

            boolean tienePersonaJuridica = texto.contains("PERSONA JUR") && texto.contains("DICA");
            boolean tieneFatca = texto.contains("FATCA");
            boolean tieneAutocertificacion = texto.contains("AUTOCERTIFICACI");

            return tienePersonaJuridica && tieneFatca && tieneAutocertificacion;
        } catch (Exception e) {
            return false;
        }
    }
}