grammar Zetariano;

// PARSER
    programa: declaracionPaquete? declaracionImportacion* declaracionClase EOF;

    // Paquetes, importaciones y Clase
        declaracionPaquete: PACKAGE nombreCalificado PUNTOCOMA;
        declaracionImportacion: IMPORT nombreCalificado (PUNTO MULT)? PUNTOCOMA;
        nombreCalificado: ID (PUNTO ID)*;

        declaracionClase: modificadorAcceso? CLASS ID (EXTENDS ID)? LLAVE_IZQ miembroClase* LLAVE_DER;

        miembroClase: declaracionConstructor
                | declaracionMetodo
                | declaracionAtributo;

        modificadorAcceso: PUBLIC #ModPublic
                | PRIVATE #ModPrivate
                | PROTECTED #ModProtected;

        declaracionAtributo: modificadorAcceso? tipoDato ID (ASIG valorInicial)? PUNTOCOMA;
        declaracionConstructor: modificadorAcceso? ID PAREN_IZQ listaParametros? PAREN_DER bloque;
        declaracionMetodo: ANOTACION_OVERRIDE? modificadorAcceso? tipoRetorno ID PAREN_IZQ listaParametros? PAREN_DER bloque;

        listaParametros: parametro (COMA parametro)*;
        parametro: tipoDato ID;

    // Tipos
        tipoRetorno: VOID #TipoVoid
                | tipoDato #TipoRetornoDato;

        tipoDato: tipoBase (CORCHETE_IZQ CORCHETE_DER)*;

        tipoBase: TIPO_INT #TipoInt
                | TIPO_DOUBLE #TipoDouble
                | TIPO_CHAR #TipoChar
                | TIPO_BOOLEAN #TipoBoolean
                | TIPO_STRING #TipoString
                | ID #TipoClase;

    // Bloques y Sentencias
        bloque: LLAVE_IZQ sentencia* LLAVE_DER;

        sentencia: bloque
                | declaracionVariable
                | sentenciaSi
                | sentenciaSwitch
                | sentenciaFor
                | sentenciaWhile
                | sentenciaDoWhile
                | sentenciaRetornar
                | sentenciaControlCiclo
                | sentenciaImprimir
                | sentenciaLeer
                | sentenciaAsignacion
                | sentenciaIncremento
                | sentenciaLlamada
                | PUNTOCOMA;

        declaracionVariable: tipoDato ID (ASIG valorInicial)? PUNTOCOMA;

        valorInicial: inicializadorLlaves
                | expresion;

        inicializadorLlaves: LLAVE_IZQ (elementoInicializador (COMA elementoInicializador)*)? LLAVE_DER;

        elementoInicializador: inicializadorLlaves
                | expresion;

    // Condicionales
        sentenciaSi: IF PAREN_IZQ expresion PAREN_DER sentencia (ELSE sentencia)?;

        sentenciaSwitch: SWITCH PAREN_IZQ expresion PAREN_DER LLAVE_IZQ ramaCase* ramaDefault? LLAVE_DER;
        ramaCase: CASE expresion DOSPUNTOS sentencia*;
        ramaDefault: DEFAULT DOSPUNTOS sentencia*;

    // Bucles y Control de Flujo
        sentenciaFor: FOR PAREN_IZQ inicioFor? PUNTOCOMA expresion? PUNTOCOMA listaActualizacionFor? PAREN_DER sentencia;

        inicioFor: tipoDato ID (ASIG expresion)? #InicioForDeclaracion
                | destinoAsignacion operadorAsignacion expresion #InicioForAsignacion;

        listaActualizacionFor: actualizacionFor (COMA actualizacionFor)*;

        actualizacionFor: destinoAsignacion (INCREMENTO | DECREMENTO) #ActForPostfijo
                | (INCREMENTO | DECREMENTO) destinoAsignacion #ActForPrefijo
                | destinoAsignacion operadorAsignacion expresion #ActForAsignacion;

        sentenciaWhile: WHILE PAREN_IZQ expresion PAREN_DER sentencia;
        sentenciaDoWhile: DO sentencia WHILE PAREN_IZQ expresion PAREN_DER PUNTOCOMA;
        sentenciaRetornar: RETURN expresion? PUNTOCOMA;

        sentenciaControlCiclo: BREAK PUNTOCOMA #SentenciaBreak
                | CONTINUE PUNTOCOMA #SentenciaContinue;

    // Entrada, Salida, Asignacion y Llamadas
        sentenciaImprimir: (PRINTLN | PRINT) PAREN_IZQ expresion? PAREN_DER PUNTOCOMA;
        sentenciaLeer: READLN PAREN_IZQ PAREN_DER PUNTOCOMA;
        sentenciaAsignacion: destinoAsignacion operadorAsignacion expresion PUNTOCOMA;

        operadorAsignacion: ASIG
                | ASIG_MAS
                | ASIG_MENOS
                | ASIG_MULT
                | ASIG_DIV
                | ASIG_MOD;

        sentenciaIncremento: destinoAsignacion (INCREMENTO | DECREMENTO) PUNTOCOMA #IncPostfijo
                | (INCREMENTO | DECREMENTO) destinoAsignacion PUNTOCOMA #IncPrefijo;

        sentenciaLlamada: THIS PAREN_IZQ listaArgumentos? PAREN_DER PUNTOCOMA #LlamadaConstructorThis
                | llamadaSentencia PUNTOCOMA #LlamadaNormal;

        llamadaSentencia: ID PAREN_IZQ listaArgumentos? PAREN_DER
                | objetoBase (PUNTO ID PAREN_IZQ listaArgumentos? PAREN_DER | PUNTO ID | CORCHETE_IZQ expresion CORCHETE_DER)* PUNTO ID PAREN_IZQ listaArgumentos? PAREN_DER;

        objetoBase: THIS
                | ID PAREN_IZQ listaArgumentos? PAREN_DER
                | NEW ID PAREN_IZQ listaArgumentos? PAREN_DER
                | PAREN_IZQ expresion PAREN_DER
                | ID;

        destinoAsignacion: (THIS | ID) (CORCHETE_IZQ expresion CORCHETE_DER | PUNTO ID)*;

    // Expresiones
        expresion: expresion PUNTO ID PAREN_IZQ listaArgumentos? PAREN_DER #ExprLlamadaMetodo
                | expresion CORCHETE_IZQ expresion CORCHETE_DER #ExprAccesoArreglo
                | expresion PUNTO ID #ExprAccesoMiembro
                | expresion (INCREMENTO | DECREMENTO) #ExprPostfijo
                | (NOT | MENOS | MAS | INCREMENTO | DECREMENTO) expresion #ExprUnaria
                | expresion (MULT | DIV | MOD) expresion #ExprMultiplicativa
                | expresion (MAS | MENOS) expresion #ExprAditiva
                | expresion (MENOR | MAYOR | MENORIGUAL | MAYORIGUAL) expresion #ExprRelacional
                | expresion (IGUAL | DIFERENTE) expresion #ExprIgualdad
                | expresion AND expresion #ExprAnd
                | expresion OR expresion #ExprOr
                | <assoc=right> expresion INTERROGACION expresion DOSPUNTOS expresion #ExprTernaria
                | NEW tipoBase (CORCHETE_IZQ expresion CORCHETE_DER)+ #ExprNuevoArreglo
                | NEW ID PAREN_IZQ listaArgumentos? PAREN_DER #ExprNuevoObjeto
                | READLN PAREN_IZQ PAREN_DER #ExprLeer
                | ID PAREN_IZQ listaArgumentos? PAREN_DER #ExprLlamadaFuncion
                | PAREN_IZQ expresion PAREN_DER #ExprParentesis
                | THIS #ExprThis
                | literal #ExprLiteral
                | ID #ExprIdentificador;

        listaArgumentos: expresion (COMA expresion)*;

        literal: DOUBLE_LIT #LitDouble
                | ENTERO #LitEntero
                | CADENA #LitCadena
                | CARACTER #LitCaracter
                | TRUE #LitTrue
                | FALSE #LitFalse
                | NULL #LitNull;

// LEXER
    // ANOTACION
        ANOTACION_OVERRIDE: '@Override';

    // PALABRAS RESERVADAS
        // Generales
            PACKAGE: 'package';
            IMPORT: 'import';
            CLASS: 'class';
            EXTENDS: 'extends';
            PUBLIC: 'public';
            PRIVATE: 'private';
            PROTECTED: 'protected';
            NEW: 'new';
            THIS: 'this';
            VOID: 'void';
            RETURN: 'return';

        // Tipos primitivos y String
            TIPO_INT: 'int';
            TIPO_DOUBLE: 'double';
            TIPO_CHAR: 'char';
            TIPO_BOOLEAN: 'boolean';
            TIPO_STRING: 'String';

        // Literales reservados
            TRUE: 'true';
            FALSE: 'false';
            NULL: 'null';

        // Control de flujo
            IF: 'if';
            ELSE: 'else';
            SWITCH: 'switch';
            CASE: 'case';
            DEFAULT: 'default';
            FOR: 'for';
            WHILE: 'while';
            DO: 'do';
            BREAK: 'break';
            CONTINUE: 'continue';

        // Funciones especiales
            PRINTLN: 'println';
            PRINT: 'print';
            READLN: 'readln';

    // OPERADORES
        // Compuestos
            ASIG_MAS: '+=';
            ASIG_MENOS: '-=';
            ASIG_MULT: '*=';
            ASIG_DIV: '/=';
            ASIG_MOD: '%=';
            MENORIGUAL: '<=';
            MAYORIGUAL: '>=';
            IGUAL: '==';
            DIFERENTE: '!=';
            AND: '&&';
            OR: '||';
            INCREMENTO: '++';
            DECREMENTO: '--';

        // Simples y delimitadores
            MAS: '+';
            MENOS: '-';
            MULT: '*';
            DIV: '/';
            MOD: '%';
            ASIG: '=';
            MENOR: '<';
            MAYOR: '>';
            NOT: '!';
            INTERROGACION: '?';

            PAREN_IZQ: '(';
            PAREN_DER: ')';
            LLAVE_IZQ: '{';
            LLAVE_DER: '}';
            CORCHETE_IZQ: '[';
            CORCHETE_DER: ']';
            COMA: ',';
            PUNTO: '.';
            DOSPUNTOS: ':';
            PUNTOCOMA: ';';

    // LITERALES E IDENTIFICADORES
        DOUBLE_LIT: [0-9]+ '.' [0-9]+;
        ENTERO: [0-9]+;
        CADENA: '"' ( '\\' . | ~["\\\r\n] )* '"';
        CARACTER: '\'' ( '\\' . | ~['\\\r\n] ) '\'';
        ID: [a-zA-Z_][a-zA-Z0-9_]*;

    // COMENTARIOS Y ESPACIOS
        COMENTARIO_LINEA: '//' ~[\r\n]* -> channel(HIDDEN);
        COMENTARIO_BLOQUE: '/*' .*? '*/' -> channel(HIDDEN);
        ESPACIOS: [ \t\r\n]+ -> skip;