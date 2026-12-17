package mau.contactoextraterrestre3d.semantico.verificacion;

public enum ReglaConversion
{
    ENTERO_A_DECIMAL("Promocion entera a decimal"),
    PRIMITIVO_A_CADENA("Conversion a cadena (+)"),
    SUBCLASE_A_SUPERCLASE("Herencia"),
    NULO_A_REFERENCIA("Nulo a referencia");

    private final String etiqueta;

    ReglaConversion(String etiqueta)
    {
        this.etiqueta = etiqueta;
    }

    public String etiqueta()
    {
        return etiqueta;
    }
}