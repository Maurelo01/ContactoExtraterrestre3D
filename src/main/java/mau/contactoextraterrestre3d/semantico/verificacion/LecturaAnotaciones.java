package mau.contactoextraterrestre3d.semantico.verificacion;

import java.util.List;
import java.util.Optional;
import mau.contactoextraterrestre3d.ast.NodoAst;
import mau.contactoextraterrestre3d.ast.expresion.Expresion;
import mau.contactoextraterrestre3d.semantico.tabla.EntradaTipo;
import mau.contactoextraterrestre3d.semantico.tabla.Simbolo;

public interface LecturaAnotaciones
{
    Optional<EntradaTipo> tipoDe(Expresion expresion);
    Optional<Simbolo> simboloDe(NodoAst nodo);
    Optional<ConversionAplicada> conversionDe(Expresion expresion);
    List<ConversionAplicada> listarConversiones();
    List<RegistroAnotacion> listarAnotaciones();
}