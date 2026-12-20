package mau.contactoextraterrestre3d.semantico.tabla;

import java.util.List;
import java.util.Optional;
import mau.contactoextraterrestre3d.ast.tipo.TipoPrimitivo;

public interface ConsultaTablaTipos
{
    List<EntradaTipo> listarTipos();
    Optional<EntradaTipo> buscarPorId(int id);
    Optional<EntradaTipo> buscarPorNombre(String nombre, String ambito);
    EntradaTipo obtenerOCrearArreglo(EntradaTipo tipoBase, int dimensiones);
    EntradaTipo obtenerPrimitivo(TipoPrimitivo primitivo);
    EntradaTipo tipoNulo();
    EntradaTipo tipoError();
}