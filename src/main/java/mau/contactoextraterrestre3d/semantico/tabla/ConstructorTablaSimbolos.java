package mau.contactoextraterrestre3d.semantico.tabla;

import java.util.List;
import java.util.Objects;
import mau.contactoextraterrestre3d.ast.UnidadCompilacion;
import mau.contactoextraterrestre3d.base.AlertadorError;

public final class ConstructorTablaSimbolos
{
    private final ModeloMemoria modeloMemoria;
    
    public ConstructorTablaSimbolos()
    {
        this(new ModeloMemoriaEstandar());
    }

    public ConstructorTablaSimbolos(ModeloMemoria modeloMemoria)
    {
        this.modeloMemoria = Objects.requireNonNull(modeloMemoria, "El modelo de memoria es obligatorio");
    }

    public ResultadoTablaSimbolos construir(UnidadCompilacion unidad, AlertadorError alertador)
    {
        Objects.requireNonNull(unidad, "La unidad de compilacion es obligatoria");
        return construir(List.of(unidad), alertador);
    }

    public ResultadoTablaSimbolos construir(List<UnidadCompilacion> unidades, AlertadorError alertador)
    {
        Objects.requireNonNull(unidades, "La lista de unidades de compilacion es obligatoria");
        Objects.requireNonNull(alertador, "El alertador de errores es obligatorio");
        ContextoConstruccionTabla ctx = new ContextoConstruccionTabla(modeloMemoria, alertador);
        new RecolectorTiposYHerencia(ctx).ejecutar(unidades);
        new RecolectorFirmas(ctx).ejecutar(unidades);
        new RecolectorBloques(ctx).ejecutar();
        return ctx.construirResultado();
    }
}