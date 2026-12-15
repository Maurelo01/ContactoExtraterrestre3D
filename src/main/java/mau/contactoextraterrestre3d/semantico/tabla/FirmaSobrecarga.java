package mau.contactoextraterrestre3d.semantico.tabla;

import java.util.List;
import java.util.Objects;
import java.util.StringJoiner;

public record FirmaSobrecarga(String nombre, List<EntradaTipo> tiposParametros)
{
    public FirmaSobrecarga
    {
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("El nombre de la firma es obligatorio");
        tiposParametros = tiposParametros == null ? List.of() : List.copyOf(tiposParametros);
        for (EntradaTipo tipo : tiposParametros)
        {
            Objects.requireNonNull(tipo, "Ningun tipo de parametro puede ser nulo");
        }
    }

    public String clave()
    {
        StringJoiner joiner = new StringJoiner(",", nombre + "(", ")");
        for (EntradaTipo tipo : tiposParametros)
        {
            joiner.add(String.valueOf(tipo.id()));
        }
        return joiner.toString();
    }

    public String textoListaParametros()
    {
        StringJoiner joiner = new StringJoiner(", ", "(", ")");
        for (EntradaTipo tipo : tiposParametros)
        {
            joiner.add(tipo.nombre());
        }
        return joiner.toString();
    }

    public String firmaLegible()
    {
        return nombre + textoListaParametros();
    }
}