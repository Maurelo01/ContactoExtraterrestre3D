package mau.contactoextraterrestre3d.intermedio;

public enum OperadorC3D
{
    SUMA("+"),
    RESTA("-"),
    MULTIPLICACION("*"),
    DIVISION("/"),
    MODULO("%"),

    MENOS_UNARIO("menos"),
    CAST_ENTERO("(int)"),

    COPIA("="),

    ETIQUETA("label"),
    GOTO("goto"),
    IF_IGUAL("if=="),
    IF_DIFERENTE("if!="),
    IF_MENOR("if<"),
    IF_MENOR_IGUAL("if<="),
    IF_MAYOR("if>"),
    IF_MAYOR_IGUAL("if>="),

    LEER_STACK("=[]stack"),
    ESCRIBIR_STACK("[]=stack"),
    LEER_HEAP("=[]heap"),
    ESCRIBIR_HEAP("[]=heap"),

    IMPRIMIR_ENTERO("print_int"),
    IMPRIMIR_DECIMAL("print_dec"),
    IMPRIMIR_CARACTER("print_char"),
    LEER_ENTERO("read_int"),
    LEER_DECIMAL("read_dec"),
    LEER_CARACTER("read_char"),
    LEER_CARACTER_RAW("getchar"),
    
    INICIO_SUBRUTINA("begin_proc"),
    FIN_SUBRUTINA("end_proc"),
    LLAMAR("call"),
    INICIO_TABLA_RETORNOS("ret_tables"),

    COMENTARIO("//"),
    FIN_PROGRAMA("halt");

    private final String simbolo;

    OperadorC3D(String simbolo)
    {
        this.simbolo = simbolo;
    }

    public String simbolo()
    {
        return simbolo;
    }

    public boolean esSaltoCondicional()
    {
        return switch (this)
        {
            case IF_IGUAL, IF_DIFERENTE, IF_MENOR, IF_MENOR_IGUAL, IF_MAYOR, IF_MAYOR_IGUAL -> true;
            default -> false;
        };
    }

    public String operadorRelacionalC()
    {
        return switch (this)
        {
            case IF_IGUAL -> "==";
            case IF_DIFERENTE -> "!=";
            case IF_MENOR -> "<";
            case IF_MENOR_IGUAL -> "<=";
            case IF_MAYOR -> ">";
            case IF_MAYOR_IGUAL -> ">=";
            default -> throw new IllegalStateException("No es operador relacional: " + this);
        };
    }
}