package mau.contactoextraterrestre3d.ast.sentencia;

public interface VisitanteSentencia<R>
{
    R visitarBloque(Bloque nodo);
    R visitarDeclaracion(SentenciaDeclaracion nodo);
    R visitarAsignacion(SentenciaAsignacion nodo);
    R visitarExpresion(SentenciaExpresion nodo);
    R visitarSi(SentenciaSi nodo);
    R visitarSeleccion(SentenciaSeleccion nodo);
    R visitarMientras(SentenciaMientras nodo);
    R visitarHacerMientras(SentenciaHacerMientras nodo);
    R visitarPara(SentenciaPara nodo);
    R visitarRetornar(SentenciaRetornar nodo);
    R visitarRomper(SentenciaRomper nodo);
    R visitarContinuar(SentenciaContinuar nodo);
    R visitarImprimir(SentenciaImprimir nodo);
    R visitarLeer(SentenciaLeer nodo);
    R visitarLlamadaThis(SentenciaLlamadaThis nodo);
    R visitarVacia(SentenciaVacia nodo);
}