package mau.contactoextraterrestre3d.intermedio;

import java.util.EnumSet;
import java.util.Objects;
import java.util.Set;

public final class RutinasNativasC3D
{
    public static final String RT_PRINT_STR = "rt_print_str";
    public static final String RT_CONCAT_STR = "rt_concat_str";
    public static final String RT_EQ_STR = "rt_eq_str";
    public static final String RT_INT_A_STR = "rt_int_a_str";
    public static final String RT_DEC_A_STR = "rt_dec_a_str";
    public static final String RT_LEER_STR = "rt_leer_str";
    public static final String RT_STR_A_INT = "rt_str_a_int";
    public static final String RT_STR_A_DEC = "rt_str_a_dec";

    private enum Rutina
    {
        PRINT_STR,
        CONCAT_STR,
        EQ_STR,
        INT_A_STR,
        DEC_A_STR,
        LEER_STR,
        STR_A_INT,
        STR_A_DEC
    }

    private final ConstructorC3D c3d;
    private final Set<Rutina> requeridas = EnumSet.noneOf(Rutina.class);

    public RutinasNativasC3D(ConstructorC3D c3d)
    {
        this.c3d = Objects.requireNonNull(c3d, "El constructor C3D es obligatorio");
    }

    public String requerirImprimirCadena() { requeridas.add(Rutina.PRINT_STR); return RT_PRINT_STR; }
    public String requerirConcatenarCadenas() { requeridas.add(Rutina.CONCAT_STR); return RT_CONCAT_STR; }
    public String requerirCompararCadenas() { requeridas.add(Rutina.EQ_STR); return RT_EQ_STR; }
    public String requerirEnteroACadena() { requeridas.add(Rutina.INT_A_STR); return RT_INT_A_STR; }
    public String requerirDecimalACadena() { requeridas.add(Rutina.DEC_A_STR); return RT_DEC_A_STR; }
    public String requerirLeerCadena() { requeridas.add(Rutina.LEER_STR); return RT_LEER_STR; }
    public String requerirCadenaAEntero() { requeridas.add(Rutina.STR_A_INT); return RT_STR_A_INT; }
    public String requerirCadenaADecimal() { requeridas.add(Rutina.STR_A_DEC); return RT_STR_A_DEC; }

    public void emitirUsadas()
    {
        if (requeridas.contains(Rutina.PRINT_STR)) emitirPrintStr();
        if (requeridas.contains(Rutina.CONCAT_STR)) emitirConcatStr();
        if (requeridas.contains(Rutina.EQ_STR)) emitirEqStr();
        if (requeridas.contains(Rutina.INT_A_STR)) emitirIntAStr();
        if (requeridas.contains(Rutina.DEC_A_STR)) emitirDecAStr();
        if (requeridas.contains(Rutina.LEER_STR)) emitirLeerStr();
        if (requeridas.contains(Rutina.STR_A_INT)) emitirStrAInt();
        if (requeridas.contains(Rutina.STR_A_DEC)) emitirStrADec();
    }

    private void emitirPrintStr()
    {
        c3d.tablaRetornos().registrarSubrutina(RT_PRINT_STR);
        c3d.inicioSubrutina(RT_PRINT_STR);

        String tDir = c3d.nuevoTemporal();
        String tPtr = c3d.nuevoTemporal();
        String tCh = c3d.nuevoTemporal();
        String lLoop = c3d.nuevaEtiqueta();
        String lFin = c3d.nuevaEtiqueta();

        c3d.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_P, "2", tDir);
        c3d.leerStack(tDir, tPtr, "ptr cadena");
        c3d.ifIgual(tPtr, String.valueOf(ConvencionMemoriaC3D.VALOR_NULO), lFin, "cadena nula");

        c3d.etiqueta(lLoop);
        c3d.leerHeap(tPtr, tCh);
        c3d.ifIgual(tCh, String.valueOf(ConvencionMemoriaC3D.FIN_CADENA), lFin, "fin de cadena");
        c3d.imprimirCaracter(tCh);
        c3d.emitir(OperadorC3D.SUMA, tPtr, "1", tPtr);
        c3d.saltar(lLoop);

        c3d.etiqueta(lFin);
        c3d.finSubrutina(c3d.nombres().etiquetaFinSubrutina(RT_PRINT_STR));
    }

    private void emitirConcatStr()
    {
        c3d.tablaRetornos().registrarSubrutina(RT_CONCAT_STR);
        c3d.inicioSubrutina(RT_CONCAT_STR);

        String tDirA = c3d.nuevoTemporal();
        String tPtrA = c3d.nuevoTemporal();
        String tDirB = c3d.nuevoTemporal();
        String tPtrB = c3d.nuevoTemporal();
        String tRes = c3d.nuevoTemporal();
        String tCh = c3d.nuevoTemporal();

        String lLoopA = c3d.nuevaEtiqueta();
        String lCheckB = c3d.nuevaEtiqueta();
        String lLoopB = c3d.nuevaEtiqueta();
        String lFin = c3d.nuevaEtiqueta();

        c3d.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_P, "2", tDirA);
        c3d.leerStack(tDirA, tPtrA, "cadena A");
        c3d.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_P, "3", tDirB);
        c3d.leerStack(tDirB, tPtrB, "cadena B");
        c3d.copiar(tRes, ConvencionMemoriaC3D.REGISTRO_H, "inicio resultado concat");

        c3d.ifIgual(tPtrA, String.valueOf(ConvencionMemoriaC3D.VALOR_NULO), lCheckB, "A nula");
        c3d.etiqueta(lLoopA);
        c3d.leerHeap(tPtrA, tCh);
        c3d.ifIgual(tCh, String.valueOf(ConvencionMemoriaC3D.FIN_CADENA), lCheckB, "fin A");
        c3d.escribirHeap(ConvencionMemoriaC3D.REGISTRO_H, tCh);
        c3d.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_H, "1", ConvencionMemoriaC3D.REGISTRO_H);
        c3d.emitir(OperadorC3D.SUMA, tPtrA, "1", tPtrA);
        c3d.saltar(lLoopA);

        c3d.etiqueta(lCheckB);
        c3d.ifIgual(tPtrB, String.valueOf(ConvencionMemoriaC3D.VALOR_NULO), lFin, "B nula");
        c3d.etiqueta(lLoopB);
        c3d.leerHeap(tPtrB, tCh);
        c3d.ifIgual(tCh, String.valueOf(ConvencionMemoriaC3D.FIN_CADENA), lFin, "fin B");
        c3d.escribirHeap(ConvencionMemoriaC3D.REGISTRO_H, tCh);
        c3d.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_H, "1", ConvencionMemoriaC3D.REGISTRO_H);
        c3d.emitir(OperadorC3D.SUMA, tPtrB, "1", tPtrB);
        c3d.saltar(lLoopB);

        c3d.etiqueta(lFin);
        c3d.escribirHeap(ConvencionMemoriaC3D.REGISTRO_H, String.valueOf(ConvencionMemoriaC3D.FIN_CADENA));
        c3d.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_H, "1", ConvencionMemoriaC3D.REGISTRO_H);
        c3d.escribirStack(ConvencionMemoriaC3D.REGISTRO_P, tRes, "retornar ptr concatenado");
        c3d.finSubrutina(c3d.nombres().etiquetaFinSubrutina(RT_CONCAT_STR));
    }

    private void emitirEqStr()
    {
        c3d.tablaRetornos().registrarSubrutina(RT_EQ_STR);
        c3d.inicioSubrutina(RT_EQ_STR);

        String tDirA = c3d.nuevoTemporal();
        String tPtrA = c3d.nuevoTemporal();
        String tDirB = c3d.nuevoTemporal();
        String tPtrB = c3d.nuevoTemporal();
        String tChA = c3d.nuevoTemporal();
        String tChB = c3d.nuevoTemporal();

        String lLoop = c3d.nuevaEtiqueta();
        String lTrue = c3d.nuevaEtiqueta();
        String lFalse = c3d.nuevaEtiqueta();

        c3d.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_P, "2", tDirA);
        c3d.leerStack(tDirA, tPtrA, "cadena A");
        c3d.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_P, "3", tDirB);
        c3d.leerStack(tDirB, tPtrB, "cadena B");

        c3d.ifIgual(tPtrA, tPtrB, lTrue, "misma referencia o ambas nulas");
        c3d.ifIgual(tPtrA, String.valueOf(ConvencionMemoriaC3D.VALOR_NULO), lFalse, "A nula");
        c3d.ifIgual(tPtrB, String.valueOf(ConvencionMemoriaC3D.VALOR_NULO), lFalse, "B nula");

        c3d.etiqueta(lLoop);
        c3d.leerHeap(tPtrA, tChA);
        c3d.leerHeap(tPtrB, tChB);
        c3d.ifCond(OperadorC3D.IF_DIFERENTE, tChA, tChB, lFalse);
        c3d.ifIgual(tChA, String.valueOf(ConvencionMemoriaC3D.FIN_CADENA), lTrue, "iguales hasta fin");
        c3d.emitir(OperadorC3D.SUMA, tPtrA, "1", tPtrA);
        c3d.emitir(OperadorC3D.SUMA, tPtrB, "1", tPtrB);
        c3d.saltar(lLoop);

        c3d.etiqueta(lTrue);
        c3d.escribirStack(ConvencionMemoriaC3D.REGISTRO_P, "1");
        c3d.saltar(c3d.nombres().etiquetaFinSubrutina(RT_EQ_STR));

        c3d.etiqueta(lFalse);
        c3d.escribirStack(ConvencionMemoriaC3D.REGISTRO_P, "0");
        c3d.finSubrutina(c3d.nombres().etiquetaFinSubrutina(RT_EQ_STR));
    }

    private void emitirIntAStr()
    {
        c3d.tablaRetornos().registrarSubrutina(RT_INT_A_STR);
        c3d.inicioSubrutina(RT_INT_A_STR);

        String tDir = c3d.nuevoTemporal();
        String tVal = c3d.nuevoTemporal();
        String tRes = c3d.nuevoTemporal();
        String lNoCero = c3d.nuevaEtiqueta();
        String lPos = c3d.nuevaEtiqueta();

        c3d.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_P, "2", tDir);
        c3d.leerStack(tDir, tVal, "entero a convertir");
        c3d.castEntero(tVal, tVal, "asegurar parte entera");
        c3d.copiar(tRes, ConvencionMemoriaC3D.REGISTRO_H, "inicio cadena entero");

        c3d.ifCond(OperadorC3D.IF_DIFERENTE, tVal, "0", lNoCero);
        c3d.escribirHeap(ConvencionMemoriaC3D.REGISTRO_H, "48", "'0'");
        c3d.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_H, "1", ConvencionMemoriaC3D.REGISTRO_H);
        c3d.escribirHeap(ConvencionMemoriaC3D.REGISTRO_H, String.valueOf(ConvencionMemoriaC3D.FIN_CADENA));
        c3d.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_H, "1", ConvencionMemoriaC3D.REGISTRO_H);
        c3d.escribirStack(ConvencionMemoriaC3D.REGISTRO_P, tRes);
        c3d.saltar(c3d.nombres().etiquetaFinSubrutina(RT_INT_A_STR));

        c3d.etiqueta(lNoCero);
        c3d.ifCond(OperadorC3D.IF_MAYOR_IGUAL, tVal, "0", lPos);
        c3d.escribirHeap(ConvencionMemoriaC3D.REGISTRO_H, "45", "'-'");
        c3d.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_H, "1", ConvencionMemoriaC3D.REGISTRO_H);
        c3d.emitir(OperadorC3D.MENOS_UNARIO, tVal, "", tVal);

        c3d.etiqueta(lPos);
        emitirDigitosEnterosPositivosEnHeap(tVal);

        c3d.escribirHeap(ConvencionMemoriaC3D.REGISTRO_H, String.valueOf(ConvencionMemoriaC3D.FIN_CADENA));
        c3d.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_H, "1", ConvencionMemoriaC3D.REGISTRO_H);
        c3d.escribirStack(ConvencionMemoriaC3D.REGISTRO_P, tRes);
        c3d.finSubrutina(c3d.nombres().etiquetaFinSubrutina(RT_INT_A_STR));
    }

    private void emitirDecAStr()
    {
        c3d.tablaRetornos().registrarSubrutina(RT_DEC_A_STR);
        c3d.inicioSubrutina(RT_DEC_A_STR);

        String tDir = c3d.nuevoTemporal();
        String tVal = c3d.nuevoTemporal();
        String tRes = c3d.nuevoTemporal();
        String tEnt = c3d.nuevoTemporal();
        String tFrac = c3d.nuevoTemporal();
        String tScaled = c3d.nuevoTemporal();
        String tFInt = c3d.nuevoTemporal();

        String lPos = c3d.nuevaEtiqueta();
        String lEntIni = c3d.nuevaEtiqueta();
        String lEntNoCero = c3d.nuevaEtiqueta();
        String lPunto = c3d.nuevaEtiqueta();
        String lFrac6 = c3d.nuevaEtiqueta();
        String lFracLoop = c3d.nuevaEtiqueta();
        String lTrimInit = c3d.nuevaEtiqueta();
        String lTrim = c3d.nuevaEtiqueta();
        String lTrimDone = c3d.nuevaEtiqueta();
        String lTerm = c3d.nuevaEtiqueta();

        c3d.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_P, "2", tDir);
        c3d.leerStack(tDir, tVal, "decimal a convertir");
        c3d.copiar(tRes, ConvencionMemoriaC3D.REGISTRO_H, "inicio cadena decimal");

        c3d.ifCond(OperadorC3D.IF_MAYOR_IGUAL, tVal, "0", lPos);
        c3d.escribirHeap(ConvencionMemoriaC3D.REGISTRO_H, "45", "'-'");
        c3d.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_H, "1", ConvencionMemoriaC3D.REGISTRO_H);
        c3d.emitir(OperadorC3D.MENOS_UNARIO, tVal, "", tVal);

        c3d.etiqueta(lPos);
        c3d.castEntero(tEnt, tVal, "parte entera");
        c3d.emitir(OperadorC3D.RESTA, tVal, tEnt, tFrac);
        c3d.emitir(OperadorC3D.MULTIPLICACION, tFrac, "1000000", tScaled);
        c3d.emitir(OperadorC3D.SUMA, tScaled, "0.5", tScaled);
        c3d.castEntero(tFInt, tScaled, "6 digitos decimales redondeados");
        c3d.ifCond(OperadorC3D.IF_MENOR, tFInt, "1000000", lEntIni);
        c3d.emitir(OperadorC3D.SUMA, tEnt, "1", tEnt);
        c3d.copiar(tFInt, "0");

        c3d.etiqueta(lEntIni);
        c3d.ifCond(OperadorC3D.IF_DIFERENTE, tEnt, "0", lEntNoCero);
        c3d.escribirHeap(ConvencionMemoriaC3D.REGISTRO_H, "48", "'0'");
        c3d.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_H, "1", ConvencionMemoriaC3D.REGISTRO_H);
        c3d.saltar(lPunto);

        c3d.etiqueta(lEntNoCero);
        emitirDigitosEnterosPositivosEnHeap(tEnt);

        c3d.etiqueta(lPunto);
        c3d.escribirHeap(ConvencionMemoriaC3D.REGISTRO_H, "46", "'.'");
        c3d.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_H, "1", ConvencionMemoriaC3D.REGISTRO_H);
        c3d.ifCond(OperadorC3D.IF_DIFERENTE, tFInt, "0", lFrac6);
        c3d.escribirHeap(ConvencionMemoriaC3D.REGISTRO_H, "48", "'0'");
        c3d.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_H, "1", ConvencionMemoriaC3D.REGISTRO_H);
        c3d.saltar(lTerm);

        c3d.etiqueta(lFrac6);
        String tFracIni = c3d.nuevoTemporal();
        String tPos = c3d.nuevoTemporal();
        String tCnt = c3d.nuevoTemporal();
        String tDig = c3d.nuevoTemporal();
        String tAscii = c3d.nuevoTemporal();
        String tDiv = c3d.nuevoTemporal();

        c3d.copiar(tFracIni, ConvencionMemoriaC3D.REGISTRO_H);
        c3d.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_H, "5", tPos);
        c3d.copiar(tCnt, "6");

        c3d.etiqueta(lFracLoop);
        c3d.ifCond(OperadorC3D.IF_MENOR_IGUAL, tCnt, "0", lTrimInit);
        c3d.emitir(OperadorC3D.MODULO, tFInt, "10", tDig);
        c3d.emitir(OperadorC3D.SUMA, tDig, "48", tAscii);
        c3d.escribirHeap(tPos, tAscii);
        c3d.emitir(OperadorC3D.DIVISION, tFInt, "10", tDiv);
        c3d.castEntero(tFInt, tDiv, "siguiente digito decimal");
        c3d.emitir(OperadorC3D.RESTA, tPos, "1", tPos);
        c3d.emitir(OperadorC3D.RESTA, tCnt, "1", tCnt);
        c3d.saltar(lFracLoop);

        c3d.etiqueta(lTrimInit);
        String tEnd = c3d.nuevoTemporal();
        String tCh = c3d.nuevoTemporal();
        c3d.emitir(OperadorC3D.SUMA, tFracIni, "5", tEnd);

        c3d.etiqueta(lTrim);
        c3d.ifCond(OperadorC3D.IF_MENOR_IGUAL, tEnd, tFracIni, lTrimDone);
        c3d.leerHeap(tEnd, tCh);
        c3d.ifCond(OperadorC3D.IF_DIFERENTE, tCh, "48", lTrimDone);
        c3d.emitir(OperadorC3D.RESTA, tEnd, "1", tEnd);
        c3d.saltar(lTrim);

        c3d.etiqueta(lTrimDone);
        c3d.emitir(OperadorC3D.SUMA, tEnd, "1", ConvencionMemoriaC3D.REGISTRO_H);

        c3d.etiqueta(lTerm);
        c3d.escribirHeap(ConvencionMemoriaC3D.REGISTRO_H, String.valueOf(ConvencionMemoriaC3D.FIN_CADENA));
        c3d.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_H, "1", ConvencionMemoriaC3D.REGISTRO_H);
        c3d.escribirStack(ConvencionMemoriaC3D.REGISTRO_P, tRes);
        c3d.finSubrutina(c3d.nombres().etiquetaFinSubrutina(RT_DEC_A_STR));
    }

    private void emitirLeerStr()
    {
        c3d.tablaRetornos().registrarSubrutina(RT_LEER_STR);
        c3d.inicioSubrutina(RT_LEER_STR);

        String tRes = c3d.nuevoTemporal();
        String tCh = c3d.nuevoTemporal();
        String lLoop = c3d.nuevaEtiqueta();
        String lFin = c3d.nuevaEtiqueta();

        c3d.copiar(tRes, ConvencionMemoriaC3D.REGISTRO_H, "inicio buffer leer()");
        c3d.etiqueta(lLoop);
        c3d.leerCaracterRaw(tCh);
        c3d.ifIgual(tCh, "-1", lFin, "EOF");
        c3d.ifIgual(tCh, "10", lFin, "salto de linea");
        c3d.ifIgual(tCh, "13", lLoop, "ignorar CR");
        c3d.escribirHeap(ConvencionMemoriaC3D.REGISTRO_H, tCh);
        c3d.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_H, "1", ConvencionMemoriaC3D.REGISTRO_H);
        c3d.saltar(lLoop);

        c3d.etiqueta(lFin);
        c3d.escribirHeap(ConvencionMemoriaC3D.REGISTRO_H, String.valueOf(ConvencionMemoriaC3D.FIN_CADENA));
        c3d.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_H, "1", ConvencionMemoriaC3D.REGISTRO_H);
        c3d.escribirStack(ConvencionMemoriaC3D.REGISTRO_P, tRes);
        c3d.finSubrutina(c3d.nombres().etiquetaFinSubrutina(RT_LEER_STR));
    }

    private void emitirStrAInt()
    {
        c3d.tablaRetornos().registrarSubrutina(RT_STR_A_INT);
        c3d.inicioSubrutina(RT_STR_A_INT);

        String tDir = c3d.nuevoTemporal();
        String tPtr = c3d.nuevoTemporal();
        String tRes = c3d.nuevoTemporal();
        String tSigno = c3d.nuevoTemporal();
        String tCh = c3d.nuevoTemporal();
        String tDig = c3d.nuevoTemporal();
        String tMul = c3d.nuevoTemporal();

        String lEsp = c3d.nuevaEtiqueta();
        String lEspAv = c3d.nuevaEtiqueta();
        String lSig = c3d.nuevaEtiqueta();
        String lNeg = c3d.nuevaEtiqueta();
        String lPos = c3d.nuevaEtiqueta();
        String lDig = c3d.nuevaEtiqueta();
        String lFin = c3d.nuevaEtiqueta();

        c3d.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_P, "2", tDir);
        c3d.leerStack(tDir, tPtr);
        c3d.copiar(tRes, "0");
        c3d.copiar(tSigno, "1");
        c3d.ifIgual(tPtr, String.valueOf(ConvencionMemoriaC3D.VALOR_NULO), lFin, "nulo -> 0");

        c3d.etiqueta(lEsp);
        c3d.leerHeap(tPtr, tCh);
        c3d.ifIgual(tCh, "32", lEspAv, "espacio");
        c3d.ifIgual(tCh, "9", lEspAv, "tab");
        c3d.saltar(lSig);

        c3d.etiqueta(lEspAv);
        c3d.emitir(OperadorC3D.SUMA, tPtr, "1", tPtr);
        c3d.saltar(lEsp);

        c3d.etiqueta(lSig);
        c3d.ifIgual(tCh, "45", lNeg, "'-'");
        c3d.ifIgual(tCh, "43", lPos, "'+'");
        c3d.saltar(lDig);

        c3d.etiqueta(lNeg);
        c3d.copiar(tSigno, "-1");
        c3d.etiqueta(lPos);
        c3d.emitir(OperadorC3D.SUMA, tPtr, "1", tPtr);

        c3d.etiqueta(lDig);
        c3d.leerHeap(tPtr, tCh);
        c3d.ifCond(OperadorC3D.IF_MENOR, tCh, "48", lFin);
        c3d.ifCond(OperadorC3D.IF_MAYOR, tCh, "57", lFin);
        c3d.emitir(OperadorC3D.RESTA, tCh, "48", tDig);
        c3d.emitir(OperadorC3D.MULTIPLICACION, tRes, "10", tMul);
        c3d.emitir(OperadorC3D.SUMA, tMul, tDig, tRes);
        c3d.emitir(OperadorC3D.SUMA, tPtr, "1", tPtr);
        c3d.saltar(lDig);

        c3d.etiqueta(lFin);
        c3d.emitir(OperadorC3D.MULTIPLICACION, tRes, tSigno, tRes);
        c3d.escribirStack(ConvencionMemoriaC3D.REGISTRO_P, tRes);
        c3d.finSubrutina(c3d.nombres().etiquetaFinSubrutina(RT_STR_A_INT));
    }

    private void emitirStrADec()
    {
        c3d.tablaRetornos().registrarSubrutina(RT_STR_A_DEC);
        c3d.inicioSubrutina(RT_STR_A_DEC);

        String tDir = c3d.nuevoTemporal();
        String tPtr = c3d.nuevoTemporal();
        String tRes = c3d.nuevoTemporal();
        String tSigno = c3d.nuevoTemporal();
        String tCh = c3d.nuevoTemporal();
        String tDig = c3d.nuevoTemporal();
        String tMul = c3d.nuevoTemporal();
        String tDiv = c3d.nuevoTemporal();
        String tParte = c3d.nuevoTemporal();

        String lEsp = c3d.nuevaEtiqueta();
        String lEspAv = c3d.nuevaEtiqueta();
        String lSig = c3d.nuevaEtiqueta();
        String lNeg = c3d.nuevaEtiqueta();
        String lPos = c3d.nuevaEtiqueta();
        String lEnt = c3d.nuevaEtiqueta();
        String lFracIni = c3d.nuevaEtiqueta();
        String lFrac = c3d.nuevaEtiqueta();
        String lFin = c3d.nuevaEtiqueta();

        c3d.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_P, "2", tDir);
        c3d.leerStack(tDir, tPtr);
        c3d.copiar(tRes, "0");
        c3d.copiar(tSigno, "1");
        c3d.ifIgual(tPtr, String.valueOf(ConvencionMemoriaC3D.VALOR_NULO), lFin, "nulo -> 0");

        c3d.etiqueta(lEsp);
        c3d.leerHeap(tPtr, tCh);
        c3d.ifIgual(tCh, "32", lEspAv, "espacio");
        c3d.ifIgual(tCh, "9", lEspAv, "tab");
        c3d.saltar(lSig);

        c3d.etiqueta(lEspAv);
        c3d.emitir(OperadorC3D.SUMA, tPtr, "1", tPtr);
        c3d.saltar(lEsp);

        c3d.etiqueta(lSig);
        c3d.ifIgual(tCh, "45", lNeg, "'-'");
        c3d.ifIgual(tCh, "43", lPos, "'+'");
        c3d.saltar(lEnt);

        c3d.etiqueta(lNeg);
        c3d.copiar(tSigno, "-1");
        c3d.etiqueta(lPos);
        c3d.emitir(OperadorC3D.SUMA, tPtr, "1", tPtr);

        c3d.etiqueta(lEnt);
        c3d.leerHeap(tPtr, tCh);
        c3d.ifIgual(tCh, "46", lFracIni, "'.'");
        c3d.ifCond(OperadorC3D.IF_MENOR, tCh, "48", lFin);
        c3d.ifCond(OperadorC3D.IF_MAYOR, tCh, "57", lFin);
        c3d.emitir(OperadorC3D.RESTA, tCh, "48", tDig);
        c3d.emitir(OperadorC3D.MULTIPLICACION, tRes, "10", tMul);
        c3d.emitir(OperadorC3D.SUMA, tMul, tDig, tRes);
        c3d.emitir(OperadorC3D.SUMA, tPtr, "1", tPtr);
        c3d.saltar(lEnt);

        c3d.etiqueta(lFracIni);
        c3d.emitir(OperadorC3D.SUMA, tPtr, "1", tPtr);
        c3d.copiar(tDiv, "1");

        c3d.etiqueta(lFrac);
        c3d.leerHeap(tPtr, tCh);
        c3d.ifCond(OperadorC3D.IF_MENOR, tCh, "48", lFin);
        c3d.ifCond(OperadorC3D.IF_MAYOR, tCh, "57", lFin);
        c3d.emitir(OperadorC3D.RESTA, tCh, "48", tDig);
        c3d.emitir(OperadorC3D.MULTIPLICACION, tDiv, "10", tDiv);
        c3d.emitir(OperadorC3D.DIVISION, tDig, tDiv, tParte);
        c3d.emitir(OperadorC3D.SUMA, tRes, tParte, tRes);
        c3d.emitir(OperadorC3D.SUMA, tPtr, "1", tPtr);
        c3d.saltar(lFrac);

        c3d.etiqueta(lFin);
        c3d.emitir(OperadorC3D.MULTIPLICACION, tRes, tSigno, tRes);
        c3d.escribirStack(ConvencionMemoriaC3D.REGISTRO_P, tRes);
        c3d.finSubrutina(c3d.nombres().etiquetaFinSubrutina(RT_STR_A_DEC));
    }

    private void emitirDigitosEnterosPositivosEnHeap(String tEnteroPositivo)
    {
        String tIni = c3d.nuevoTemporal();
        String tFin = c3d.nuevoTemporal();
        String tDig = c3d.nuevoTemporal();
        String tAscii = c3d.nuevoTemporal();
        String tDiv = c3d.nuevoTemporal();
        String tTmpA = c3d.nuevoTemporal();
        String tTmpB = c3d.nuevoTemporal();

        String lDig = c3d.nuevaEtiqueta();
        String lRevInit = c3d.nuevaEtiqueta();
        String lRev = c3d.nuevaEtiqueta();
        String lFin = c3d.nuevaEtiqueta();

        c3d.copiar(tIni, ConvencionMemoriaC3D.REGISTRO_H);
        c3d.etiqueta(lDig);
        c3d.ifCond(OperadorC3D.IF_MENOR_IGUAL, tEnteroPositivo, "0", lRevInit);
        c3d.emitir(OperadorC3D.MODULO, tEnteroPositivo, "10", tDig);
        c3d.emitir(OperadorC3D.SUMA, tDig, "48", tAscii);
        c3d.escribirHeap(ConvencionMemoriaC3D.REGISTRO_H, tAscii);
        c3d.emitir(OperadorC3D.SUMA, ConvencionMemoriaC3D.REGISTRO_H, "1", ConvencionMemoriaC3D.REGISTRO_H);
        c3d.emitir(OperadorC3D.DIVISION, tEnteroPositivo, "10", tDiv);
        c3d.castEntero(tEnteroPositivo, tDiv, "dividir entre 10");
        c3d.saltar(lDig);

        c3d.etiqueta(lRevInit);
        c3d.emitir(OperadorC3D.RESTA, ConvencionMemoriaC3D.REGISTRO_H, "1", tFin);
        c3d.etiqueta(lRev);
        c3d.ifCond(OperadorC3D.IF_MAYOR_IGUAL, tIni, tFin, lFin);
        c3d.leerHeap(tIni, tTmpA);
        c3d.leerHeap(tFin, tTmpB);
        c3d.escribirHeap(tIni, tTmpB);
        c3d.escribirHeap(tFin, tTmpA);
        c3d.emitir(OperadorC3D.SUMA, tIni, "1", tIni);
        c3d.emitir(OperadorC3D.RESTA, tFin, "1", tFin);
        c3d.saltar(lRev);
        c3d.etiqueta(lFin);
    }
}