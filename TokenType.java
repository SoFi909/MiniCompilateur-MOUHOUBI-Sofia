/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package compilateur.lexical;

/**
 *
 * @author pc
 */
public enum TokenType {
    
    // Mots_Clé
    CLASS, PUBLIC, STATIC, VOID, MAIN, INT, FLOAT, LONG, BOOLEAN, DOUBLE, STRING, CHAR, FOR, 
    IF, ELSE, WHILE, DO, SWITCH, CASE, DEFAULT, BREAK, CONTINUE, FOREACH, TRY, CATCH,
    EXCEPTION,FINALLY, RETURN, MOUHOUBI, SOFIA,SYSTEM,OUT,PRINTLN,
    // --- Exceptions liées aux entrées/sorties ---
    IO_EXCEPTION,
    FILE_NOT_FOUND_EXCEPTION,
    EOF_EXCEPTION,

    // --- Exceptions liées aux threads et à la concurrence ---
    INTERRUPTED_EXCEPTION,
    ILLEGAL_MONITOR_STATE_EXCEPTION,
    EXECUTION_EXCEPTION,
    TIMEOUT_EXCEPTION,

    // --- Exceptions liées au réseau ---
    MALFORMED_URL_EXCEPTION,
    UNKNOWN_HOST_EXCEPTION,
    SOCKET_EXCEPTION,

    // --- Exceptions liées au runtime (unchecked) ---
    NULL_POINTER_EXCEPTION,
    ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION,
    ARITHMETIC_EXCEPTION,
    CLASS_CAST_EXCEPTION,
    ILLEGAL_ARGUMENT_EXCEPTION,
    ILLEGAL_STATE_EXCEPTION,
    NUMBER_FORMAT_EXCEPTION,

    // --- Exceptions liées à la réflexion ---
    CLASS_NOT_FOUND_EXCEPTION,
    NO_SUCH_METHOD_EXCEPTION,
    INVOCATION_TARGET_EXCEPTION,
    INSTANTIATION_EXCEPTION,
    ILLEGAL_ACCESS_EXCEPTION,

    // --- Exceptions SQL ---
    SQL_EXCEPTION,

    // --- Exceptions liées à la sécurité ---
    SECURITY_EXCEPTION,

    // --- Exceptions liées à l’input utilisateur ---
    PARSE_EXCEPTION,
    
    // Opérateurs
    PLUS, MOINS, MULTIPLICATION, DIVISION, EGAL, DIFFERENT,  AFFECT, MOD, SUPERIEUR, 
    INFERIEUR,SUPERIEUR_EGAL, INFERIEUR_EGAL, INCREMENTER, DECREMENTER, ET_LOGIQUE, OU_LOGIQUE, 
    
    // Délimiteurs
    ACCOLADE_GAUCHE, ACCOLADE_DROITE, PAREN_GAUCHE, PAREN_DROITE, CROCHET_GAUCHE, 
    CROCHET_DROITE, VIRGULE,POINT_VIRGULE, POINT, DEUX_POINTS,
    
    // Littéraux
    IDENTIFIER, INTEGER_LITERAL, STRING_LITERAL, BOOLEAN_LITERAL, DOUBLE_LITERAL, FLOAT_LITERAL,
    LONG_LITERAL, CHAR_LITERAL, NULL, TRUE, FALSE,
    
    // FIN #
    EOF,

    FIN_DE_FICHIER
    
}
