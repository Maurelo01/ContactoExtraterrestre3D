package mau.contactoextraterrestre3d.semantico.verificacion;

import java.util.List;
import mau.contactoextraterrestre3d.ast.expresion.ExprLiteral;
import mau.contactoextraterrestre3d.ast.expresion.Expresion;
import mau.contactoextraterrestre3d.ast.expresion.TipoLiteral;
import mau.contactoextraterrestre3d.ast.sentencia.*;

final class AnalizadorFlujoRetorno implements VisitanteSentencia<AnalizadorFlujoRetorno.EstadoFlujo>
{
    boolean puedeTerminarNormalmente(Sentencia sentencia)
    {
        if (sentencia == null) return true;
        return sentencia.aceptar(this).terminaNormalmente();
    }

    private EstadoFlujo analizarLista(List<Sentencia> sentencias)
    {
        boolean puedeSeguir = true;
        boolean huboBreak = false;
        for (Sentencia sentencia : sentencias)
        {
            if (!puedeSeguir) break;
            EstadoFlujo estado = sentencia.aceptar(this);
            huboBreak = huboBreak || estado.rompeBloqueActual();
            puedeSeguir = estado.terminaNormalmente();
        }
        return new EstadoFlujo(puedeSeguir, huboBreak);
    }

    @Override
    public EstadoFlujo visitarBloque(Bloque nodo)
    {
        return analizarLista(nodo.sentencias());
    }

    @Override
    public EstadoFlujo visitarRetornar(SentenciaRetornar nodo)
    {
        return new EstadoFlujo(false, false);
    }

    @Override
    public EstadoFlujo visitarRomper(SentenciaRomper nodo)
    {
        return new EstadoFlujo(false, true);
    }

    @Override
    public EstadoFlujo visitarContinuar(SentenciaContinuar nodo)
    {
        return new EstadoFlujo(false, false);
    }

    @Override
    public EstadoFlujo visitarSi(SentenciaSi nodo)
    {
        EstadoFlujo ramaV = nodo.ramaVerdadera().aceptar(this);
        if (!nodo.tieneRamaFalsa()) return new EstadoFlujo(true, ramaV.rompeBloqueActual());
        EstadoFlujo ramaF = nodo.ramaFalsa().aceptar(this);
        return new EstadoFlujo(ramaV.terminaNormalmente() || ramaF.terminaNormalmente(), ramaV.rompeBloqueActual() || ramaF.rompeBloqueActual());
    }

    @Override
    public EstadoFlujo visitarSeleccion(SentenciaSeleccion nodo)
    {
        List<RamaCaso> casos = nodo.casos();
        if (casos.isEmpty()) return new EstadoFlujo(true, false);

        boolean tieneDefault = false;
        boolean algunBreak = false;
        boolean ultimaTerminaNormalmente = true;

        for (int i = 0; i < casos.size(); i++)
        {
            RamaCaso caso = casos.get(i);
            if (caso.esPorDefecto()) tieneDefault = true;

            EstadoFlujo estCaso = analizarLista(caso.sentencias());
            if (estCaso.rompeBloqueActual()) algunBreak = true;
            if (i == casos.size() - 1) ultimaTerminaNormalmente = estCaso.terminaNormalmente();
        }

        boolean terminaNormalmente = !tieneDefault || algunBreak || ultimaTerminaNormalmente;
        return new EstadoFlujo(terminaNormalmente, false);
    }

    @Override
    public EstadoFlujo visitarMientras(SentenciaMientras nodo)
    {
        EstadoFlujo cuerpo = nodo.cuerpo().aceptar(this);
        boolean infinito = esLiteralVerdadero(nodo.condicion());
        return new EstadoFlujo(!infinito || cuerpo.rompeBloqueActual(), false);
    }

    @Override
    public EstadoFlujo visitarHacerMientras(SentenciaHacerMientras nodo)
    {
        EstadoFlujo cuerpo = nodo.cuerpo().aceptar(this);
        boolean infinito = esLiteralVerdadero(nodo.condicion());
        return new EstadoFlujo(!infinito || cuerpo.rompeBloqueActual(), false);
    }

    @Override
    public EstadoFlujo visitarPara(SentenciaPara nodo)
    {
        EstadoFlujo cuerpo = nodo.cuerpo().aceptar(this);
        boolean infinito = nodo.condicion() == null || esLiteralVerdadero(nodo.condicion());
        return new EstadoFlujo(!infinito || cuerpo.rompeBloqueActual(), false);
    }

    @Override
    public EstadoFlujo visitarDeclaracion(SentenciaDeclaracion nodo)
    {
        return EstadoFlujo.NORMAL;
    }

    @Override
    public EstadoFlujo visitarAsignacion(SentenciaAsignacion nodo)
    {
        return EstadoFlujo.NORMAL;
    }

    @Override
    public EstadoFlujo visitarExpresion(SentenciaExpresion nodo)
    {
        return EstadoFlujo.NORMAL;
    }

    @Override
    public EstadoFlujo visitarImprimir(SentenciaImprimir nodo)
    {
        return EstadoFlujo.NORMAL;
    }

    @Override
    public EstadoFlujo visitarLeer(SentenciaLeer nodo)
    {
        return EstadoFlujo.NORMAL;
    }

    @Override
    public EstadoFlujo visitarLlamadaThis(SentenciaLlamadaThis nodo)
    {
        return EstadoFlujo.NORMAL;
    }

    @Override
    public EstadoFlujo visitarVacia(SentenciaVacia nodo)
    {
        return EstadoFlujo.NORMAL;
    }

    private boolean esLiteralVerdadero(Expresion expr)
    {
        return expr instanceof ExprLiteral lit && lit.tipo() == TipoLiteral.BOOLEANO && Boolean.TRUE.equals(lit.valor());
    }

    record EstadoFlujo(boolean terminaNormalmente, boolean rompeBloqueActual)
    {
        static final EstadoFlujo NORMAL = new EstadoFlujo(true, false);
    }
}