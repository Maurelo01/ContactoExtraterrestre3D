package mau.contactoextraterrestre3d.intermedio.riscv;

import java.util.Objects;
import mau.contactoextraterrestre3d.intermedio.ConvencionMemoriaC3D;
import mau.contactoextraterrestre3d.intermedio.Cuartetas;
import mau.contactoextraterrestre3d.intermedio.OperadorC3D;
import mau.contactoextraterrestre3d.intermedio.RutinasNativasC3D;

public final class TraductorInstruccionRiscV
{
    private final CargadorOperandosRiscV cargador;
    private final PoolConstantesRiscV pool;

    private int contadorSaltosInternos;
    private boolean omitirTablaRetornosC;
    private boolean omitirCuerpoLeerStr;

    public TraductorInstruccionRiscV(CargadorOperandosRiscV cargador, PoolConstantesRiscV pool)
    {
        this.cargador = Objects.requireNonNull(cargador, "El cargador de operandos es obligatorio");
        this.pool = Objects.requireNonNull(pool, "El pool de constantes es obligatorio");
    }

    public void traducir(StringBuilder sb, Cuartetas c)
    {
        OperadorC3D op = c.op();

        if (op == OperadorC3D.INICIO_TABLA_RETORNOS)
        {
            omitirTablaRetornosC = true;
            return;
        }
        if (omitirTablaRetornosC)
        {
            if (op == OperadorC3D.ETIQUETA && ConvencionMemoriaC3D.ETIQUETA_FIN.equals(c.resultado()))
            {
                omitirTablaRetornosC = false;
            }
            else return;
        }

        if (omitirCuerpoLeerStr)
        {
            if (op == OperadorC3D.FIN_SUBRUTINA)
            {
                emitirFinSubrutina(sb, c.resultado());
                omitirCuerpoLeerStr = false;
            }
            return;
        }

        switch (op)
        {
            case COMENTARIO ->
            {
                if (c.tieneComentario()) sb.append("    # ").append(c.comentario()).append('\n');
            }
            case ETIQUETA -> sb.append(c.resultado()).append(":\n");
            case INICIO_SUBRUTINA ->
            {
                emitirInicioSubrutina(sb, c.resultado());
                if (RutinasNativasC3D.RT_LEER_STR.equals(c.resultado()))
                {
                    emitirCuerpoNativoLeerStr(sb);
                    omitirCuerpoLeerStr = true;
                }
            }
            case FIN_SUBRUTINA -> emitirFinSubrutina(sb, c.resultado());
            case LLAMAR -> sb.append("    jal ra, ").append(c.arg1()).append('\n');
            case GOTO -> sb.append("    j ").append(c.resultado()).append('\n');

            case COPIA -> emitirCopia(sb, c);
            case SUMA -> emitirAritmetica(sb, c, "fadd.d", true);
            case RESTA -> emitirAritmetica(sb, c, "fsub.d", false);
            case MULTIPLICACION -> emitirBinariaFloat(sb, c, "fmul.d");
            case DIVISION -> emitirBinariaFloat(sb, c, "fdiv.d");
            case MODULO -> emitirModulo(sb, c);
            case MENOS_UNARIO -> emitirMenosUnario(sb, c);
            case CAST_ENTERO -> emitirCastEntero(sb, c);

            case IF_IGUAL, IF_DIFERENTE, IF_MENOR, IF_MENOR_IGUAL, IF_MAYOR, IF_MAYOR_IGUAL -> emitirSaltoCondicional(sb, c);

            case LEER_STACK -> emitirLeerMemoria(sb, c, ConvencionMemoriaRiscV.REG_BASE_STACK);
            case ESCRIBIR_STACK -> emitirEscribirMemoria(sb, c, ConvencionMemoriaRiscV.REG_BASE_STACK);
            case LEER_HEAP -> emitirLeerMemoria(sb, c, ConvencionMemoriaRiscV.REG_BASE_HEAP);
            case ESCRIBIR_HEAP -> emitirEscribirMemoria(sb, c, ConvencionMemoriaRiscV.REG_BASE_HEAP);

            case IMPRIMIR_ENTERO -> emitirImprimirEntero(sb, c);
            case IMPRIMIR_DECIMAL -> emitirImprimirDecimal(sb, c);
            case IMPRIMIR_CARACTER -> emitirImprimirCaracter(sb, c);

            case LEER_ENTERO -> emitirLeerEntero(sb, c);
            case LEER_DECIMAL -> emitirLeerDecimal(sb, c);
            case LEER_CARACTER, LEER_CARACTER_RAW -> emitirLeerCaracter(sb, c);

            case FIN_PROGRAMA ->
            {
                sb.append("    li a7, ").append(ConvencionMemoriaRiscV.ECALL_EXIT).append('\n');
                sb.append("    ecall\n");
            }
            case INICIO_TABLA_RETORNOS -> { }
        }
    }

    private void emitirInicioSubrutina(StringBuilder sb, String etiqueta)
    {
        sb.append('\n').append(etiqueta).append(":\n");
        sb.append("    addi sp, sp, -").append(ConvencionMemoriaRiscV.MARCO_LLAMADA_BYTES).append('\n');
        sb.append("    sw ra, 12(sp)\n");
        sb.append("    sw fp, 8(sp)\n");
        sb.append("    addi fp, sp, ").append(ConvencionMemoriaRiscV.MARCO_LLAMADA_BYTES).append('\n');
    }

    private void emitirFinSubrutina(StringBuilder sb, String etiquetaFin)
    {
        sb.append(etiquetaFin).append(":\n");
        sb.append("    lw ra, 12(sp)\n");
        sb.append("    lw fp, 8(sp)\n");
        sb.append("    addi sp, sp, ").append(ConvencionMemoriaRiscV.MARCO_LLAMADA_BYTES).append('\n');
        sb.append("    ret\n");
    }

    private void emitirCopia(StringBuilder sb, Cuartetas c)
    {
        String regEnteroDest = registroEnteroSiAplica(c.resultado());
        if (regEnteroDest != null)
        {
            cargador.cargarIndiceEntero(sb, c.arg1(), regEnteroDest, "ft0");
            return;
        }
        cargador.cargarDouble(sb, c.arg1(), "ft0");
        cargador.guardarDouble(sb, c.resultado(), "ft0");
    }

    private void emitirAritmetica(StringBuilder sb, Cuartetas c, String mnemonicoFloat, boolean esSuma)
    {
        String regEnteroDest = registroEnteroSiAplica(c.resultado());
        String regEnteroArg1 = registroEnteroSiAplica(c.arg1());
        Integer imm = CargadorOperandosRiscV.intentarEntero(c.arg2());
        if (regEnteroDest != null && regEnteroArg1 != null && imm != null)
        {
            cargador.emitirSumarInmediatoEntero(sb, regEnteroDest, regEnteroArg1, esSuma ? imm : -imm);
            return;
        }
        emitirBinariaFloat(sb, c, mnemonicoFloat);
    }

    private void emitirBinariaFloat(StringBuilder sb, Cuartetas c, String mnemonico)
    {
        cargador.cargarDouble(sb, c.arg1(), "ft0");
        cargador.cargarDouble(sb, c.arg2(), "ft1");
        sb.append("    ").append(mnemonico).append(" ft2, ft0, ft1\n");
        cargador.guardarDouble(sb, c.resultado(), "ft2");
    }

    private void emitirModulo(StringBuilder sb, Cuartetas c)
    {
        cargador.cargarDouble(sb, c.arg1(), "ft0");
        cargador.cargarDouble(sb, c.arg2(), "ft1");
        sb.append("    fcvt.w.d t0, ft0, rtz\n");
        sb.append("    fcvt.w.d t1, ft1, rtz\n");
        sb.append("    rem t2, t0, t1\n");
        sb.append("    fcvt.d.w ft2, t2\n");
        cargador.guardarDouble(sb, c.resultado(), "ft2");
    }

    private void emitirMenosUnario(StringBuilder sb, Cuartetas c)
    {
        cargador.cargarDouble(sb, c.arg1(), "ft0");
        sb.append("    fneg.d ft1, ft0\n");
        cargador.guardarDouble(sb, c.resultado(), "ft1");
    }

    private void emitirCastEntero(StringBuilder sb, Cuartetas c)
    {
        cargador.cargarDouble(sb, c.arg1(), "ft0");
        sb.append("    fcvt.w.d t0, ft0, rtz\n");
        sb.append("    fcvt.d.w ft0, t0\n");
        cargador.guardarDouble(sb, c.resultado(), "ft0");
    }

    private void emitirSaltoCondicional(StringBuilder sb, Cuartetas c)
    {
        cargador.cargarDouble(sb, c.arg1(), "ft0");
        cargador.cargarDouble(sb, c.arg2(), "ft1");

        boolean saltarSiCero = false;
        switch (c.op())
        {
            case IF_IGUAL -> sb.append("    feq.d t0, ft0, ft1\n");
            case IF_DIFERENTE -> { sb.append("    feq.d t0, ft0, ft1\n"); saltarSiCero = true; }
            case IF_MENOR -> sb.append("    flt.d t0, ft0, ft1\n");
            case IF_MENOR_IGUAL -> sb.append("    fle.d t0, ft0, ft1\n");
            case IF_MAYOR -> sb.append("    flt.d t0, ft1, ft0\n");
            case IF_MAYOR_IGUAL -> sb.append("    fle.d t0, ft1, ft0\n");
            default -> throw new IllegalStateException("No es salto condicional: " + c.op());
        }

        // Trampolin con j para soportar saltos mayores a +-4 KB en programas grandes
        String etiqOmitir = "_rv_br_" + (++contadorSaltosInternos);
        sb.append(saltarSiCero ? "    bnez t0, " : "    beqz t0, ").append(etiqOmitir).append('\n');
        sb.append("    j ").append(c.resultado()).append('\n');
        sb.append(etiqOmitir).append(":\n");
    }

    private void emitirLeerMemoria(StringBuilder sb, Cuartetas c, String regBase)
    {
        cargador.cargarIndiceEntero(sb, c.arg2(), "t0", "ft0");
        sb.append("    slli t0, t0, ").append(ConvencionMemoriaRiscV.SHIFT_BYTES_POR_SLOT).append('\n');
        sb.append("    add t0, ").append(regBase).append(", t0\n");
        sb.append("    fld ft1, 0(t0)\n");
        cargador.guardarDouble(sb, c.resultado(), "ft1");
    }

    private void emitirEscribirMemoria(StringBuilder sb, Cuartetas c, String regBase)
    {
        cargador.cargarDouble(sb, c.arg1(), "ft1");
        cargador.cargarIndiceEntero(sb, c.arg2(), "t0", "ft0");
        sb.append("    slli t0, t0, ").append(ConvencionMemoriaRiscV.SHIFT_BYTES_POR_SLOT).append('\n');
        sb.append("    add t0, ").append(regBase).append(", t0\n");
        sb.append("    fsd ft1, 0(t0)\n");
    }

    private void emitirImprimirEntero(StringBuilder sb, Cuartetas c)
    {
        cargador.cargarIndiceEntero(sb, c.arg1(), "a0", "ft0");
        sb.append("    li a7, ").append(ConvencionMemoriaRiscV.ECALL_PRINT_INT).append('\n');
        sb.append("    ecall\n");
    }

    private void emitirImprimirDecimal(StringBuilder sb, Cuartetas c)
    {
        cargador.cargarDouble(sb, c.arg1(), "fa0");
        sb.append("    li a7, ").append(ConvencionMemoriaRiscV.ECALL_PRINT_DOUBLE).append('\n');
        sb.append("    ecall\n");
    }

    private void emitirImprimirCaracter(StringBuilder sb, Cuartetas c)
    {
        cargador.cargarIndiceEntero(sb, c.arg1(), "a0", "ft0");
        sb.append("    li a7, ").append(ConvencionMemoriaRiscV.ECALL_PRINT_CHAR).append('\n');
        sb.append("    ecall\n");
    }

    private void emitirLeerEntero(StringBuilder sb, Cuartetas c)
    {
        sb.append("    li a7, ").append(ConvencionMemoriaRiscV.ECALL_READ_INT).append('\n');
        sb.append("    ecall\n");
        sb.append("    fcvt.d.w ft0, a0\n");
        cargador.guardarDouble(sb, c.resultado(), "ft0");
    }

    private void emitirLeerDecimal(StringBuilder sb, Cuartetas c)
    {
        sb.append("    li a7, ").append(ConvencionMemoriaRiscV.ECALL_READ_DOUBLE).append('\n');
        sb.append("    ecall\n");
        cargador.guardarDouble(sb, c.resultado(), "fa0");
    }

    private void emitirLeerCaracter(StringBuilder sb, Cuartetas c)
    {
        sb.append("    li a7, ").append(ConvencionMemoriaRiscV.ECALL_READ_CHAR).append('\n');
        sb.append("    ecall\n");
        sb.append("    fcvt.d.w ft0, a0\n");
        cargador.guardarDouble(sb, c.resultado(), "ft0");
    }

    private void emitirCuerpoNativoLeerStr(StringBuilder sb)
    {
        pool.marcarUsoBufferIo();
        sb.append("    la a0, ").append(ConvencionMemoriaRiscV.ETIQUETA_BUFFER_IO).append('\n');
        sb.append("    sb zero, 0(a0)\n");
        sb.append("    li a1, ").append(ConvencionMemoriaRiscV.TAM_BUFFER_IO).append('\n');
        sb.append("    li a7, ").append(ConvencionMemoriaRiscV.ECALL_READ_STRING).append('\n');
        sb.append("    ecall\n");
        sb.append("    mv t2, ").append(ConvencionMemoriaRiscV.REG_H).append("   # inicio cadena en heap\n");
        sb.append("    la t1, ").append(ConvencionMemoriaRiscV.ETIQUETA_BUFFER_IO).append('\n');
        sb.append("_rv_leer_loop:\n");
        sb.append("    lbu t0, 0(t1)\n");
        sb.append("    beqz t0, _rv_leer_fin\n");
        sb.append("    li t3, 10\n");
        sb.append("    beq t0, t3, _rv_leer_fin\n");
        sb.append("    li t3, 13\n");
        sb.append("    beq t0, t3, _rv_leer_sig\n");
        sb.append("    fcvt.d.w ft0, t0\n");
        sb.append("    slli t3, ").append(ConvencionMemoriaRiscV.REG_H).append(", ").append(ConvencionMemoriaRiscV.SHIFT_BYTES_POR_SLOT).append('\n');
        sb.append("    add t3, ").append(ConvencionMemoriaRiscV.REG_BASE_HEAP).append(", t3\n");
        sb.append("    fsd ft0, 0(t3)\n");
        sb.append("    addi ").append(ConvencionMemoriaRiscV.REG_H).append(", ").append(ConvencionMemoriaRiscV.REG_H).append(", 1\n");
        sb.append("_rv_leer_sig:\n");
        sb.append("    addi t1, t1, 1\n");
        sb.append("    j _rv_leer_loop\n");
        sb.append("_rv_leer_fin:\n");
        sb.append("    li t0, ").append(ConvencionMemoriaC3D.FIN_CADENA).append('\n');
        sb.append("    fcvt.d.w ft0, t0\n");
        sb.append("    slli t3, ").append(ConvencionMemoriaRiscV.REG_H).append(", ").append(ConvencionMemoriaRiscV.SHIFT_BYTES_POR_SLOT).append('\n');
        sb.append("    add t3, ").append(ConvencionMemoriaRiscV.REG_BASE_HEAP).append(", t3\n");
        sb.append("    fsd ft0, 0(t3)\n");
        sb.append("    addi ").append(ConvencionMemoriaRiscV.REG_H).append(", ").append(ConvencionMemoriaRiscV.REG_H).append(", 1\n");
        sb.append("    fcvt.d.w ft0, t2\n");
        sb.append("    slli t3, ").append(ConvencionMemoriaRiscV.REG_P).append(", ").append(ConvencionMemoriaRiscV.SHIFT_BYTES_POR_SLOT).append('\n');
        sb.append("    add t3, ").append(ConvencionMemoriaRiscV.REG_BASE_STACK).append(", t3\n");
        sb.append("    fsd ft0, 0(t3)\n");
    }

    private String registroEnteroSiAplica(String operando)
    {
        if (ConvencionMemoriaC3D.REGISTRO_P.equals(operando)) return ConvencionMemoriaRiscV.REG_P;
        if (ConvencionMemoriaC3D.REGISTRO_H.equals(operando)) return ConvencionMemoriaRiscV.REG_H;
        return null;
    }
}