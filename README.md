# Mini Compilateur Analyseur Lexical et Syntaxique Java (Instruction TRY-CATCH)
Projet universitaire réalisé par Sofia MOUHOUBI B2.
//"C:\Users\pc\Documents\Gl TP\MiniCompilateur\README.md"

---

# 1. Analyseur lexical (Lexer)

  Le rôle du Lexer est de lire le code source caractère par caractère et de produire 
une liste de **tokens**.
J'ai utilisé un analyseur à la main.

### Responsabilités du Lexer :

* Ignorer les espaces, tabulations et retours à la ligne.
* Identifier :

  * les mots-clés : `if`, `else`, `try`, `catch`, `int`, `char`, …
  * les identifiants
  * les nombres
  * les opérateurs : `+`, `-`, `*`, `/`, `==`, `<=`, …
  * les séparateurs : `(`, `)`, `{`, `}`, `;`

* Gérer les commentaires `//` et `/* */`
* Gérer les tokens multi-caractères
* Suivre la ligne et la colonne pour les messages d’erreur

### Algorithme simple :

```text
Tant que position < longueur_du_texte :
    lire caractère courant
    si espace/commentaire → ignorer
    si lettre → lire un identifiant ou un mot-clé
    si chiffre → lire un nombre
    si opérateur → lire l’opérateur (simple ou double)
    si séparateur → ajouter le token
    sinon → reporter une erreur lexicale
Ajouter EOF à la fin.
```
### Algorithme détaillé :

```text
Entrée : source (chaîne de caractères)
Sortie : liste de tokens

1. position ← 0
2. ligne ← 1
3. colonne ← 1
4. mot ← ""
5. tokens ← liste vide

6. Tant que position < longueur(source) faire :
       c ← source[position]

       // --- 1 : Gérer commentaires
       Si c = '/' et position+1 < n alors
            next ← source[position+1]
            Si next = '/' alors
                 Avancer jusqu'à fin de ligne
                 Continuer
            Sinon si next = '*' alors
                 Avancer jusqu'à trouver */
                 Continuer
            FinSi
       FinSi

       // --- 2 : Ignorer espaces / tab / newline
       Si c = ' ' alors
            Si mot ≠ "" alors ajouterToken(mot)
            mot ← ""
            position++, colonne++
            Continuer
       FinSi

       Si c = '\n' ou c = '\t' alors
            Si mot ≠ "" alors ajouterToken(mot)
            mot ← ""
            ligne++, colonne ← 1
            position++
            Continuer
       FinSi

       // --- 3 : Multi-opérateurs (==, !=, <=, >=, ++, --, &&, ||)
       Si substring(source, position, position+2) ∈ multiOpérateurs alors
            Si mot ≠ "" alors ajouterToken(mot)
            ajouterToken(multiOpérateur)
            position += 2
            colonne += 2
            Continuer
       FinSi

       // --- 4 : Opérateurs simples et séparateurs
       Si c ∈ séparateurs OU c ∈ opérateurs alors
            Si mot ≠ "" alors ajouterToken(mot)
            ajouterToken(c)
            position++, colonne++
            Continuer
       FinSi

       // --- 5 : Chaînes "..."
       Si c = '"' alors
            Si mot ≠ "" alors ajouterToken(mot)
            lireString → lexeme
            ajouterToken(STRING_LITERAL, lexeme)
            Continuer
       FinSi

       // --- 6 : Caractères 'x'
       Si c = '\'' alors
            Si mot ≠ "" alors ajouterToken(mot)
            lireChar → lexeme
            ajouterToken(CHAR_LITERAL, lexeme)
            Continuer
       FinSi

       // --- 7 : Nombres
       Si c est chiffre alors
            Si mot ≠ "" alors ajouterToken(mot)
            lireNombre → num
            Si num contient '.' alors type = DOUBLE_LITERAL
            Sinon type = INTEGER_LITERAL
            ajouterToken(type, num)
            Continuer
       FinSi

       // --- 8 : Identifiants et mots-clés
       Si c est lettre OU c = '_' alors
            mot ← mot + c
            position++, colonne++
            Continuer
       FinSi

       // --- 9 : Erreur lexicale pour caractère illégal
       erreur("caractère non autorisé")
       position++, colonne++

7. FinTantQue

8. Si mot ≠ "" alors ajouterToken(mot)

9. Retourner tokens
```

# 2. Analyseur syntaxique (Parser)

  L’analyseur syntaxique utilise un **analyseur LL(1) à descente récursive**,
où chaque règle de la grammaire est une méthode Java.

### Responsabilités du Parser :

* Vérifier que la séquence de tokens respecte la grammaire
* Identifier les erreurs syntaxiques
* Naviguer dans la liste des tokens avec un pointeur `position`
* Implémenter une méthode pour chaque règle :
  `statement()`, `ifStatement()`, `expression()`, `term()`, `factor()`, etc.
* Générer des messages d’erreurs explicites

### Grammaire choisie

  La grammaire définie pour ce mini-projet est inspirée d’un sous-ensemble du langage **Java**,
en conservant les constructions courantes comme les déclarations, les affectations, 
les conditions et les blocs d’instructions.

### Principales règles syntaxiques utilisées :

PROGRAMME → 'public' 'class' IDENTIFIER CLASSE_BODY

CLASSE_BODY → '{' METHODE_DECL '}' 

METHODE_DECL → 'public' 'static' 'void' 'main' '(' 'String' '[' ']' IDENTIFIER ')' BLOC

BLOC → '{' STATEMENT_LIST '}'

STATEMENT_LIST → STATEMENT STATEMENT_LIST | ε

STATEMENT → DECLARATION_STATEMENT
           | ASSIGNMENT_STATEMENT
           | INCDEC_STATEMENT
           | IF_STATEMENT
           | TRY_CATCH_STATEMENT
           | BLOC
           | IGNORER_INSTRUCTION

DECLARATION_STATEMENT → TYPE IDENTIFIER DECLARATION_REST ';'
DECLARATION_REST → '=' EXPRESSION | ε

ASSIGNMENT_STATEMENT → IDENTIFIER '=' EXPRESSION ';'

INCDEC_STATEMENT → IDENTIFIER ('++' | '--')  | ('++' | '--') IDENTIFIER ';'

IF_STATEMENT → 'if' '(' CONDITION ')' '{' STATEMENT_LIST '}' ELSE_OPTION

ELSE_OPTION → 'else' IF_STATEMENT ELSE_OPTION
            | 'else' '{' STATEMENT_LIST '}'
            | ε

CONDITION → EXPRESSION RELATION_OP EXPRESSION  | EXPRESSION
RELATION_OP → '==' | '!=' | '>' | '>=' | '<' | '<=' | ε

TRY_CATCH_STATEMENT → 'try' BLOC TRY_SUITE
TRY_SUITE → CATCH_LIST FINALLY_OPT | FINALLY_OPT

CATCH_LIST → CATCH_ITEM CATCH_LIST | ε
CATCH_ITEM → 'catch' '(' EXCEPTION_TYPE IDENTIFIER ')' BLOC
FINALLY_OPT → 'finally' BLOC | ε

EXCEPTION_TYPE → (liste des types dans EXCEPTION_TYPES)

EXPRESSION → TERM EXPR_TAIL
EXPR_TAIL → ('+' | '-') TERM EXPR_TAIL | ε
TERM → FACTOR TERM_TAIL
TERM_TAIL → ('*' | '/' | '%') FACTOR TERM_TAIL | ε
FACTOR → IDENTIFIER | LITTERAL | '(' EXPRESSION ')'

LITTERAL → INTEGER_LITERAL | DOUBLE_LITERAL | STRING_LITERAL | CHAR_LITERAL

IGNORER_INSTRUCTION → FOR | WHILE | DO | SWITCH | BREAK | CONTINUE | RETURN

  Cette grammaire est **LL(1)**, donc adaptée à une **descente récursive**.

   Le parser suit strictement la grammaire LL(1) et donne un message d’erreur dès qu’un token 
inattendu est rencontré.

# 3. Structure du projet

Voici l’arborescence de mon projet Java de compilateur :

src/
│
│
│
├──compilateur/
│    │
│    ├── lexical/
│    │   ├── Lexer.java
│    │   ├── Token.java
│    │   └── TokenType.java
│    │
│    ├── main/
│    │   └── Main.java
│    └── syntaxique/
│        └── Parser.java
│
├──input/
│   └── code_source.java
│
│
│
└── README.md

### Description :

* **lexical/** : contient l’analyseur lexical
* **syntaxique/** : contient l’analyseur syntaxique
* **main/**: contient la classe main prête à exécuter
* **input/**:contient des programmes d’exemple pour tester le compilateur
* **Token** **TokenType** : modèle des lexèmes reconnus
* **Parser** : analyseur descendant récursif
* **Lexer** : génération de la liste des tokens

# 4. Cas de test

Voici quelques cas utilisés pour valider l’analyseur lexical et syntaxique.

# ️ Test 1 : Déclaration + affectation

```java
public class Test {
    public static void main(String[] args) {
        int a = 5;
        a = a + 3;
    }   
}
```

# ️ Test 2 : Expression arithmétique

```java
public class Test {
    public static void main(String[] args) {
        int x;
        x = (5 + 2) * 3;
    }
}
```

#  Test 3 : Condition IF

```java
public class Test {
    public static void main(String[] args) {
        if (a > b) {
            a = a - 1;
        } else {
            b = b + 1;
        }
    }
}
```

# ️ Test 4 : Try-catch

```java
public class Test {
    public static void main(String[] args) {
        try {
            int x = a / b;
        } catch (IOException e) {

        } finally {
            
        }
    }
}
```

# ️ Test 5 : Code complet

```java
public class Test {
    public static void main(String[] args) {
        int a = 5;
        int b = 2;

        a = a + b;

        try {
            a = (b + 3) * 2;
        } catch (ArithmeticException e) {
            a = 0;
        }
    }
}
```

# 5. Exécution

Pour lancer le compilateur avec votre Main.java :

java -jar MiniCompilateur.jar <chemin_vers_fichier_source>

# Exemple :
java -jar MiniCompilateur.jar "C:\Users\pc\Documents\Gl TP\MiniCompilateur\src\input\code_source.txt"

Le compilateur affichera les tokens et les erreurs lexicales ou syntaxiques dans la console.

# Fin du README

---

