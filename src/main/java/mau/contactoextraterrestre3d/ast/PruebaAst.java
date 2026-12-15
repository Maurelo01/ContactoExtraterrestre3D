package mau.contactoextraterrestre3d.ast;

import java.util.List;
import mau.contactoextraterrestre3d.ast.declaracion.DeclaracionVariable;
import mau.contactoextraterrestre3d.ast.expresion.ExprBinaria;
import mau.contactoextraterrestre3d.ast.expresion.ExprLiteral;
import mau.contactoextraterrestre3d.ast.expresion.TipoLiteral;
import mau.contactoextraterrestre3d.ast.operador.OpeBinario;
import mau.contactoextraterrestre3d.ast.sentencia.Bloque;
import mau.contactoextraterrestre3d.ast.sentencia.SentenciaDeclaracion;
import mau.contactoextraterrestre3d.ast.tipo.ModificadorAcceso;
import mau.contactoextraterrestre3d.ast.tipo.TipoReferencia;
import mau.contactoextraterrestre3d.ast.tipo.TipoPrimitivo;
import mau.contactoextraterrestre3d.base.PosicionCodigo;
import mau.contactoextraterrestre3d.base.TipoLenguaje;
import mau.contactoextraterrestre3d.base.VerificadorPrueba;

public final class PruebaAst {

    public static void main(String[] args) {
        PosicionCodigo pos = new PosicionCodigo("Main.pig", 1, 1);

        ExprBinaria suma = new ExprBinaria(
                pos,
                new ExprLiteral(pos, TipoLiteral.ENTERO, 10),
                OpeBinario.SUMA,
                new ExprLiteral(pos, TipoLiteral.ENTERO, 20)
        );

        DeclaracionVariable decl = new DeclaracionVariable(
                pos,
                ModificadorAcceso.PAQUETE,
                "total",
                TipoReferencia.primitivo(pos, TipoPrimitivo.ENTERO, 0),
                List.of(),
                suma
        );

        Bloque bloque = new Bloque(pos, List.of(new SentenciaDeclaracion(pos, decl)));
        UnidadCompilacion unidad = new UnidadCompilacion(
                pos,
                TipoLenguaje.PIG_LATIN,
                null,
                List.of(new Importacion(pos, List.of("carpeta", "Persona", "z"), false)),
                List.of(),
                bloque
        );

        VerificadorPrueba.iguales("carpeta.Persona.z", unidad.importaciones().getFirst().rutaCompleta(), "Ruta de importacion incorrecta");
        VerificadorPrueba.verdadero(unidad.tieneBloquePrincipal(), "Debio tener bloque principal");
        VerificadorPrueba.verdadero(decl.tieneValorInicial(), "Debio tener valor inicial");
        System.out.println("AST verificado correctamente.");
    }
}