package mau.contactoextraterrestre3d.analizador.constructor.zetariano;

import mau.contactoextraterrestre3d.analizador.antlr.ZetarianoParser;
import mau.contactoextraterrestre3d.analizador.constructor.UtilidadesAntlr;
import mau.contactoextraterrestre3d.ast.tipo.ModificadorAcceso;
import mau.contactoextraterrestre3d.ast.tipo.TipoPrimitivo;
import mau.contactoextraterrestre3d.ast.tipo.TipoReferencia;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public final class ConstructorTipoZetariano
{
    private final String rutaArchivo;

    public ConstructorTipoZetariano(String rutaArchivo)
    {
        this.rutaArchivo = rutaArchivo;
    }

    public ModificadorAcceso construirAcceso(ZetarianoParser.ModificadorAccesoContext ctx)
    {
        if (ctx == null) return ModificadorAcceso.PAQUETE;
        if (ctx instanceof ZetarianoParser.ModPublicContext) return ModificadorAcceso.PUBLICO;
        if (ctx instanceof ZetarianoParser.ModPrivateContext) return ModificadorAcceso.PRIVADO;
        return ModificadorAcceso.PROTEGIDO;
    }

    public TipoReferencia construirTipoRetorno(ZetarianoParser.TipoRetornoContext ctx)
    {
        if (ctx instanceof ZetarianoParser.TipoVoidContext) return TipoReferencia.vacio(UtilidadesAntlr.posicion(rutaArchivo, ctx));
        ZetarianoParser.TipoRetornoDatoContext datoCtx = (ZetarianoParser.TipoRetornoDatoContext) ctx;
        return construirTipoDato(datoCtx.tipoDato());
    }

    public TipoReferencia construirTipoDato(ZetarianoParser.TipoDatoContext ctx)
    {
        int dimensiones = ctx.CORCHETE_IZQ().size();
        return construirTipoBase(ctx.tipoBase(), dimensiones);
    }

    public TipoReferencia construirTipoBase(ZetarianoParser.TipoBaseContext ctx, int dimensiones)
    {
        PosicionCodigo pos = UtilidadesAntlr.posicion(rutaArchivo, ctx);
        if (ctx instanceof ZetarianoParser.TipoIntContext) return TipoReferencia.primitivo(pos, TipoPrimitivo.ENTERO, dimensiones); 
        if (ctx instanceof ZetarianoParser.TipoDoubleContext) return TipoReferencia.primitivo(pos, TipoPrimitivo.DECIMAL, dimensiones);
        if (ctx instanceof ZetarianoParser.TipoCharContext) return TipoReferencia.primitivo(pos, TipoPrimitivo.CARACTER, dimensiones);
        if (ctx instanceof ZetarianoParser.TipoBooleanContext) return TipoReferencia.primitivo(pos, TipoPrimitivo.BOOLEANO, dimensiones);
        if (ctx instanceof ZetarianoParser.TipoStringContext) return TipoReferencia.primitivo(pos, TipoPrimitivo.CADENA, dimensiones);
        return TipoReferencia.usuario(pos, ctx.getText(), dimensiones);
    }
}