package mau.contactoextraterrestre3d.intermedio.riscv;

import java.util.LinkedHashMap;
import java.util.Map;

public final class PoolConstantesRiscV
{
    private final Map<String, String> etiquetaPorLiteral = new LinkedHashMap<>();
    private boolean requiereBufferIo;

    public String registrarDouble(double valor)
    {
        String canonico = Double.toString(valor);
        String existente = etiquetaPorLiteral.get(canonico);
        if (existente != null) return existente;

        String nueva = "_rv_dbl_" + etiquetaPorLiteral.size();
        etiquetaPorLiteral.put(canonico, nueva);
        return nueva;
    }

    public void marcarUsoBufferIo()
    {
        this.requiereBufferIo = true;
    }

    public boolean tieneDatos()
    {
        return !etiquetaPorLiteral.isEmpty() || requiereBufferIo;
    }

    public void emitirSeccionData(StringBuilder sb)
    {
        if (!tieneDatos()) return;
        sb.append(".data\n");
        if (!etiquetaPorLiteral.isEmpty())
        {
            sb.append("    .align 3\n");
            for (Map.Entry<String, String> entry : etiquetaPorLiteral.entrySet())
            {
                sb.append(entry.getValue()).append(": .double ").append(entry.getKey()).append('\n');
            }
        }
        if (requiereBufferIo)
        {
            sb.append(ConvencionMemoriaRiscV.ETIQUETA_BUFFER_IO).append(": .space ").append(ConvencionMemoriaRiscV.TAM_BUFFER_IO).append('\n');
        }
        sb.append('\n');
    }
}