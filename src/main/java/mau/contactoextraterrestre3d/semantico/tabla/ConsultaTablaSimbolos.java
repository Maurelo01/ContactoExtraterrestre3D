package mau.contactoextraterrestre3d.semantico.tabla;

import java.util.List;
import java.util.Optional;

public interface ConsultaTablaSimbolos
{
    List<Simbolo> listarSimbolos();
    Optional<Simbolo> buscarPorId(int id);
    List<Ambito> listarAmbitos();
    Ambito ambitoGlobal();
    Optional<Ambito> buscarAmbitoPorId(int id);
    List<Simbolo> simbolosDeAmbito(int idAmbito);
    boolean estaEnAmbitoCerrado(Simbolo simbolo);
}