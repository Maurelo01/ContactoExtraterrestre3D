package mau.contactoextraterrestre3d.intermedio.riscv;

public final class ConvencionMemoriaRiscV
{
    public static final int BYTES_POR_SLOT = 8;
    public static final int SHIFT_BYTES_POR_SLOT = 3; // *8
    public static final int MARCO_LLAMADA_BYTES = 16;

    public static final int SLOTS_STACK_RARS = 65536;
    public static final int SLOTS_HEAP_RARS = 65536;
    public static final int TAM_BUFFER_IO = 256;

    // Registros dedicados (preservados por ABI)
    public static final String REG_BASE_TEMPS = "s7";
    public static final String REG_BASE_STACK = "s8";
    public static final String REG_P = "s9";
    public static final String REG_BASE_HEAP = "s10";
    public static final String REG_H = "s11";

    // Registros scratch exclusivos de CargadorOperandosRiscV no usar en TraductorInstruccionRiscV!!!
    public static final String SCRATCH_INT_1 = "t4";
    public static final String SCRATCH_INT_2 = "t5";

    // Etiquetas reservadas del emisor
    public static final String ETIQUETA_BUFFER_IO = "_rv_io_buf";

    // Codigos ecall de RARS
    public static final int ECALL_PRINT_INT = 1;
    public static final int ECALL_PRINT_DOUBLE = 3;
    public static final int ECALL_READ_INT = 5;
    public static final int ECALL_READ_DOUBLE = 7;
    public static final int ECALL_READ_STRING = 8;
    public static final int ECALL_SBRK = 9;
    public static final int ECALL_EXIT = 10;
    public static final int ECALL_PRINT_CHAR = 11;
    public static final int ECALL_READ_CHAR = 12;

    public static final int IMM12_MIN = -2048;
    public static final int IMM12_MAX = 2047;

    private ConvencionMemoriaRiscV() {}

    public static boolean cabeEnImm12(int valor)
    {
        return valor >= IMM12_MIN && valor <= IMM12_MAX;
    }
}