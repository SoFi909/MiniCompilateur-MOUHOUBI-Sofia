/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package compilateur.main;


import compilateur.lexical.Lexer;
import compilateur.syntaxique.Parser;
import compilateur.lexical.Token;
import java.util.Vector;

/**
 *
 * @author pc
 */
public class Main {
    
    public static void main(String[] args) {
    String filePath;

    if (args.length == 0) {
        // Aucun argument → on demande à l'utilisateur
        System.out.println("========================================");
        System.out.println("   MINI-COMPILATEUR JAVA - MOUHOUBI Sofia");
        System.out.println("========================================");
        System.out.println("Usage : java -jar MiniCompilateur.jar <chemin_vers_fichier>");
        System.out.println();
        System.out.print("Entrez le chemin complet du fichier à analyser : ");
        
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        filePath = scanner.nextLine().trim();
        
        if (filePath.isEmpty()) {
            System.err.println("Aucun fichier spécifié. Arrêt.");
            return;
        }
    } else {
        filePath = args[0];
    }

    // Créer le lexer avec le chemin donné
    Lexer lexer = new Lexer(filePath, true);
    lexer.lire();

    Vector<Token> tokens = lexer.getTokens();

    // Si le fichier n'existe pas ou est vide
    if (tokens.isEmpty() && !lexer.getSource().isEmpty()) {
        System.err.println("Fichier vide ou illisible : " + filePath);
        return;
    }

    Parser parser = new Parser(tokens);
    parser.parse();
}

}
