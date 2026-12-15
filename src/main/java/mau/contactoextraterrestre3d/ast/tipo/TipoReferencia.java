package mau.contactoextraterrestre3d.ast.tipo;

import java.util.Objects;
import mau.contactoextraterrestre3d.ast.NodoAst;
import mau.contactoextraterrestre3d.base.PosicionCodigo;

public record TipoReferencia(PosicionCodigo posicion, TipoPrimitivo primitivo, String nombreUsuario, int dimensionesArreglo) implements NodoAst
{
    public TipoReferencia
    {
        Objects.requireNonNull(posicion, "La posicion es obligatoria");
        if (dimensionesArreglo < 0) throw new IllegalArgumentException("Las dimensiones no pueden ser negativas");
        boolean tienePrimitivo = primitivo != null;
        boolean tieneUsuario = nombreUsuario != null && !nombreUsuario.isBlank();
        if (tienePrimitivo == tieneUsuario) throw new IllegalArgumentException("Un tipo debe ser primitivo o de usuario, no ambos ni ninguno");
    }

    public static TipoReferencia primitivo(PosicionCodigo posicion, TipoPrimitivo tipo, int dimensiones)
    {
        return new TipoReferencia(posicion, tipo, null, dimensiones);
    }

    public static TipoReferencia usuario(PosicionCodigo posicion, String nombre, int dimensiones)
    {
        return new TipoReferencia(posicion, null, nombre, dimensiones);
    }

    public static TipoReferencia vacio(PosicionCodigo posicion)
    {
        return new TipoReferencia(posicion, TipoPrimitivo.VACIO, null, 0);
    }

    public boolean esPrimitivo()
    {
        return primitivo != null;
    }

    public boolean esUsuario()
    {
        return nombreUsuario != null;
    }

    public boolean esArreglo()
    {
        return dimensionesArreglo > 0;
    }

    public boolean esVacio()
    {
        return primitivo == TipoPrimitivo.VACIO && dimensionesArreglo == 0;
    }

    public String nombreBase()
    {
        return esPrimitivo() ? primitivo.name() : nombreUsuario;
    }
}