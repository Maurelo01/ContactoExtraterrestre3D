package mau.contactoextraterrestre3d.intermedio;

import java.util.Objects;

public record Cuartetas(OperadorC3D op, String arg1, String arg2, String resultado, String comentario)
{
    public Cuartetas
    {
        Objects.requireNonNull(op, "El operador de la cuadrupla es obligatorio");
        arg1 = arg1 == null ? "" : arg1;
        arg2 = arg2 == null ? "" : arg2;
        resultado = resultado == null ? "" : resultado;
        comentario = comentario == null ? "" : comentario;
    }

    public Cuartetas(OperadorC3D op, String arg1, String arg2, String resultado)
    {
        this(op, arg1, arg2, resultado, "");
    }

    public boolean tieneComentario()
    {
        return !comentario.isBlank();
    }
}