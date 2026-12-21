package mau.contactoextraterrestre3d.semantico.verificacion;

import java.util.OptionalInt;
import mau.contactoextraterrestre3d.ast.expresion.ExprBinaria;
import mau.contactoextraterrestre3d.ast.expresion.ExprLiteral;
import mau.contactoextraterrestre3d.ast.expresion.ExprUnaria;
import mau.contactoextraterrestre3d.ast.expresion.Expresion;
import mau.contactoextraterrestre3d.ast.expresion.TipoLiteral;
import mau.contactoextraterrestre3d.ast.operador.OpeUnario;

final class EvaluadorConstanteEntera
{
    OptionalInt evaluar(Expresion expresion)
    {
        if (expresion == null) return OptionalInt.empty();

        if (expresion instanceof ExprLiteral lit && lit.tipo() == TipoLiteral.ENTERO && lit.valor() instanceof Number n) return OptionalInt.of(n.intValue());

        if (expresion instanceof ExprUnaria unaria)
        {
            OptionalInt inner = evaluar(unaria.operando());
            if (inner.isEmpty()) return OptionalInt.empty();
            if (unaria.operador() == OpeUnario.MAS_UNARIO) return inner;
            if (unaria.operador() == OpeUnario.MENOS_UNARIO) return OptionalInt.of(-inner.getAsInt());
            return OptionalInt.empty();
        }

        if (expresion instanceof ExprBinaria binaria)
        {
            OptionalInt izq = evaluar(binaria.izquierda());
            OptionalInt der = evaluar(binaria.derecha());
            if (izq.isEmpty() || der.isEmpty()) return OptionalInt.empty();

            int a = izq.getAsInt();
            int b = der.getAsInt();
            return switch (binaria.operador())
            {
                case SUMA -> OptionalInt.of(a + b);
                case RESTA -> OptionalInt.of(a - b);
                case MULTIPLICACION -> OptionalInt.of(a * b);
                case DIVISION -> b == 0 ? OptionalInt.empty() : OptionalInt.of(a / b);
                case MODULO -> b == 0 ? OptionalInt.empty() : OptionalInt.of(a % b);
                default -> OptionalInt.empty();
            };
        }

        return OptionalInt.empty();
    }
}