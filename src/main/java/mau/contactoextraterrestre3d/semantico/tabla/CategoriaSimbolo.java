package mau.contactoextraterrestre3d.semantico.tabla;

public enum CategoriaSimbolo
{
    CLASE("Clase", false, false, false),
    ESTRUCTURA("Estructura", false, false, false),
    FUNCION("Funcion", true, false, false),
    CONSTRUCTOR("Constructor", true, true, false),
    METODO("Metodo", true, true, false),
    ATRIBUTO("Atributo", false, false, true),
    CAMPO("Campo", false, false, true),
    PARAMETRO("Parametro", false, false, true),
    VARIABLE_GLOBAL("Var. Global", false, false, true),
    VARIABLE_LOCAL("Var. Local", false, false, true);

    private final String etiqueta;
    private final boolean invocable;
    private final boolean permiteSobrecarga;
    private final boolean usaDireccion;

    CategoriaSimbolo(String etiqueta, boolean invocable, boolean permiteSobrecarga, boolean usaDireccion)
    {
        this.etiqueta = etiqueta;
        this.invocable = invocable;
        this.permiteSobrecarga = permiteSobrecarga;
        this.usaDireccion = usaDireccion;
    }

    public String etiqueta()
    {
        return etiqueta;
    }

    public boolean esInvocable()
    {
        return invocable;
    }

    public boolean permiteSobrecarga()
    {
        return permiteSobrecarga;
    }

    public boolean usaDireccion()
    {
        return usaDireccion;
    }
}