package mau.contactoextraterrestre3d.analizador;

import mau.contactoextraterrestre3d.base.ArchivoFuente;
import mau.contactoextraterrestre3d.base.AlertadorError;
import org.antlr.v4.runtime.tree.ParseTree;

public interface AnalizadorSintactico<T extends ParseTree>
{
    T analizar(ArchivoFuente archivo, AlertadorError alertador);
}