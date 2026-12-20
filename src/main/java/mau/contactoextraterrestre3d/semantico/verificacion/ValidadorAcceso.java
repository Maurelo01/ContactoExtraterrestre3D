package mau.contactoextraterrestre3d.semantico.verificacion;

import java.util.Objects;
import mau.contactoextraterrestre3d.ast.tipo.ModificadorAcceso;
import mau.contactoextraterrestre3d.semantico.tabla.EntradaTipo;
import mau.contactoextraterrestre3d.semantico.tabla.ResultadoTablaSimbolos;
import mau.contactoextraterrestre3d.semantico.tabla.Simbolo;

public final class ValidadorAcceso
{
    private final ResultadoTablaSimbolos tablas;

    public ValidadorAcceso(ResultadoTablaSimbolos tablas)
    {
        this.tablas = Objects.requireNonNull(tablas, "El resultado de tablas es obligatorio");
    }

    public ResultadoAcceso evaluarAccesoClase(EntradaTipo tipoClase, ModificadorAcceso accesoClase, String paqueteDesde)
    {
        Objects.requireNonNull(tipoClase, "El tipo de clase es obligatorio");
        ModificadorAcceso acceso = accesoClase == null ? ModificadorAcceso.PAQUETE : accesoClase;

        if (acceso == ModificadorAcceso.PUBLICO) return ResultadoAcceso.ok();
        String paqueteClase = tablas.paqueteDeTipo(tipoClase);
        if (acceso == ModificadorAcceso.PAQUETE && mismoPaquete(paqueteDesde, paqueteClase)) return ResultadoAcceso.ok();
        return ResultadoAcceso.denegado("La clase '" + tipoClase.nombre() + "' tiene acceso " + acceso + " y no es accesible desde el paquete '" + textoPaquete(paqueteDesde) + "'");
    }

    public ResultadoAcceso evaluarAccesoMiembro(EntradaTipo clasePropietaria, Simbolo miembro, EntradaTipo claseDesde, String paqueteDesde, EntradaTipo tipoReceptor)
    {
        Objects.requireNonNull(clasePropietaria, "La clase propietaria es obligatoria");
        Objects.requireNonNull(miembro, "El simbolo del miembro es obligatorio");

        ModificadorAcceso acceso = miembro.acceso();
        if (acceso == ModificadorAcceso.PUBLICO) return ResultadoAcceso.ok();

        if (acceso == ModificadorAcceso.PRIVADO)
        {
            if (claseDesde != null && claseDesde.id() == clasePropietaria.id()) return ResultadoAcceso.ok();
            return ResultadoAcceso.denegado("Miembro '" + miembro.firmaLegible() + "' de '" + clasePropietaria.nombre() + "' es PRIVADO y no es accesible desde aqui");
        }

        String paquetePropietaria = tablas.paqueteDeTipo(clasePropietaria);
        if (acceso == ModificadorAcceso.PAQUETE)
        {
            if (mismoPaquete(paqueteDesde, paquetePropietaria)) return ResultadoAcceso.ok();
            return ResultadoAcceso.denegado("Miembro '" + miembro.firmaLegible() + "' de '" + clasePropietaria.nombre() + "' tiene acceso PAQUETE y no es accesible desde '" + textoPaquete(paqueteDesde) + "'");
        }

        if (mismoPaquete(paqueteDesde, paquetePropietaria)) return ResultadoAcceso.ok();
        if (claseDesde != null && esSubclaseOMisma(claseDesde, clasePropietaria))
        {
            if (tipoReceptor == null || esSubclaseOMisma(tipoReceptor, claseDesde)) return ResultadoAcceso.ok();
            return ResultadoAcceso.denegado("Miembro PROTEGIDO '" + miembro.firmaLegible() + "' de '" + clasePropietaria.nombre() + "' no es accesible a traves de una referencia de tipo '" + tipoReceptor.nombre() + "'");
        }

        return ResultadoAcceso.denegado("Miembro '" + miembro.firmaLegible() + "' de '" + clasePropietaria.nombre() + "' es PROTEGIDO y no es accesible desde aqui");
    }

    public boolean esSobrescribibleDesde(EntradaTipo clasePadre, Simbolo metodoPadre, EntradaTipo claseHija)
    {
        Objects.requireNonNull(clasePadre, "La clase padre es obligatoria");
        Objects.requireNonNull(metodoPadre, "El metodo padre es obligatorio");
        Objects.requireNonNull(claseHija, "La clase hija es obligatoria");

        return switch (metodoPadre.acceso())
        {
            case PUBLICO, PROTEGIDO -> true;
            case PAQUETE -> mismoPaquete(tablas.paqueteDeTipo(claseHija), tablas.paqueteDeTipo(clasePadre));
            case PRIVADO -> false;
        };
    }

    public boolean esMasRestrictivo(ModificadorAcceso accesoHijo, ModificadorAcceso accesoPadre)
    {
        return nivelVisibilidad(accesoHijo) < nivelVisibilidad(accesoPadre);
    }

    public boolean mismoPaquete(String paqueteA, String paqueteB)
    {
        String a = paqueteA == null ? "" : paqueteA.trim();
        String b = paqueteB == null ? "" : paqueteB.trim();
        return a.equals(b);
    }

    private boolean esSubclaseOMisma(EntradaTipo candidata, EntradaTipo base)
    {
        return candidata.id() == base.id() || candidata.heredaDe(base);
    }

    private int nivelVisibilidad(ModificadorAcceso acceso)
    {
        if (acceso == null) return 1;
        return switch (acceso)
        {
            case PRIVADO -> 0;
            case PAQUETE -> 1;
            case PROTEGIDO -> 2;
            case PUBLICO -> 3;
        };
    }

    private String textoPaquete(String paquete)
    {
        return (paquete == null || paquete.isBlank()) ? "(raiz)" : paquete;
    }
}