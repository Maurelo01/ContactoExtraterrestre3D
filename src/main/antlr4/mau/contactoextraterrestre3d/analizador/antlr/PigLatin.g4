grammar PigLatin;

// PARSER
    programa: importacion* seccionVariables? seccionPrincipal EOF;

    // Secciones
        importacion: IMPORT ID (PUNTO ID)+ PUNTO_COMA;
        seccionVariables: VARIABILES MAYOR declaracionGlobal*;
        declaracionGlobal: declaracionVariable
                | declaracionArreglo;
        seccionPrincipal: MAIOR MAYOR sentencia* FINIS PUNTO_COMA;

    // Declaraciones
        declaracionVariable: ESTO ID DOS_PUNTOS expresionNovus (DOS_PUNTOS ID)? PUNTO_COMA #DeclObjetoNovus
                | ESTO ID DOS_PUNTOS? NULO DOS_PUNTOS ID PUNTO_COMA #DeclObjetoNulo
                | ESTO ID DOS_PUNTOS? tipoDato valorInicial? PUNTO_COMA #DeclVariableSimple;

        valorInicial: inicializadorLlaves
                | expresion;

        declaracionArreglo: SERIES ID (CORCHETE_IZQ expresion CORCHETE_DER)+ DOS_PUNTOS tipoDato inicializadorLlaves? PUNTO_COMA;

        inicializadorLlaves: LLAVE_IZQ (elementoInicializador (COMA elementoInicializador)*)? LLAVE_DER;

        elementoInicializador: inicializadorLlaves
                | expresion;

    // Tipos
        tipoDato: NUMERUS #TipoNumerus
                | DECIMALIS #TipoDecimalis
                | TEXTUM #TipoTextum
                | LITTERA #TipoLittera
                | BOOL #TipoBool
                | ID #TipoUsuario;

    // Sentencias
        bloque: LLAVE_IZQ sentencia* LLAVE_DER;

        sentencia: declaracionVariable
                | declaracionArreglo
                | sentenciaSi
                | sentenciaDum
                | sentenciaFacere
                | sentenciaPer
                | sentenciaSalida
                | sentenciaLectura
                | sentenciaControlCiclo
                | sentenciaAsignacion
                | sentenciaIncremento
                | sentenciaLlamada;

    // Condicionales
        sentenciaSi: SI PAREN_IZQ expresion PAREN_DER bloque (ALITER PAREN_IZQ expresion PAREN_DER bloque)* (ALITER bloque)?;

    // Bucles
        sentenciaDum: DUM PAREN_IZQ expresion PAREN_DER bloque;
        sentenciaFacere: FACERE bloque DUM PAREN_IZQ expresion PAREN_DER PUNTO_COMA;
        sentenciaPer: PER PAREN_IZQ inicioPer? PUNTO_COMA expresion? PUNTO_COMA actualizacionPer? PAREN_DER bloque;

        inicioPer: ESTO ID DOS_PUNTOS? tipoDato expresion? #InicioPerDeclaracion
                | destinoAsignacion ASIG expresion #InicioPerAsignacion;

        actualizacionPer: destinoAsignacion (INC | DEC) #ActPerIncDec
                | destinoAsignacion ASIG expresion #ActPerAsignacion;

        sentenciaControlCiclo: PERGE PUNTO_COMA #SentenciaPerge
                | INTERRUMPE PUNTO_COMA #SentenciaInterrumpe;

    // Entrada, salida, asignacion y llamadas
        sentenciaSalida: (SALIDA expresion)+ PUNTO_COMA;
        sentenciaLectura: destinoAsignacion? ENTRADA PUNTO_COMA;
        sentenciaAsignacion: destinoAsignacion ASIG expresion PUNTO_COMA;
        sentenciaIncremento: destinoAsignacion (INC | DEC) PUNTO_COMA;
        sentenciaLlamada: llamadaSentencia PUNTO_COMA;

        llamadaSentencia: ID PAREN_IZQ listaArgumentos? PAREN_DER
                | objetoBase (PUNTO ID PAREN_IZQ listaArgumentos? PAREN_DER | PUNTO ID | CORCHETE_IZQ expresion CORCHETE_DER)* PUNTO ID PAREN_IZQ listaArgumentos? PAREN_DER;

        objetoBase: ID PAREN_IZQ listaArgumentos? PAREN_DER
                | expresionNovus
                | PAREN_IZQ expresion PAREN_DER
                | ID;

        destinoAsignacion: ID (CORCHETE_IZQ expresion CORCHETE_DER | PUNTO ID)*;

    // Expresiones
        expresion: expresion PUNTO ID PAREN_IZQ listaArgumentos? PAREN_DER #ExprLlamadaMetodo
                | expresion CORCHETE_IZQ expresion CORCHETE_DER #ExprAccesoArreglo
                | expresion PUNTO ID #ExprAccesoMiembro
                | expresion (INC | DEC) #ExprPostfijo
                | (NOT | MENOS | MAS) expresion #ExprUnaria
                | expresion (MULT | DIV | MOD) expresion #ExprMultiplicativa
                | expresion (MAS | MENOS) expresion #ExprAditiva
                | expresion (MENOR | MAYOR | MENOR_IGUAL | MAYOR_IGUAL) expresion #ExprRelacional
                | expresion (IGUAL | DIFERENTE) expresion #ExprIgualdad
                | expresion AND expresion #ExprAnd
                | expresion OR expresion #ExprOr
                | ID PAREN_IZQ listaArgumentos? PAREN_DER #ExprLlamadaFuncion
                | expresionNovus #ExprCreacionObjeto
                | PAREN_IZQ expresion PAREN_DER #ExprParentesis
                | literal #ExprLiteral
                | ID #ExprIdentificador;

        expresionNovus: NOVUS ID PAREN_IZQ listaArgumentos? PAREN_DER;
        listaArgumentos: expresion (COMA expresion)*;

        literal: DECIMAL #LitDecimal
                | ENTERO #LitEntero
                | CADENA #LitCadena
                | CARACTER #LitCaracter
                | VERUM #LitVerum
                | FALSUS #LitFalsus
                | NULO #LitNulo;

// LEXER
    // PALABRAS RESERVADAS
        // Secciones
            IMPORT: 'import';
            VARIABILES: 'VARIABILES';
            MAIOR: 'MAIOR';
            FINIS: 'FINIS';

        // Declaraciones
            ESTO: 'esto';
            SERIES: 'series';
            NOVUS: 'novus';
            NULO: 'null';

        // Tipos de datos
            NUMERUS: 'numerus';
            DECIMALIS: 'decimalis';
            TEXTUM: 'textum';
            LITTERA: 'littera';
            BOOL: 'bool';

        // Booleano
            VERUM: 'verum';
            FALSUS: 'falsus';

        // Control de flujo
            SI: 'si';
            ALITER: 'aliter';
            DUM: 'dum';
            FACERE: 'facere';
            PER: 'per';
            PERGE: 'perge';
            INTERRUMPE: 'interrumpe';

    // OPERADORES
        // Compuestos
            SALIDA: '>>';
            ENTRADA: '<<';
            MENOR_IGUAL: '<=';
            MAYOR_IGUAL: '>=';
            IGUAL: '==';
            DIFERENTE: '!=';
            AND: '&&';
            OR: '||';
            INC: '++';
            DEC: '--';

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

            PAREN_IZQ: '(';
            PAREN_DER: ')';
            LLAVE_IZQ: '{';
            LLAVE_DER: '}';
            CORCHETE_IZQ: '[';
            CORCHETE_DER: ']';
            COMA: ',';
            PUNTO: '.';
            DOS_PUNTOS: ':';
            PUNTO_COMA: ';';

    // LITERALES E IDENTIFICADORES
        DECIMAL: [0-9]+ '.' [0-9]+;
        ENTERO: [0-9]+;
        CADENA: '"' ( '\\' . | ~["\\\r\n] )* '"';
        CARACTER: '\'' ( '\\' . | ~['\\\r\n] ) '\'';
        ID: [a-zA-Z_][a-zA-Z0-9_]*;

    // COMENTARIOS Y ESPACIOS
        COMENTARIO_LINEA: '//' ~[\r\n]* -> channel(HIDDEN);
        COMENTARIO_BLOQUE: '/*' .*? '*/' -> channel(HIDDEN);
        ESPACIOS: [ \t\r\n]+ -> skip;