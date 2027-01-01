package mau.contactoextraterrestre3d.intermedio.riscv;

import java.util.Objects;
import mau.contactoextraterrestre3d.intermedio.Cuartetas;
import mau.contactoextraterrestre3d.intermedio.EmisorCodigo;
import mau.contactoextraterrestre3d.intermedio.ProgramaC3D;

public final class EmisorCodigoRiscV implements EmisorCodigo
{
    @Override
    public String emitir(ProgramaC3D programa)
    {
        Objects.requireNonNull(programa, "El programa C3D es obligatorio");

        PoolConstantesRiscV pool = new PoolConstantesRiscV();
        CargadorOperandosRiscV cargador = new CargadorOperandosRiscV(programa.temporales(), pool);
        TraductorInstruccionRiscV traductor = new TraductorInstruccionRiscV(cargador, pool);

        StringBuilder cuerpo = new StringBuilder(programa.totalCuadruplas() * 48);
        emitirArranqueMain(cuerpo, programa);
        for (Cuartetas c : programa.cuadruplas())
        {
            traductor.traducir(cuerpo, c);
        }

        StringBuilder salida = new StringBuilder(cuerpo.length() + 512);
        salida.append("# Codigo Ensamblador RISC-V (RARS)\n\n");
        pool.emitirSeccionData(salida);
        salida.append(".text\n");
        salida.append(".globl main\n");
        salida.append(cuerpo);
        return salida.toString();
    }

    private void emitirArranqueMain(StringBuilder sb, ProgramaC3D programa)
    {
        int bytesTemps = Math.max(1, programa.totalTemporales()) * ConvencionMemoriaRiscV.BYTES_POR_SLOT;
        int bytesStack = ConvencionMemoriaRiscV.SLOTS_STACK_RARS * ConvencionMemoriaRiscV.BYTES_POR_SLOT;
        int bytesHeap = ConvencionMemoriaRiscV.SLOTS_HEAP_RARS * ConvencionMemoriaRiscV.BYTES_POR_SLOT;

        sb.append("main:\n");
        sb.append("    # Reservar tabla de temporales por sbrk -> ").append(ConvencionMemoriaRiscV.REG_BASE_TEMPS).append('\n');
        emitirReservaSbrk(sb, bytesTemps, ConvencionMemoriaRiscV.REG_BASE_TEMPS);

        sb.append("    # Reservar stack de datos por sbrk -> ").append(ConvencionMemoriaRiscV.REG_BASE_STACK).append('\n');
        emitirReservaSbrk(sb, bytesStack, ConvencionMemoriaRiscV.REG_BASE_STACK);
        sb.append("    li ").append(ConvencionMemoriaRiscV.REG_P).append(", 0\n");

        sb.append("    # Reservar heap real porsbrk -> ").append(ConvencionMemoriaRiscV.REG_BASE_HEAP).append('\n');
        emitirReservaSbrk(sb, bytesHeap, ConvencionMemoriaRiscV.REG_BASE_HEAP);
        sb.append("    li ").append(ConvencionMemoriaRiscV.REG_H).append(", 0\n");
    }

    private void emitirReservaSbrk(StringBuilder sb, int bytes, String regDestino)
    {
        sb.append("    li a0, ").append(bytes).append('\n');
        sb.append("    li a7, ").append(ConvencionMemoriaRiscV.ECALL_SBRK).append('\n');
        sb.append("    ecall\n");
        sb.append("    mv ").append(regDestino).append(", a0\n");
    }
}