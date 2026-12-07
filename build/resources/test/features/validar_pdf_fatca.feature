# language: es
Característica: Validación de documento PDF FATCA y CRS en Banistmo

  Escenario: Descargar y validar el PDF de autocertificación para Persona Jurídica
    Dado que el usuario ingresa a la página de Banistmo Personas
    Cuando navega hasta la sección de Autocertificación fiscal FATCA y CRS
    Y selecciona el documento PDF "PJ-Autocertificación unificado- Fatca y CRS.pdf"
    Entonces debe validar que el documento PDF descargado es el correcto