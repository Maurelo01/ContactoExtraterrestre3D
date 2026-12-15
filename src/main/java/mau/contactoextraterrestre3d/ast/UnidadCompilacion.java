package mau.contactoextraterrestre3d.ast;

import java.util.List;
import java.util.Objects;
import mau.contactoextraterrestre3d.ast.declaracion.Declaracion;
import mau.contactoextraterrestre3d.ast.sentencia.Bloque;
import mau.contactoextraterrestre3d.base.PosicionCodigo;
import mau.contactoextraterrestre3d.base.TipoLenguaje;

public record UnidadCompilacion(PosicionCodigo posicion, TipoLenguaje lenguaje, String paquete, List<Importacion> importaciones, List<Declaracion> declaraciones, Bloque bloquePrincipal) implements NodoAst
{
    public UnidadCompilacion
    {
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
        Objects.requireNonNull(lenguaje, "El tipo de lenguaje es obligatorio");
        importaciones = importaciones == null ? List.of() : List.copyOf(importaciones);
        declaraciones = declaraciones == null ? List.of() : List.copyOf(declaraciones);
    }

    public boolean tienePaquete()
    {
        return paquete != null && !paquete.isBlank();
    }

    public boolean tieneBloquePrincipal()
    {
        return bloquePrincipal != null;
    }
}