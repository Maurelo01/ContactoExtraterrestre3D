package mau.contactoextraterrestre3d.ast.declaracion;

import java.util.Objects;
import mau.contactoextraterrestre3d.ast.NodoAst;
import mau.contactoextraterrestre3d.ast.tipo.TipoPasoParametro;
import mau.contactoextraterrestre3d.ast.tipo.TipoReferencia;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public record Parametro(PosicionCodigo posicion, String nombre, TipoReferencia tipo, TipoPasoParametro modoPaso) implements NodoAst
{

    public Parametro
    {
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
        Objects.requireNonNull(nombre, "El nombre del parametro es obligatorio");
        Objects.requireNonNull(tipo, "El tipo del parametro es obligatorio");
        modoPaso = modoPaso == null ? TipoPasoParametro.VALOR : modoPaso;
    }
}