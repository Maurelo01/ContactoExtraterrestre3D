package mau.contactoextraterrestre3d.intermedio;

import java.util.List;
import java.util.Objects;

public final class EmisorCodigoC implements EmisorCodigo
{
    private static final int TEMPORALES_POR_LINEA = 10;

    @Override
    public String emitir(ProgramaC3D programa)
    {
        Objects.requireNonNull(programa, "El programa C3D es obligatorio");
        StringBuilder sb = new StringBuilder();

        emitirEncabezado(sb, programa);

        sb.append("int main()\n{\n");
        for (Cuadrupla q : programa.cuadruplas())
        {
            emitirInstruccion(sb, q);
        }
        sb.append("}\n");

        return sb.toString();
    }

    private void emitirEncabezado(StringBuilder sb, ProgramaC3D programa)
    {
        sb.append("#include <stdio.h>\n\n");
        sb.append("double ").append(ConvencionMemoriaC3D.NOMBRE_STACK).append('[').append(programa.tamanoStack()).append("];\n");
        sb.append("double ").append(ConvencionMemoriaC3D.NOMBRE_HEAP).append('[').append(programa.tamanoHeap()).append("];\n");
        sb.append("double ").append(ConvencionMemoriaC3D.REGISTRO_P).append(";\n");
        sb.append("double ").append(ConvencionMemoriaC3D.REGISTRO_H).append(";\n");

        if (programa.usaLecturaEntero()) sb.append("int _io_int;\n");
        if (programa.usaLecturaCaracter()) sb.append("char _io_char;\n");

        List<String> temps = programa.temporales();
        if (!temps.isEmpty())
        {
            sb.append("double ");
            for (int i = 0; i < temps.size(); i++)
            {
                if (i > 0) sb.append(i % TEMPORALES_POR_LINEA == 0 ? ",\n       " : ", ");
                sb.append(temps.get(i));
            }
            sb.append(";\n");
        }
        sb.append('\n');
    }

    private void emitirInstruccion(StringBuilder sb, Cuadrupla q)
    {
        if (q.op() == OperadorC3D.COMENTARIO)
        {
            sb.append("        // ").append(q.comentario()).append('\n');
            return;
        }
        if (q.op() == OperadorC3D.ETIQUETA)
        {
            sb.append("    ").append(q.resultado()).append(':');
            agregarComentario(sb, q);
            sb.append('\n');
            return;
        }

        sb.append("        ");
        switch (q.op())
        {
            case SUMA -> sb.append(q.resultado()).append(" = ").append(q.arg1()).append(" + ").append(q.arg2()).append(';');
            case RESTA -> sb.append(q.resultado()).append(" = ").append(q.arg1()).append(" - ").append(q.arg2()).append(';');
            case MULTIPLICACION -> sb.append(q.resultado()).append(" = ").append(q.arg1()).append(" * ").append(q.arg2()).append(';');
            case DIVISION -> sb.append(q.resultado()).append(" = ").append(q.arg1()).append(" / ").append(q.arg2()).append(';');
            case MODULO -> sb.append(q.resultado()).append(" = (int)").append(q.arg1()).append(" % (int)").append(q.arg2()).append(';');
            case MENOS_UNARIO -> sb.append(q.resultado()).append(" = -").append(q.arg1()).append(';');
            case CAST_ENTERO -> sb.append(q.resultado()).append(" = (int)").append(q.arg1()).append(';');
            case COPIA -> sb.append(q.resultado()).append(" = ").append(q.arg1()).append(';');
            case GOTO -> sb.append("goto ").append(q.resultado()).append(';');
            case IF_IGUAL, IF_DIFERENTE, IF_MENOR, IF_MENOR_IGUAL, IF_MAYOR, IF_MAYOR_IGUAL ->
                    sb.append("if (").append(q.arg1()).append(' ').append(q.op().operadorRelacionalC()).append(' ')
                            .append(q.arg2()).append(") goto ").append(q.resultado()).append(';');
            case LEER_STACK -> sb.append(q.resultado()).append(" = ").append(ConvencionMemoriaC3D.NOMBRE_STACK)
                    .append("[(int)").append(q.arg2()).append("];");
            case ESCRIBIR_STACK -> sb.append(ConvencionMemoriaC3D.NOMBRE_STACK)
                    .append("[(int)").append(q.arg2()).append("] = ").append(q.arg1()).append(';');
            case LEER_HEAP -> sb.append(q.resultado()).append(" = ").append(ConvencionMemoriaC3D.NOMBRE_HEAP)
                    .append("[(int)").append(q.arg2()).append("];");
            case ESCRIBIR_HEAP -> sb.append(ConvencionMemoriaC3D.NOMBRE_HEAP)
                    .append("[(int)").append(q.arg2()).append("] = ").append(q.arg1()).append(';');
            case IMPRIMIR_ENTERO -> sb.append("printf(\"%d\", (int)").append(q.arg1()).append(");");
            case IMPRIMIR_DECIMAL -> sb.append("printf(\"%g\", ").append(q.arg1()).append(");");
            case IMPRIMIR_CARACTER -> sb.append("printf(\"%c\", (char)(int)").append(q.arg1()).append(");");
            case LEER_ENTERO -> sb.append("scanf(\"%d\", &_io_int); ").append(q.resultado()).append(" = _io_int;");
            case LEER_DECIMAL -> sb.append("scanf(\"%lf\", &").append(q.resultado()).append(");");
            case LEER_CARACTER -> sb.append("scanf(\" %c\", &_io_char); ").append(q.resultado()).append(" = (int)_io_char;");
            case LEER_CARACTER_RAW -> sb.append(q.resultado()).append(" = getchar();");
            case FIN_PROGRAMA -> sb.append("return 0;");
            case ETIQUETA, COMENTARIO -> { }
        }
        agregarComentario(sb, q);
        sb.append('\n');
    }

    private void agregarComentario(StringBuilder sb, Cuadrupla q)
    {
        if (q.tieneComentario()) sb.append("  // ").append(q.comentario());
    }
}