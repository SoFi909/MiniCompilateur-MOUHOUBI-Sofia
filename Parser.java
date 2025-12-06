/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package compilateur.syntaxique;


import compilateur.lexical.Token;
import compilateur.lexical.TokenType;
import java.util.Vector;
import java.util.List;
import java.util.Set;
/**
 *
 * @author pc
 */
public class Parser {
    private Vector<Token> tokens;
    private int position;
    
    //Liste des types
    private final List<TokenType> types = List.of(
    TokenType.INT, TokenType.DOUBLE, TokenType.STRING,
    TokenType.FLOAT, TokenType.LONG, TokenType.CHAR,
    TokenType.BOOLEAN);
    
    //Liste des symboles de relation
    private final List<TokenType> relationSymbol = List.of(
    TokenType.EGAL, TokenType.DIFFERENT, TokenType.SUPERIEUR,
    TokenType.SUPERIEUR_EGAL, TokenType.INFERIEUR, TokenType.INFERIEUR_EGAL);
    
    private static final Set<TokenType> EXCEPTION_TYPES = Set.of(
        TokenType.EXCEPTION,
        TokenType.IO_EXCEPTION,
        TokenType.FILE_NOT_FOUND_EXCEPTION,
        TokenType.EOF_EXCEPTION,
        TokenType.INTERRUPTED_EXCEPTION,
        TokenType.ILLEGAL_MONITOR_STATE_EXCEPTION,
        TokenType.EXECUTION_EXCEPTION,
        TokenType.TIMEOUT_EXCEPTION,
        TokenType.MALFORMED_URL_EXCEPTION,
        TokenType.UNKNOWN_HOST_EXCEPTION,
        TokenType.SOCKET_EXCEPTION,
        TokenType.NULL_POINTER_EXCEPTION,
        TokenType.ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION,
        TokenType.ARITHMETIC_EXCEPTION,
        TokenType.CLASS_CAST_EXCEPTION,
        TokenType.ILLEGAL_ARGUMENT_EXCEPTION,
        TokenType.ILLEGAL_STATE_EXCEPTION,
        TokenType.NUMBER_FORMAT_EXCEPTION,
        TokenType.CLASS_NOT_FOUND_EXCEPTION,
        TokenType.NO_SUCH_METHOD_EXCEPTION,
        TokenType.INVOCATION_TARGET_EXCEPTION,
        TokenType.INSTANTIATION_EXCEPTION,
        TokenType.ILLEGAL_ACCESS_EXCEPTION,
        TokenType.SQL_EXCEPTION,
        TokenType.SECURITY_EXCEPTION,
        TokenType.PARSE_EXCEPTION
    );

    public Parser(Vector<Token> tokens){
        this.tokens = tokens;
        this.position = 0;
    }
    
    private Token currentToken() {
        return tokens.get(position);
    }

    
    private boolean erreur;

    // La méthode parse()
    public void parse() {
            tokens.add(new Token(TokenType.EOF, "#", -1, -1));
            erreur = false;
        try {
            programme();
            
            if (!erreur && currentToken().getType() == TokenType.EOF &&
            position == tokens.size() - 1) {
                System.out.println("Code accepté !");
            } else {
                System.err.println("Code non accepté : tokens restants !");
            }
        } catch (Exception e) {
            System.err.println("Erreur SYNTAXIQUE inattendue dans parse(): " + e.getMessage());
            erreur = true;
            resynchroniser();
        }
    }

    //programme()
    public void programme() {
        try{
            if (currentToken().getType() == TokenType.PUBLIC){
                position++;
                if(currentToken().getType() == TokenType.CLASS) {
                    position++;
                    if(currentToken().getType() == TokenType.IDENTIFIER) {
                        position++;
                        classeBody(); 
                    } else {
                        System.err.println("ERREUR SYNTAXIQUE: Identifiant attendu! ligne: "
                        + currentToken().getLigne() +  ", colonne: " + currentToken().getColonne());
                        erreur = true;
                    }
                } else {
                    System.err.println("ERREUR SYNTAXIQUE: Mot cle 'class' attendue! ligne: "
                        + currentToken().getLigne() +  ", colonne: " + currentToken().getColonne());
                    erreur = true;
                }
            } else{
                System.err.println("ERREUR SYNTAXIQUE: Mot cle 'public' attendue! ligne: "
                    + currentToken().getLigne() +  ", colonne: " + currentToken().getColonne());
                erreur = true;
            }
        }catch (Exception e) {
            System.err.println("Erreur SYNTAXIQUE inattendue dans programme(): " + e.getMessage());
            erreur = true;
            resynchroniser();
       }
    }
    
    //classeBody()
    public void classeBody(){
        try{
            if(currentToken().getType() == TokenType.ACCOLADE_GAUCHE){
                position++;
                methodeDecl();
                if(currentToken().getType() == TokenType.ACCOLADE_DROITE){
                    position++;
                }else{
                    System.err.println("ERREUR SYNTAXIQUE: Accolade fermante '}' attendu! ligne: "
                        + currentToken().getLigne() +  ", colonne: " + currentToken().getColonne());
                    erreur = true;
                }
            }else{
                System.err.println("ERREUR SYNTAXIQUE: Accolade ouvrante '{' attendue! ligne: "
                        + currentToken().getLigne() +  ", colonne: " + currentToken().getColonne());
            }
        } catch (Exception e) {
            System.err.println("Erreur SYNTAXIQUE inattendue dans classBody(): " + e.getMessage());
            erreur = true;
            resynchroniser();
       }
    }
    
    //methodeDecl()
    public void methodeDecl(){
        try{
            if(currentToken().getType() == TokenType.PUBLIC){
                position++;
                if(currentToken().getType() == TokenType.STATIC){
                    position++;
                    if(currentToken().getType() == TokenType.VOID){
                        position++;
                            if(currentToken().getType() == TokenType.MAIN){
                            position++;
                            if(currentToken().getType() == TokenType.PAREN_GAUCHE){
                                position++;
                                if(currentToken().getType() == TokenType.STRING){
                                    position++;
                                    if(currentToken().getType() == TokenType.CROCHET_GAUCHE){
                                        position++;
                                        if(currentToken().getType() == TokenType.CROCHET_DROITE){
                                            position++;
                                            if(currentToken().getType() == TokenType.IDENTIFIER){
                                                position++;
                                                if(currentToken().getType() == TokenType.PAREN_DROITE){
                                                    position++;
                                                    bloc();
                                                }else{
                                                    System.err.println("ERREUR SYNTAXIQUE: Parenthese fermante ')' attendu! ligne: "
                                                        + currentToken().getLigne() +  ", colonne: " + currentToken().getColonne());
                                                    erreur = true;
                                                }
                                            }else{
                                                System.err.println("ERREUR SYNTAXIQUE: Identifient attendu! ligne: "
                                                    + currentToken().getLigne() +  ", colonne: " + currentToken().getColonne());
                                                erreur = true;
                                            }
                                        }else{
                                            System.err.println("ERREUR SYNTAXIQUE: Crochet fermant ']' attendu! ligne: "
                                                + currentToken().getLigne() +  ", colonne: " + currentToken().getColonne());
                                            erreur = true;
                                        }
                                    }else{
                                        System.err.println("ERREUR SYNTAXIQUE: Crochet ouvrant '[' attendu! ligne: "
                                            + currentToken().getLigne() +  ", colonne: " + currentToken().getColonne());
                                        erreur = true;
                                    }
                                }else{
                                    System.err.println("ERREUR SYNTAXIQUE: Mot cle 'String' attendu! ligne: "
                                        + currentToken().getLigne() +  ", colonne: " + currentToken().getColonne());
                                    erreur = true;
                                }
                            }else{
                                System.err.println("ERREUR SYNTAXIQUE: Parenthese ouvrante '(' attendu! ligne: "
                                     + currentToken().getLigne() +  ", colonne: " + currentToken().getColonne());
                                erreur = true;
                            }
                        }else{
                            System.err.println("ERREUR SYNTAXIQUE: Mot cle 'main' attendu! ligne: "
                                + currentToken().getLigne() +  ", colonne: " + currentToken().getColonne());
                            erreur = true;
                        }
                    }else{
                        System.err.println("ERREUR SYNTAXIQUE: Mot cle 'void' attendu! ligne: "
                            + currentToken().getLigne() +  ", colonne: " + currentToken().getColonne());
                        erreur = true;
                    }
                }else{
                    System.err.println("ERREUR SYNTAXIQUE: Mot cle 'static' attendu! ligne: "
                        + currentToken().getLigne() +  ", colonne: " + currentToken().getColonne());
                    erreur = true;
                }
            }else{
                System.err.println("ERREUR SYNTAXIQUE: Mot cle 'public' attendu! ligne: "
                    + currentToken().getLigne() +  ", colonne: " + currentToken().getColonne());
                erreur = true;
            }          
        } catch (Exception e) {
            System.err.println("Erreur SYNTAXIQUE inattendue dans methodeDecl(): " + e.getMessage());
            erreur = true;
            resynchroniser();
       }
    }
    
    //bloc()
    public void bloc(){
        try{
            if (currentToken() == null) {
                System.err.println("ERREUR SYNTAXIQUE: Fin de fichier inattendue, '}' attendu!");
                erreur = true;
                return;
            }
            if(currentToken().getType() == TokenType.ACCOLADE_GAUCHE){
                position++;
                statementList();
                
                if (currentToken().getType() == TokenType.ACCOLADE_DROITE) {
                    position++;
                } else {
                    System.err.println("ERREUR SYNTAXIQUE: Accolade fermante '}' attendu après bloc ! ligne: "
                        + currentToken().getLigne() + ", colonne: " + currentToken().getColonne());
                    erreur = true;
                    // On resynchronise pour ne pas bloquer
                    resynchroniser();
                }
            }else{
                System.err.println("ERREUR SYNTAXIQUE: Accolade ouvrante '{' attendue! ligne: "
                    + currentToken().getLigne() +  ", colonne: " + currentToken().getColonne());
                erreur = true;
            }
        } catch (Exception e) {
            System.err.println("Erreur SYNTAXIQUE inattendue dans bloc(): " + e.getMessage());
            erreur = true;
            resynchroniser();
       }
    }
    
    //statementList()
    public void statementList(){
        
        while (statementStart()) {
            statement();
        }
        
    }
    
   // statementStart()
    private boolean statementStart() {
        if (position >= tokens.size()) return false;

        TokenType t = currentToken().getType();
        return types.contains(t) ||
               t == TokenType.IF ||
               t == TokenType.TRY ||
               t == TokenType.IDENTIFIER ||
               t == TokenType.INCREMENTER ||
               t == TokenType.DECREMENTER ||
               t == TokenType.ACCOLADE_GAUCHE ||
               // Les instructions qu’on ignore mais qu’on doit quand même reconnaître pour les sauter
               t == TokenType.FOR ||
               t == TokenType.WHILE ||
               t == TokenType.DO ||
               t == TokenType.SWITCH ||
               t == TokenType.BREAK ||
               t == TokenType.CONTINUE ||
               t == TokenType.RETURN ||
               t == TokenType.CATCH ||     
               t == TokenType.FINALLY; 
    }

    //statement()
    public void statement() {
        if (position >= tokens.size()) return;

        // === Instructions que mon parser ANALYSE vraiment ===
        
        // DECLARATION
        if (types.contains(currentToken().getType())) {
            declarationStatement();
        }
        
        // IF
        else if (currentToken().getType() == TokenType.IF) {
            ifStatement();
        }
        
        // TRY
        else if (currentToken().getType() == TokenType.TRY) {
            tryCatchStatement();
        }
        
        // catch ou finally isolés : erreur claire
        else if (currentToken().getType() == TokenType.CATCH ||
                currentToken().getType() == TokenType.FINALLY) {
            System.err.printf("ERREUR SYNTAXIQUE: 'catch' ou 'finally' sans 'try' préalable! ligne %d, colonne %d%n",
                               currentToken().getLigne(), currentToken().getColonne());
            erreur = true;
            resynchroniserSurTryCatchFinally();
        }
        
        // AFFECTATION OU INCREMENTATION/DECREMENTATION
        else if (currentToken().getType() == TokenType.IDENTIFIER) {
            // Regarde le token suivant pour décider
            if (position + 1 < tokens.size()) {
                TokenType next = tokens.get(position + 1).getType();
                if (next == TokenType.AFFECT) {
                    assignmentStatement();
                } else if (next == TokenType.INCREMENTER || next == TokenType.DECREMENTER) {
                    IncDecStatement();
                } else {
                    ignorerInstructionComplete(); // cas bizarre 
                }
            }
        }
        // INCREMENTATION/DECREMENTATION
        else if (currentToken().getType() == TokenType.INCREMENTER || 
                currentToken().getType() == TokenType.DECREMENTER) {
            IncDecStatement();
        }
        
        // BLOC
        else if (currentToken().getType() == TokenType.ACCOLADE_GAUCHE) {
            bloc();
        }

        
        // === Instructions à IGNORER (for, while, switch, etc.) ===
        
        else if (currentToken().getType() == TokenType.FOR ||
                 currentToken().getType() == TokenType.WHILE ||
                 currentToken().getType() == TokenType.DO ||
                 currentToken().getType() == TokenType.SWITCH ||
                 currentToken().getType() == TokenType.BREAK ||
                 currentToken().getType() == TokenType.CONTINUE ||
                 currentToken().getType() == TokenType.RETURN) {
            ignorerInstructionComplete();
        }

        // === Tout le reste = erreur ===
        else {
            System.err.printf("ERREUR SYNTAXIQUE: Instruction inattendue : %s (ligne %d, colonne %d)%n",
                    currentToken().getType(), currentToken().getLigne(), currentToken().getColonne());
            erreur = true;
            resynchroniser();
        }
    }
       
    private void ignorerInstructionComplete() {
        while (position < tokens.size()) {
            TokenType t = currentToken().getType();

            // On s’arrête sur ; ou } ou fin de fichier
            if (t == TokenType.POINT_VIRGULE || t == TokenType.ACCOLADE_DROITE) {
                position++;  
                return;
            }

            // Si on voit un bloc { ... }, on le saute entièrement
            if (t == TokenType.ACCOLADE_GAUCHE) {
                position++; 
                int niveau = 1;
                while (position < tokens.size() && niveau > 0) {
                    if (currentToken().getType() == TokenType.ACCOLADE_GAUCHE) niveau++;
                    if (currentToken().getType() == TokenType.ACCOLADE_DROITE) niveau--;
                    position++;
                }
                return;
            }

            position++; // on avance sinon
        }
    }
    
    //DECLARATION
    public void declarationStatement(){
        try {
            if (types.contains(currentToken().getType())){
                position++;
                if (currentToken().getType() == TokenType.IDENTIFIER) {
                    position++;
                    declarationRest();
                    if (currentToken().getType() == TokenType.POINT_VIRGULE){
                        position++;
                    }else{
                        System.err.println("ERREUR SYNTAXIQUE: Symbole ';' attendu! ligne: "
                            + currentToken().getLigne() +  ", colonne: " + currentToken().getColonne());
                        erreur = true;
                    }
                }else{
                    System.err.println("ERREUR SYNTAXIQUE: Identifient attendu! ligne: "
                        + currentToken().getLigne() +  ", colonne: " + currentToken().getColonne());
                    erreur = true;
                }
            }else{
                System.err.println("ERREUR SYNTAXIQUE: Type de variable attendu! ligne: "
                    + currentToken().getLigne() +  ", colonne: " + currentToken().getColonne());
                erreur = true;
            }
        } catch (Exception e) {
            System.err.println("Erreur SYNTAXIQUE inattendue dans declarationStatement(): " + e.getMessage());
            erreur = true;
            resynchroniser();
        }
    }
    
    //RESTE DE DECLARATION
    public void declarationRest(){
        try {
            if (currentToken().getType() == TokenType.AFFECT) {
                    position++;
                    expression();
            }else{
                //epsilon
            }
            
        } catch (Exception e) {
            System.err.println("Erreur SYNTAXIQUE inattendue dans declarationRest(): " + e.getMessage());
            erreur = true;
            resynchroniser();
        }
    }
    
    //AFFECTATION
    public void assignmentStatement(){
        try {
            if (currentToken().getType() == TokenType.IDENTIFIER) {
                position++;
                    
                if (currentToken().getType() == TokenType.AFFECT) {
                    position++;
                    expression();
                     if (currentToken().getType() == TokenType.POINT_VIRGULE){
                        position++;
                        
                    }else{
                        System.err.println("ERREUR SYNTAXIQUE: Symbole ';' attendu! ligne: "
                            + currentToken().getLigne() +  ", colonne: " + currentToken().getColonne());
                        erreur = true;
                    }
                }else{
                    System.err.println("ERREUR SYNTAXIQUE: Symbole d'affectation '=' attendu! ligne: "
                        + currentToken().getLigne() +  ", colonne: " + currentToken().getColonne());
                    erreur = true;
                }
                   
            }else{
                System.err.println("ERREUR SYNTAXIQUE: Identifient attendu! ligne: "
                    + currentToken().getLigne() +  ", colonne: " + currentToken().getColonne());
                erreur = true;
            }
            
        } catch (Exception e) {
            System.err.println("Erreur SYNTAXIQUE inattendue dans assignmentStatement(): " + e.getMessage());
            erreur = true;
            resynchroniser();
        }
    }
    
    //IF 
    public void ifStatement(){
        try {
            if (currentToken().getType() == TokenType.IF) {
                    position++;
                    if (currentToken().getType() == TokenType.PAREN_GAUCHE){
                        position++;
                        condition();
                        if (currentToken().getType() == TokenType.PAREN_DROITE){
                            position++;
                            if (currentToken().getType() == TokenType.ACCOLADE_GAUCHE){
                                position++;
                                statementList();
                                if (currentToken().getType() == TokenType.ACCOLADE_DROITE){
                                    position++;
                                    elseOption();
                                }else{
                                    System.err.println("ERREUR SYNTAXIQUE: Accolade fermante1 '}' attendu! ligne: "
                                        + currentToken().getLigne() +  ", colonne: " + currentToken().getColonne());
                                    erreur = true;
                                }
                            }else{
                                System.err.println("ERREUR SYNTAXIQUE: Acolade ouvrante '{' attendu! ligne: "
                                    + currentToken().getLigne() +  ", colonne: " + currentToken().getColonne());
                                erreur = true;
                            }
                        }else{
                            System.err.println("ERREUR SYNTAXIQUE: Parenthese fermante ')' attendu! ligne: "
                                + currentToken().getLigne() +  ", colonne: " + currentToken().getColonne());
                            erreur = true;
                        }
                    }else{
                        System.err.println("ERREUR SYNTAXIQUE: Parenthese ouvrante '(' attendu! ligne: "
                            + currentToken().getLigne() +  ", colonne: " + currentToken().getColonne());
                        erreur = true;
                    }
            }else{
                System.err.println("ERREUR SYNTAXIQUE: Mot cle 'if' attendu! ligne: "
                    + currentToken().getLigne() +  ", colonne: " + currentToken().getColonne());
                erreur = true;
            }
            
        } catch (Exception e) {
            System.err.println("Erreur SYNTAXIQUE inattendue dans ifStatement(): " + e.getMessage());
            erreur = true;
            resynchroniser();
        }
    }
    
    //ELSE
    public void elseOption(){
        try {
            if (currentToken().getType() == TokenType.ELSE) {
                position++;
                if (currentToken().getType() == TokenType.IF){
                    ifStatement();
                    elseOption();
                }
            }else if (currentToken().getType() == TokenType.ACCOLADE_GAUCHE){
                        position++;
                        statementList();
                        if (currentToken().getType() == TokenType.ACCOLADE_DROITE){
                            position++;
                            }else{
                                System.err.println("ERREUR SYNTAXIQUE: Accolade fermante2 '}' attendu! ligne: "
                                    + currentToken().getLigne() +  ", colonne: " + currentToken().getColonne());
                                erreur = true;
                            }

            }else{
                // epsilon
            }
            
        } catch (Exception e) {
            System.err.println("Erreur SYNTAXIQUE inattendue dans elseOpt(): " + e.getMessage());
            erreur = true;
            resynchroniser();
        }
    }
    
    //INCREMENTER OU DECREMENTER
    public void IncDecStatement(){
        try {
            if (currentToken().getType() == TokenType.IDENTIFIER){
                position++;
                if (currentToken().getType() == TokenType.INCREMENTER ||
                    currentToken().getType() == TokenType.DECREMENTER){
                    position = position + 2;
                
                }else{
                    System.err.println("ERREUR SYNTAXIQUE: ++/-- attendu! ligne: "
                        + currentToken().getLigne() +  ", colonne: " + currentToken().getColonne());
                    erreur = true;
                }
            }else if (currentToken().getType() == TokenType.INCREMENTER ||
                      currentToken().getType() == TokenType.DECREMENTER){
                    position++;
                    if (currentToken().getType() == TokenType.IDENTIFIER){
                        position++;
                        if(currentToken().getType() == TokenType.POINT_VIRGULE){
                            position++;
                        } else {
                            System.err.println("ERREUR SYNTAXIQUE: ';' attendu! ligne: "
                                + currentToken().getLigne() +  ", colonne: " + currentToken().getColonne());
                            erreur = true; 
                        }
                    }else{
                        System.err.println("ERREUR SYNTAXIQUE: Identifient attendu après ++/--!");
                        erreur = true;
                    }
            }
        } catch (Exception e) {
            System.err.println("Erreur SYNTAXIQUE inattendue dans IncrDecStatement(): " + e.getMessage());
            erreur = true;
            resynchroniser();
        }
    }
    
    // BLOC TRY 
    public void tryCatchStatement() {
        if (currentToken().getType() == TokenType.TRY) {
            position++;
            bloc();         
            trySuite();      
        } else {
            System.err.println("ERREUR SYNTAXIQUE: Mot cle 'try' attendu! ligne: "
                + currentToken().getLigne() + ", colonne: " + currentToken().getColonne());
            erreur = true;
            resynchroniserSurTryCatchFinally(); 
        }
    }

    // TRY SUITE (catch* finally?)
    public void trySuite() {
        
        if (currentToken().getType() == TokenType.CATCH) {
            catchList();
            finallyOpt();
        } else if (currentToken().getType() == TokenType.FINALLY) {
            finallyOpt();
        } else {
            // Erreur : ni catch ni finally après try
            System.err.println("ERREUR SYNTAXIQUE: Mot-clé 'catch' ou 'finally' attendu après try! ligne: "
                + currentToken().getLigne() + ", colonne: " + currentToken().getColonne());
            erreur = true;
            resynchroniserSurTryCatchFinally();
        }
    }

    //RESYNCHRONISATION SUR TRY/CATCH/FINALLY
    private void resynchroniserSurTryCatchFinally() {
        while (position < tokens.size()) {
            TokenType t = currentToken().getType();

            // Points de resynchronisation sûrs après un try-catch-finally foireux
            if (t == TokenType.ACCOLADE_DROITE ||   
                t == TokenType.CATCH ||
                t == TokenType.FINALLY ||
                t == TokenType.IF ||
                t == TokenType.IDENTIFIER ||        // début d'instruction
                t == TokenType.POINT_VIRGULE ||     // fin d'instruction
                t == TokenType.EOF) {
                position++;
                return; 
            }
            position++; 
        }
    }
    
    //BLOC CATCH LIST
    public void catchList(){
       try{
            if (currentToken().getType() == TokenType.CATCH){
                catchItem();
                catchList();
            }else{
                //epsilon
            }  
            
        } catch (Exception e) {
            System.err.println("Erreur SYNTAXIQUE inattendue dans catchList(): " + e.getMessage());
            erreur = true;
            resynchroniser();
        } 
    }
    
    //BLOC CATCH ITEM
    public void catchItem(){
       try{
            if (currentToken().getType() == TokenType.CATCH){
                position++;
                if (currentToken().getType() == TokenType.PAREN_GAUCHE){
                    position++;
                    exceptionType();
                    if (currentToken().getType() == TokenType.IDENTIFIER){
                        position++;
                        if (currentToken().getType() == TokenType.PAREN_DROITE){
                            position++;
                            bloc();
                        }else{
                            System.err.println("ERREUR SYNTAXIQUE: Parenthese fermante ')' attendu! ligne " 
                                    + currentToken().getLigne() + ", colonne " + currentToken().getColonne());
                            erreur = true;
                        }
                    }else{
                        System.err.println("ERREUR SYNTAXIQUE: Identifient attendu! ligne " 
                                    + currentToken().getLigne() + ", colonne " + currentToken().getColonne());
                        erreur = true;
                    }
                }else{
                    System.err.println("ERREUR SYNTAXIQUE: Parenthese ouvrante '(' attendu! ligne " 
                                    + currentToken().getLigne() + ", colonne " + currentToken().getColonne());
                    erreur = true;
                }
            }else{
                System.err.println("ERREUR SYNTAXIQUE: Mot cle 'catch' attendu! ligne " 
                                    + currentToken().getLigne() + ", colonne " + currentToken().getColonne());
                erreur = true;
            }  
            
        } catch (Exception e) {
            System.err.println("Erreur SYNTAXIQUE inattendue dans catchItem(): " + e.getMessage());
            erreur = true;
            resynchroniser();
        } 
    }
    
    //EXCEPTION TYPE
    public void exceptionType() {
        try {
            TokenType type = currentToken().getType();

            if (EXCEPTION_TYPES.contains(type)) {
                position++; 
            } else {
                System.err.println("Type d'exception attendu! ligne: "
                    + currentToken().getLigne() + ", colonne: " + currentToken().getColonne());
                erreur = true;
            }

        } catch (Exception e) {
            System.err.println("Erreur SYNTAXIQUE inattendue dans exceptionType(): " + e.getMessage());
            erreur = true;
            resynchroniser();
        }
    }

    //FINALLY
    public void finallyOpt(){
       try {
            if (currentToken().getType() == TokenType.FINALLY){
                position++;
                bloc();
            }else{
                //epsilon
            }
                            
        } catch (Exception e) {
            System.err.println("Erreur SYNTAXIQUE inattendue dans finallyOpt(): " + e.getMessage());
            erreur = true;
            resynchroniser();
        } 
    }
    
    //CONDITION
    public void condition(){
       try{
            if (currentToken().getType() == TokenType.IDENTIFIER){
                expression();
                relationOpt();
                expression();
            }else{
                expression();
            }
        } catch (Exception e) {
            System.err.println("Erreur SYNTAXIQUE inattendue dans condition(): " + e.getMessage());
            erreur = true;
            resynchroniser();
        }
    }
    
    //RELATION
    public void relationOpt(){
        if (relationSymbol.contains(currentToken().getType())){
           position++;
        
        }else{
            //epsilon
        }
    }
    
    //EXPRESSION
    public void expression(){
       try{
            term();
            exprTail();
        } catch (Exception e) {
            System.err.println("Erreur SYNTAXIQUE inattendue dans expression(): " + e.getMessage());
            erreur = true;
            resynchroniser();
        } 
    }
    
    //exprTail()
    public void exprTail(){
        try{
            if (currentToken().getType() == TokenType.PLUS ||
                currentToken().getType() == TokenType.MOINS){
                position++; 
                term();     
                exprTail(); 
            } else {
                // epsilon 
            }
        } catch (Exception e) {
            System.err.println("Erreur SYNTAXIQUE inattendue dans exprTail(): " + e.getMessage());
            erreur = true;
            resynchroniser();
        }
    }

    //term()
    public void term(){
        try{
           factor();
           termTail();
        } catch (Exception e) {
            System.err.println("Erreur SYNTAXIQUE inattendue dans term(): " + e.getMessage());
            erreur = true;
            resynchroniser();
        } 
    }
    
     //termTail()
    public void termTail(){
        try{
            if (currentToken().getType() == TokenType.DIVISION ||
                currentToken().getType() == TokenType.MOD ||
                currentToken().getType() == TokenType.MULTIPLICATION){
                position++;
                factor();
                termTail();
            }else{
                //epsilon
            }
        }  catch (Exception e) {
            System.err.println("Erreur SYNTAXIQUE inattendue dans termTail(): " + e.getMessage());
            erreur = true;
            resynchroniser();
        } 
    }
    
    //factor()
    public void factor() {
        try {

             if (currentToken().getType() == TokenType.IDENTIFIER ||
                currentToken().getType() == TokenType.INTEGER_LITERAL ||
                currentToken().getType() == TokenType.DOUBLE_LITERAL ||
                currentToken().getType() == TokenType.STRING_LITERAL ||
                currentToken().getType() == TokenType.CHAR_LITERAL) {

                position++;

            } else if (currentToken().getType() == TokenType.PAREN_GAUCHE) {
                position++;
                expression(); 

                if (currentToken().getType() == TokenType.PAREN_DROITE) {
                    position++; 
                } else {
                    System.err.println("ERREUR SYNTAXIQUE: Parenthèse fermante ')' attendue! ligne: "
                        + currentToken().getLigne() + ", colonne: " + currentToken().getColonne());
                    erreur = true;
                }

            } else {
                System.err.println("ERREUR SYNTAXIQUE: Facteur attendu (identifiant, littéral ou '(')! ligne: "
                    + currentToken().getLigne() + ", colonne: " + currentToken().getColonne());
                erreur = true;
            }

        } catch (Exception e) {
            System.err.println("Erreur SYNTAXIQUE inattendue dans factor(): " + e.getMessage());
            erreur = true;
            resynchroniser();
        }
    }
    
    //resynchroniser()
    private void resynchroniser() {
        // Avance jusqu'à un point sûr ; ou } ou mot-clé de contrôle
        while (position < tokens.size()) {
            TokenType t = currentToken().getType();
            if (t == TokenType.POINT_VIRGULE ||
                t == TokenType.ACCOLADE_DROITE ||
                t == TokenType.TRY ||
                t == TokenType.CATCH ||
                t == TokenType.FINALLY ||
                t == TokenType.IF ||
                t == TokenType.ELSE ||
                t == TokenType.ACCOLADE_GAUCHE) {
                position++;
                return;
            }
            position++;
        }
    }
    
}
