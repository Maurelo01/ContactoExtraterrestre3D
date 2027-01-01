package mau.contactoextraterrestre3d.intermedio.riscv;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import mau.contactoextraterrestre3d.intermedio.ConvencionMemoriaC3D;

public final class CargadorOperandosRiscV
{
    private final Map<String, Integer> offsetPorTemporal;
    private final PoolConstantesRiscV pool;

    public CargadorOperandosRiscV(List<String> temporales, PoolConstantesRiscV pool)
    {
        Objects.requireNonNull(temporales, "La lista de temporales es obligatoria");
        this.pool = Objects.requireNonNull(pool, "El pool de constantes es obligatorio");
        this.offsetPorTemporal = new HashMap<>(temporales.size() * 2);
        for (int i = 0; i < temporales.size(); i++)
        {
            this.offsetPorTemporal.put(temporales.get(i), i * ConvencionMemoriaRiscV.BYTES_POR_SLOT);
        }
    }

    public void cargarDouble(StringBuilder sb, String operando, String regFloatDest)
    {
        if (ConvencionMemoriaC3D.REGISTRO_P.equals(operando))
        {
            sb.append("    fcvt.d.w ").append(regFloatDest).append(", ").append(ConvencionMemoriaRiscV.REG_P).append('\n');
            return;
        }
        if (ConvencionMemoriaC3D.REGISTRO_H.equals(operando))
        {
            sb.append("    fcvt.d.w ").append(regFloatDest).append(", ").append(ConvencionMemoriaRiscV.REG_H).append('\n');
            return;
        }

        Integer offset = offsetPorTemporal.get(operando);
        if (offset != null)
        {
            emitirCargarTemporal(sb, offset, regFloatDest);
            return;
        }

        Integer entero = intentarEntero(operando);
        if (entero != null)
        {
            if (entero == 0)
            {
                sb.append("    fcvt.d.w ").append(regFloatDest).append(", zero\n");
            }
            else
            {
                sb.append("    li ").append(ConvencionMemoriaRiscV.SCRATCH_INT_1).append(", ").append(entero).append('\n');
                sb.append("    fcvt.d.w ").append(regFloatDest).append(", ").append(ConvencionMemoriaRiscV.SCRATCH_INT_1).append('\n');
            }
            return;
        }

        double valor = Double.parseDouble(operando);
        if (valor == 0.0 && Double.doubleToRawLongBits(valor) == 0L)
        {
            sb.append("    fcvt.d.w ").append(regFloatDest).append(", zero\n");
            return;
        }

        String etiqueta = pool.registrarDouble(valor);
        sb.append("    la ").append(ConvencionMemoriaRiscV.SCRATCH_INT_1).append(", ").append(etiqueta).append('\n');
        sb.append("    fld ").append(regFloatDest).append(", 0(").append(ConvencionMemoriaRiscV.SCRATCH_INT_1).append(")\n");
    }

    public void guardarDouble(StringBuilder sb, String destino, String regFloatSrc)
    {
        if (ConvencionMemoriaC3D.REGISTRO_P.equals(destino))
        {
            sb.append("    fcvt.w.d ").append(ConvencionMemoriaRiscV.REG_P).append(", ").append(regFloatSrc).append(", rtz\n");
            return;
        }
        if (ConvencionMemoriaC3D.REGISTRO_H.equals(destino))
        {
            sb.append("    fcvt.w.d ").append(ConvencionMemoriaRiscV.REG_H).append(", ").append(regFloatSrc).append(", rtz\n");
            return;
        }

        Integer offset = offsetPorTemporal.get(destino);
        if (offset == null) throw new IllegalStateException("Destino C3D no reconocido en RISC-V: " + destino);
        emitirGuardarTemporal(sb, offset, regFloatSrc);
    }

    public void cargarIndiceEntero(StringBuilder sb, String operando, String regIntDest, String regFloatAux)
    {
        if (ConvencionMemoriaC3D.REGISTRO_P.equals(operando))
        {
            sb.append("    mv ").append(regIntDest).append(", ").append(ConvencionMemoriaRiscV.REG_P).append('\n');
            return;
        }
        if (ConvencionMemoriaC3D.REGISTRO_H.equals(operando))
        {
            sb.append("    mv ").append(regIntDest).append(", ").append(ConvencionMemoriaRiscV.REG_H).append('\n');
            return;
        }

        Integer entero = intentarEntero(operando);
        if (entero != null)
        {
            sb.append("    li ").append(regIntDest).append(", ").append(entero).append('\n');
            return;
        }

        cargarDouble(sb, operando, regFloatAux);
        sb.append("    fcvt.w.d ").append(regIntDest).append(", ").append(regFloatAux).append(", rtz\n");
    }

    public void emitirSumarInmediatoEntero(StringBuilder sb, String regDest, String regBase, int delta)
    {
        if (delta == 0)
        {
            if (!regDest.equals(regBase)) sb.append("    mv ").append(regDest).append(", ").append(regBase).append('\n');
            return;
        }
        if (ConvencionMemoriaRiscV.cabeEnImm12(delta))
        {
            sb.append("    addi ").append(regDest).append(", ").append(regBase).append(", ").append(delta).append('\n');
            return;
        }
        sb.append("    li ").append(ConvencionMemoriaRiscV.SCRATCH_INT_1).append(", ").append(delta).append('\n');
        sb.append("    add ").append(regDest).append(", ").append(regBase).append(", ").append(ConvencionMemoriaRiscV.SCRATCH_INT_1).append('\n');
    }

    public static Integer intentarEntero(String texto)
    {
        if (texto == null || texto.isEmpty()) return null;
        int inicio = (texto.charAt(0) == '-') ? 1 : 0;
        if (inicio >= texto.length()) return null;
        for (int i = inicio; i < texto.length(); i++)
        {
            if (!Character.isDigit(texto.charAt(i))) return null;
        }
        try
        {
            return Integer.parseInt(texto);
        }
        catch (NumberFormatException ex)
        {
            return null;
        }
    }

    private void emitirCargarTemporal(StringBuilder sb, int offset, String regFloatDest)
    {
        if (ConvencionMemoriaRiscV.cabeEnImm12(offset))
        {
            sb.append("    fld ").append(regFloatDest).append(", ").append(offset)
                    .append('(').append(ConvencionMemoriaRiscV.REG_BASE_TEMPS).append(")\n");
            return;
        }
        sb.append("    li ").append(ConvencionMemoriaRiscV.SCRATCH_INT_1).append(", ").append(offset).append('\n');
        sb.append("    add ").append(ConvencionMemoriaRiscV.SCRATCH_INT_1).append(", ")
                .append(ConvencionMemoriaRiscV.REG_BASE_TEMPS).append(", ").append(ConvencionMemoriaRiscV.SCRATCH_INT_1).append('\n');
        sb.append("    fld ").append(regFloatDest).append(", 0(").append(ConvencionMemoriaRiscV.SCRATCH_INT_1).append(")\n");
    }

    private void emitirGuardarTemporal(StringBuilder sb, int offset, String regFloatSrc)
    {
        if (ConvencionMemoriaRiscV.cabeEnImm12(offset))
        {
            sb.append("    fsd ").append(regFloatSrc).append(", ").append(offset)
                    .append('(').append(ConvencionMemoriaRiscV.REG_BASE_TEMPS).append(")\n");
            return;
        }
        sb.append("    li ").append(ConvencionMemoriaRiscV.SCRATCH_INT_1).append(", ").append(offset).append('\n');
        sb.append("    add ").append(ConvencionMemoriaRiscV.SCRATCH_INT_1).append(", ")
                .append(ConvencionMemoriaRiscV.REG_BASE_TEMPS).append(", ").append(ConvencionMemoriaRiscV.SCRATCH_INT_1).append('\n');
        sb.append("    fsd ").append(regFloatSrc).append(", 0(").append(ConvencionMemoriaRiscV.SCRATCH_INT_1).append(")\n");
    }
}