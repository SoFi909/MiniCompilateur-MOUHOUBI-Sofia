/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package compilateur.lexical;

/**
 *
 * @author pc
 */
public class Token {
    
    private TokenType type;
    private String lexeme;
    private int ligne;
    private int colonne;
    
    //Constructeur
    public Token(TokenType type, String lexeme, int ligne, int colonne){
        this.type = type;
        this.lexeme = lexeme;
        this.ligne = ligne;
        this.colonne = colonne;
    }
   
    //Getters
    public TokenType getType(){
        return type;
    }

    public String getLexeme(){
        return lexeme;
    }
    
    public int getLigne(){
        return ligne;
    }
    
    public int getColonne() {
        return colonne;
    }
    
    // toString
     
    @Override
    public String toString(){
        return "Token (" + type + ", \"" + lexeme + "\", ligne = " + ligne + ", colonne = " + colonne + ")\n"  ;
    }
    
}
