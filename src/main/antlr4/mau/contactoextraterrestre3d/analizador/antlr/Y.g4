grammar Y;

tokens {
    INDENT,
    DEDENT
}

// PARSER
    programa: seccionEstructuras? seccionFunciones EOF;

    // Secciones
        seccionEstructuras: SECCION_ESTRUCTURAS NUEVA_LINEA declaracionEstructura*;
        seccionFunciones: SECCION_FUNCIONES NUEVA_LINEA declaracionFuncion*;

    // Estructuras y Funciones
        declaracionEstructura: ESTRUCTURA ID DOSPUNTOS NUEVA_LINEA INDENT campoEstructura+ DEDENT;
        campoEstructura: tipoDato ID (CORCHETE_IZQ expresion CORCHETE_DER)* NUEVA_LINEA;

        declaracionFuncion: DEFINIR FUNCION? ID PAREN_IZQ listaParametros? PAREN_DER (FLECHA tipoDato)? DOSPUNTOS bloque;
        listaParametros: parametro (COMA parametro)*;

        parametro: (CORCHETE_IZQ CORCHETE_DER)+ tipoDato ID #ParamArreglo
                | LLAVE_IZQ LLAVE_DER ID ID #ParamEstructura
                | tipoDato ID #ParamPrimitivo;

    // Tipos
        tipoDato: TIPO_ENTERO #TipoEntero
                | TIPO_FLOTANTE #TipoFlotante
                | TIPO_CADENA #TipoCadena
                | TIPO_CARACTER #TipoCaracter
                | TIPO_BOOL #TipoBool
                | ID #TipoEstructura;

    // Bloques y Sentencias
        bloque: NUEVA_LINEA INDENT sentencia+ DEDENT;

        sentencia: declaracionEstructura
                | declaracionVariable
                | sentenciaSi
                | sentenciaElegir
                | sentenciaPara
                | sentenciaMientras
                | sentenciaHacer
                | sentenciaRetornar
                | sentenciaControlCiclo
                | sentenciaImprimir
                | sentenciaLeer
                | sentenciaAsignacion
                | sentenciaIncremento
                | sentenciaLlamada;

        declaracionVariable: tipoDato ID (CORCHETE_IZQ expresion CORCHETE_DER)* (ASIG valorInicial)? NUEVA_LINEA;

        valorInicial: inicializadorLlaves
                | expresion;

        inicializadorLlaves: LLAVE_IZQ (elementoInicializador (COMA elementoInicializador)*)? LLAVE_DER;

        elementoInicializador: inicializadorLlaves
                | expresion;

    // Condicionales
        sentenciaSi: SI PAREN_IZQ expresion PAREN_DER ENTONCES bloque (SINO PAREN_IZQ expresion PAREN_DER ENTONCES bloque)* (CONTRARIO bloque)?;

        sentenciaElegir: ELEGIR PAREN_IZQ expresion PAREN_DER DOSPUNTOS NUEVA_LINEA INDENT ramaCaso+ ramaSiempre? DEDENT;
        ramaCaso: CASO expresion DOSPUNTOS bloque;
        ramaSiempre: SIEMPRE DOSPUNTOS bloque;

    // Bucles y Control de Flujo
        sentenciaPara: PARA PAREN_IZQ inicioPara? PUNTOCOMA expresion? PUNTOCOMA actualizacionPara? PAREN_DER DOSPUNTOS bloque;

        inicioPara: tipoDato ID (ASIG expresion)? #InicioParaDeclaracion
                | destinoAsignacion ASIG expresion #InicioParaAsignacion;

        actualizacionPara: destinoAsignacion (INCREMENTO | DECREMENTO) #ActParaIncDec
                | destinoAsignacion ASIG expresion #ActParaAsignacion;

        sentenciaMientras: MIENTRAS PAREN_IZQ expresion PAREN_DER HACER bloque;
        sentenciaHacer: HACER DOSPUNTOS bloque MIENTRAS PAREN_IZQ expresion PAREN_DER NUEVA_LINEA;
        sentenciaRetornar: RETORNAR expresion? NUEVA_LINEA;

        sentenciaControlCiclo: CONTINUAR NUEVA_LINEA #SentenciaContinuar
                | ROMPER NUEVA_LINEA #SentenciaRomper;

    // Entrada, Salida, Asignacion y Llamadas
        sentenciaImprimir: IMPRIMIR PAREN_IZQ listaArgumentos? PAREN_DER NUEVA_LINEA;
        sentenciaLeer: LEER PAREN_IZQ PAREN_DER NUEVA_LINEA;
        sentenciaAsignacion: destinoAsignacion ASIG expresion NUEVA_LINEA;
        sentenciaIncremento: destinoAsignacion (INCREMENTO | DECREMENTO) NUEVA_LINEA;
        sentenciaLlamada: ID PAREN_IZQ listaArgumentos? PAREN_DER NUEVA_LINEA;

        destinoAsignacion: ID (CORCHETE_IZQ expresion CORCHETE_DER | PUNTO ID)*;

    // Expresiones
        expresion: expresion CORCHETE_IZQ expresion CORCHETE_DER #ExprAccesoArreglo
                | expresion PUNTO ID #ExprAccesoMiembro
                | expresion (INCREMENTO | DECREMENTO) #ExprPostfijo
                | (NOT | MENOS | MAS) expresion #ExprUnaria
                | expresion (MULT | DIV | MOD) expresion #ExprMultiplicativa
                | expresion (MAS | MENOS) expresion #ExprAditiva
                | expresion (MENOR | MAYOR | MENORIGUAL | MAYORIGUAL) expresion #ExprRelacional
                | expresion (IGUAL | DIFERENTE) expresion #ExprIgualdad
                | expresion AND expresion #ExprAnd
                | expresion OR expresion #ExprOr
                | LEER PAREN_IZQ PAREN_DER #ExprLeer
                | ID PAREN_IZQ listaArgumentos? PAREN_DER #ExprLlamadaFuncion
                | PAREN_IZQ expresion PAREN_DER #ExprParentesis
                | literal #ExprLiteral
                | ID #ExprIdentificador;

        listaArgumentos: expresion (COMA expresion)*;

        literal: FLOTANTE #LitFlotante
                | ENTERO #LitEntero
                | CADENA #LitCadena
                | CARACTER #LitCaracter
                | VERDADERO #LitVerdadero
                | FALSO #LitFalso;

// LEXER
    // SECCIONES
        SECCION_ESTRUCTURAS: '%estructuras';
        SECCION_FUNCIONES: '%funciones';

    // PALABRAS RESERVADAS
        // Estructuras y funciones
            ESTRUCTURA: 'estructura';
            DEFINIR: 'definir';
            FUNCION: 'funcion';
            RETORNAR: 'retornar';

        // Tipos de datos
            TIPO_ENTERO: 'entero';
            TIPO_FLOTANTE: 'flotante';
            TIPO_CADENA: 'cadena';
            TIPO_CARACTER: 'caracter';
            TIPO_BOOL: 'bool';

        // Booleano
            VERDADERO: 'verdadero';
            FALSO: 'falso';

        // Condicionales
            SI: 'si';
            ENTONCES: 'entonces';
            SINO: 'sino';
            CONTRARIO: 'contrario';

            ELEGIR: 'elegir';
            CASO: 'caso';
            SIEMPRE: 'siempre';

        // Bucles y control de flujo
            PARA: 'para';
            MIENTRAS: 'mientras';
            HACER: 'hacer';
            CONTINUAR: 'continuar';
            ROMPER: 'romper';

        // Entrada y salida
            IMPRIMIR: 'imprimir';
            LEER: 'leer';

    // OPERADORES
        // Compuestos
            FLECHA: '->';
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
        FLOTANTE: [0-9]+ '.' [0-9]+;
        ENTERO: [0-9]+;
        CADENA: '"' ( '\\' . | ~["\\\r\n] )* '"';
        CARACTER: '\'' ( '\\' . | ~['\\\r\n] ) '\'';
        ID: [a-zA-Z_][a-zA-Z0-9_]*;

    // SALTOS DE LINEA, COMENTARIOS Y ESPACIOS
        NUEVA_LINEA: ('\r'? '\n' | '\r') [ \t]*;
        COMENTARIO_LINEA: '//' ~[\r\n]* -> channel(HIDDEN);
        COMENTARIO_BLOQUE: '/*' .*? '*/' -> channel(HIDDEN);
        ESPACIOS: [ \t]+ -> skip;