/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package compilateur.lexical;

/**
 *
 * @author pc
 */

import java.util.Vector;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import compilateur.lexical.TokenType;
import compilateur.lexical.Token;
import java.util.Map;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.IOException;

public class Lexer {
    
    private String source;
    private int position;
    private int ligne;
    private int colonne;
    
    
     private static final Map<String, TokenType> KEYWORDS = Map.ofEntries(
                Map.entry("try", TokenType.TRY),
                Map.entry("catch", TokenType.CATCH),
                Map.entry("Exception", TokenType.EXCEPTION),
                Map.entry("int", TokenType.INT),
                Map.entry("float", TokenType.FLOAT),
                Map.entry("double", TokenType.DOUBLE),
                Map.entry("long", TokenType.LONG),
                Map.entry("String", TokenType.STRING),
                Map.entry("char", TokenType.CHAR),
                Map.entry("boolean", TokenType.BOOLEAN),
                Map.entry("true", TokenType.TRUE),
                Map.entry("false", TokenType.FALSE),
                Map.entry("class", TokenType.CLASS),
                Map.entry("public", TokenType.PUBLIC),
                Map.entry("static", TokenType.STATIC),
                Map.entry("void", TokenType.VOID),
                Map.entry("main", TokenType.MAIN),
                Map.entry("if", TokenType.IF),
                Map.entry("else", TokenType.ELSE),
                Map.entry("while", TokenType.WHILE),
                Map.entry("do", TokenType.DO),
                Map.entry("for", TokenType.FOR),
                Map.entry("switch", TokenType.SWITCH),
                Map.entry("case", TokenType.CASE),
                Map.entry("default", TokenType.DEFAULT),
                Map.entry("break", TokenType.BREAK),
                Map.entry("continue", TokenType.CONTINUE),
                Map.entry("forEach", TokenType.FOREACH),
                Map.entry("return", TokenType.RETURN),
                Map.entry("Mouhoubi", TokenType.MOUHOUBI),
                Map.entry("Sofia", TokenType.SOFIA),
                Map.entry("finally", TokenType.FINALLY),
                Map.entry("System", TokenType.SYSTEM),
                Map.entry("out", TokenType.OUT),
                Map.entry("println", TokenType.PRINTLN),
                Map.entry("IOException", TokenType.IO_EXCEPTION),
                Map.entry("FileNotFoundException", TokenType.FILE_NOT_FOUND_EXCEPTION),
                Map.entry("EOFException", TokenType.EOF_EXCEPTION),
                Map.entry("InterruptedException", TokenType.INTERRUPTED_EXCEPTION),
                Map.entry("IllegalMonitorStateException", TokenType.ILLEGAL_MONITOR_STATE_EXCEPTION),
                Map.entry("ExecutionException", TokenType.EXECUTION_EXCEPTION),
                Map.entry("TimeoutException", TokenType.TIMEOUT_EXCEPTION),
                Map.entry("MalformedURLException", TokenType.MALFORMED_URL_EXCEPTION),
                Map.entry("UnknownHostException", TokenType.UNKNOWN_HOST_EXCEPTION),
                Map.entry("SocketException", TokenType.SOCKET_EXCEPTION),
                Map.entry("NullPointerException", TokenType.NULL_POINTER_EXCEPTION),
                Map.entry("ArrayIndexOutOfBoundsException", TokenType.ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION),
                Map.entry("ClassCastException", TokenType.CLASS_CAST_EXCEPTION),
                Map.entry("IllegalArgumentException", TokenType.ILLEGAL_ARGUMENT_EXCEPTION),
                Map.entry("IllegalStateException", TokenType.ILLEGAL_STATE_EXCEPTION),
                Map.entry("NumberFormatException", TokenType.NUMBER_FORMAT_EXCEPTION),
                Map.entry("ClassNotFoundException", TokenType.CLASS_NOT_FOUND_EXCEPTION),
                Map.entry("NoSuchMethodException", TokenType.NO_SUCH_METHOD_EXCEPTION),
                Map.entry("InvocationTargetException", TokenType.INVOCATION_TARGET_EXCEPTION),
                Map.entry("InstantiationException", TokenType.INSTANTIATION_EXCEPTION),
                Map.entry("IllegalAccessException", TokenType.ILLEGAL_ACCESS_EXCEPTION),
                Map.entry("SQLException", TokenType.SQL_EXCEPTION),
                Map.entry("SecurityException", TokenType.SECURITY_EXCEPTION),
                Map.entry("ParseException", TokenType.PARSE_EXCEPTION),
                Map.entry("ArithmeticException", TokenType.ARITHMETIC_EXCEPTION));
    
     
     private static final Map<String, TokenType> OPERATEURS = Map.ofEntries(
                Map.entry("+", TokenType.PLUS),
                Map.entry("-", TokenType.MOINS),
                Map.entry("*", TokenType.MULTIPLICATION),
                Map.entry("/", TokenType.DIVISION),
                Map.entry("=", TokenType.AFFECT),
                Map.entry("!=", TokenType.DIFFERENT),
                Map.entry("==", TokenType.EGAL),
                Map.entry("%", TokenType.MOD),
                Map.entry(">", TokenType.SUPERIEUR),
                Map.entry("<", TokenType.INFERIEUR),
                Map.entry(">=", TokenType.SUPERIEUR_EGAL),
                Map.entry("<=", TokenType.INFERIEUR_EGAL),
                Map.entry("++", TokenType.INCREMENTER),
                Map.entry("--", TokenType.DECREMENTER),
                Map.entry("||", TokenType.OU_LOGIQUE),
                Map.entry("&&", TokenType.ET_LOGIQUE));
     
     
     private static final Map<String, TokenType> SEPARATEURS = Map.ofEntries(
                Map.entry("{", TokenType.ACCOLADE_GAUCHE),
                Map.entry("}", TokenType.ACCOLADE_DROITE),
                Map.entry("(", TokenType.PAREN_GAUCHE),
                Map.entry(")", TokenType.PAREN_DROITE),
                Map.entry("[", TokenType.CROCHET_GAUCHE),
                Map.entry("]", TokenType.CROCHET_DROITE),
                Map.entry(",", TokenType.VIRGULE),
                Map.entry(";", TokenType.POINT_VIRGULE),
                Map.entry(":", TokenType.DEUX_POINTS),
                Map.entry(".", TokenType.POINT));
     
     
    private Vector<Token> tokens = new Vector<>();
    
    public Lexer(String source){
        this.source = source;
        this.position = 0;
        this.ligne = 1;
        this.colonne = 1;
    }
    
   
    // Constructeur pour lire un fichier
    public Lexer(String filePath, boolean fromFile) {
        try {
            if (fromFile) {
                this.source = new String(Files.readAllBytes(Paths.get(filePath)));
            } else {
                this.source = filePath; // si c'est juste du texte
            }
        } catch (IOException e) {
            // Affiche l'erreur et arrête le programme
            System.err.println("Erreur lors de la lecture du fichier : " + e.getMessage());
            this.source = ""; 
        }
        this.position = 0;
        this.ligne = 1;
        this.colonne = 1;
    }
    
    //GETTERS

    public String getSource() {
        return source;
    }

    public int getPosition() {
        return position;
    }

    public int getLigne() {
        return ligne;
    }

    public int getColonne() {
        return colonne;
    }

    public static Map<String, TokenType> getKEYWORDS() {
        return KEYWORDS;
    }

    public static Map<String, TokenType> getOPERATEURS() {
        return OPERATEURS;
    }

    public Vector<Token> getTokens() {
        return tokens;
    }
    
    
    
    // METHODE PRINCIPALE
    public void lire(){
        
        char c;
        String mot = "";
        
        // Séparateurs à un seul caractère
        List<Character> separators = new ArrayList<>(
            Arrays.asList(',', ';', '(', ')', '{', '}', '[', ']', ':')
        );
        
        // Séparateurs à deux caractères
        List<String> multiCharSeparators = Arrays.asList("==", "!=", "<=", ">=", 
                "++", "--", "||", "&&");
        
        while(position < source.length()){
            c = source.charAt(position);
            
            // Ignorer les commentaires
            if(c == '/' && position + 1 < source.length()){
                char next = source.charAt(position + 1);
                if(next == '/'){ // Commentaire sur une ligne
                    position += 2;
                    while(position < source.length() && source.charAt(position) != '\n'){
                        position++;
                    }
                    continue;
                } else if(next == '*'){ // Commentaire multi-lignes
                    position += 2;
                    while(position + 1 < source.length() &&
                          !(source.charAt(position) == '*' && source.charAt(position + 1) == '/')){
                        if(source.charAt(position) == '\n'){
                            ligne++;
                            colonne = 1;
                        }
                        position++;
                    }
                    position += 2; // sauter le "*/"
                    continue;
                }
            }
            //  ESPACE
            if(c == ' ' ){
                colonne++;
                if(!mot.isEmpty()){
                    addToken(mot, tokens);
                    mot = "";
                }
                position++;
                continue;
                
            // SAUT DE LIGNE OU TAB
            }else if(c == '\n' || c == '\t' ){
                ligne++;
                colonne = 1;
                if(!mot.isEmpty()){
                    addToken(mot, tokens);
                    mot = "";
                }
                position++;
                continue;
                
            // MULTI OPERATEURS
            }else if (position + 1 < source.length() &&
                multiCharSeparators.contains(source.substring(position, position + 2))){
                
                if(!mot.isEmpty()){
                        addToken(mot, tokens);
                        mot = "";
                }
                
                String multiSep = source.substring(position, position + 2);   
                addSeparatorToken(multiSep, tokens);
                
                colonne += 2;
                position += 2;
                continue;
                
            // OPERATEURS SIMPLES
            }else if (separators.contains(c)|| OPERATEURS.containsKey(String.valueOf(c))) {
                
                if(!mot.isEmpty()){
                        addToken(mot, tokens);
                        mot = "";
                }
                
                addSeparatorToken(String.valueOf(c), tokens);
                colonne++;
                position++;
                continue;
                
            // Chaînes
            } else if (c == '"') {
                if (!mot.isEmpty()) {
                    addToken(mot, tokens);
                    mot = "";
                }
                String strLiteral = lireString();
                tokens.add(new Token(TokenType.STRING_LITERAL, strLiteral, ligne, colonne));
                colonne += strLiteral.length() + 2; // +2 pour les guillemets
                continue;

            // Caractères
            } else if (c == '\'') {
                if (!mot.isEmpty()) {
                    addToken(mot, tokens);
                    mot = "";
                }
                String charLiteral = lireChar();
                tokens.add(new Token(TokenType.CHAR_LITERAL, charLiteral, ligne, colonne));
                colonne += charLiteral.length() + 2; // +2 pour les quotes
                continue;
                
            } else if (Character.isDigit(c)) {
                if (!mot.isEmpty()) {
                    addToken(mot, tokens);
                    mot = "";
                }
                String number = lireNombre();
                TokenType type = (number.contains(".")) ? TokenType.DOUBLE_LITERAL : TokenType.INTEGER_LITERAL;

                tokens.add(new Token(type, number, ligne, colonne));
                colonne += number.length();
                continue;
            
            }
            // Caractères inconnus ou non gérés
            else {
                // On autorise les lettres, chiffres et underscore pour les identifiants
                if (Character.isLetterOrDigit(c) || c == '_') {
                    mot += c;
                    colonne++;
                    position++;
                } else {
                    // CARACTÈRE ILLÉGAL → erreur lexicale
                    erreurLexicale("Caractère non autorisé : '" + c + "'");
                    colonne++;
                    position++;
                    // On ne l'ajoute pas au mot courant → on le consomme et on continue
                }
            }
        }
        // FIN DE FICHIER
                if(!mot.isEmpty()){
                        addToken(mot, tokens);    
                }
                    System.out.println("Vecteur de tous les tokens:");
                    System.out.println(tokens);
    }
            
    //Méthode pour ajouter des mots-clés et des identifiants
    private void addToken(String mot, Vector<Token> tokens){

        if(KEYWORDS.containsKey(mot)){
            Token t = new Token(KEYWORDS.get(mot), mot, ligne, colonne - mot.length());
            tokens.add(t);
            System.out.println("Mot-clé: " + mot);
        }else{
            Token t = new Token(TokenType.IDENTIFIER, mot, ligne, colonne - mot.length());
            tokens.add(t);
            System.out.println("Identifiant: " + mot);
            
        }
    }
   
    //Méthode pour ajouter des opérateurs et des séparateurs
    private void addSeparatorToken(String sep, Vector<Token> tokens){
        
        if(OPERATEURS.containsKey(sep)){
            Token t = new Token(OPERATEURS.get(sep), sep, ligne, colonne - sep.length() + 1);
            tokens.add(t);
            System.out.println("Opérateurs: " + sep);
        } else if(SEPARATEURS.containsKey(sep)){
            Token t = new Token(SEPARATEURS.get(sep), sep, ligne, colonne - sep.length() + 1);
            tokens.add(t);
            System.out.println("Séparateurs: " + sep);
        } else{
            Token t = new Token(TokenType.IDENTIFIER, sep, ligne, colonne - sep.length() + 1);
            tokens.add(t);
            System.out.println("Identifiants: " + sep);
        }
    }
    
    //Méthode pour ajouter des chaine de caractères
    private String lireString() {
        StringBuilder sb = new StringBuilder();
        position++; // sauter le "
        int debutLigne = ligne;
        int debutColonne = colonne;

        while (position < source.length() && source.charAt(position) != '"') {
            if (source.charAt(position) == '\n') {
                ligne++;
                colonne = 1;
            }
            sb.append(source.charAt(position));
            position++;
            colonne++;
        }

        if (position >= source.length()) {
            erreurLexicale("Chaîne de caractères non fermée (début à ligne " + debutLigne + ", colonne " + debutColonne + ")");
            return sb.toString(); // on retourne ce qu’on a lu
        }

        position++; // sauter le " fermant
        colonne++;
        return sb.toString();
    }

    //Méthode pour ajouter des caractères
    private String lireChar() {
        position++; // sauter le '

        if (position >= source.length()) {
            erreurLexicale("Caractère littéral non fermé");
            return "";
        }

        String contenu = String.valueOf(source.charAt(position));
        position++;
        colonne++;

        if (position >= source.length() || source.charAt(position) != '\'') {
            erreurLexicale("Caractère littéral mal formé ou non fermé (attendu un seul caractère)");
        } else {
            position++; // sauter le '
            colonne++;
        }
        return contenu;
    }
    
    //Méthode pour ajouter des nombres
    private String lireNombre() {
        StringBuilder sb = new StringBuilder();

        // Partie entière
        while (position < source.length() && Character.isDigit(source.charAt(position))) {
            sb.append(source.charAt(position));
            position++;
        }

        // Partie décimale
        if (position < source.length() && source.charAt(position) == '.') {
            sb.append('.');
            position++;

            while (position < source.length() && Character.isDigit(source.charAt(position))) {
                sb.append(source.charAt(position));
                position++;
            }
        }
        return sb.toString();
    }

    private void erreurLexicale(String message) {
        System.err.printf(" ERREUR LEXICALE [ligne %d, colonne %d] : %s%n", 
                ligne, colonne, message);
        // On continue quand même 
    }

}

    
     

