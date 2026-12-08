package mau.contactoextraterrestre3d.base;

import java.util.Optional;

public final class PruebaBase
{
    public static void main(String[] args)
    {
        probarDeteccionLenguaje();
        probarReportadorErrores();
        System.out.println("Todo bien");
    }

    private static void probarDeteccionLenguaje()
    {
        VerificadorPrueba.iguales(Optional.of(TipoLenguaje.Y), TipoLenguaje.desdeNombreArchivo("prueba.y"), "Debio detectar lenguaje Y?");
        VerificadorPrueba.iguales(Optional.of(TipoLenguaje.ZETARIANO), TipoLenguaje.desdeNombreArchivo("prueba.z"), "Debio detectar lenguaje Zetariano");
        VerificadorPrueba.iguales(Optional.of(TipoLenguaje.PIG_LATIN), TipoLenguaje.desdeNombreArchivo("prueba.pig"), "Debio detectar lenguaje Pig Latin");
        VerificadorPrueba.verdadero(TipoLenguaje.desdeNombreArchivo("Notas.txt").isEmpty(), "No debe reconocer extension .txt");
    }

    private static void probarReportadorErrores()
    {
        AlertadorError reportador = new AlertadorErrorMemoria();
        VerificadorPrueba.falso(reportador.tieneErrores(), "La alerta debio iniciar vacia");
        reportador.reportar(TipoError.LEXICO, "Simbolo no reconocido", new PosicionCodigo("Main.pig", 4, 12));
        VerificadorPrueba.verdadero(reportador.tieneErrores(), "Debio registrar un error");
        VerificadorPrueba.iguales(1, reportador.obtenerErrores().size(), "Cantidad de errores incorrecta");
        reportador.limpiar();
        VerificadorPrueba.falso(reportador.tieneErrores(), "Debio limpiar los errores");
    }
}