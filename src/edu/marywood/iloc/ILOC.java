package edu.marywood.iloc;
import edu.marywood.util.Token;

import java.io.IOException;

/**
 * <p><b>ILOC</b> (Intermediate Language for an Optimizing Compiler) compiler.</p>
 * <p>ILOC is like assembly language for a simple RISC (Reduced Instruction Set Computer) machine.</p>
 *
 * Note: This is the starting point for you to add your own code using the Scanner class methods:
 * <ul>
 *  <li>nextChar</li>
 *  <li>pushChar</li>
 *  <li>peekChar</li>
 * </ul>
 */
public class ILOC {
    private static Scanner myScanner;

    /**
     * <p><b>main</b> entry point of ILOC compiler</p>
     * @param args required file name located in input folder
     */
    static void main(String[] args) {
        String inFile = "";
        String outFile = "";

        System.out.println("Calling the program...");
        if (args.length > 0) {
            System.out.println("SUCCESS: Parameter(s) passed");
            inFile = args[0];
            if (args.length > 1) {
                outFile = args[1];
            } else {
                outFile = args[0];
            }
            System.out.printf("Infile: %s, Outfile: %s%n", inFile, outFile);
        } else {
            System.out.println("FAILURE: You must pass a parameter");
            System.exit(1);
        }

        try {
            myScanner = new Scanner(inFile);
            Token token;
            do {
                token = myScanner.nextToken();
                System.out.println(token);
                //System.out.println("Token: " + token.category.getDescription());
                //System.out.println("Lexeme: " + Token.OP_CODE.getDescriptionFromValue(token.category, token.lexeme));
                /*
                switch(token.category) {
                    case Token.CAT_CODE.COMMENT:
                        System.out.println("COMMENT");
                        break;
                    case Token.CAT_CODE.ERROR:
                        System.out.println("ERROR");
                        break;
                    case Token.CAT_CODE.EOL:
                        System.out.println("EOL");
                        break;
                    case Token.CAT_CODE.LOADI:
                        System.out.println("LOADI");
                        break;
                    case Token.CAT_CODE.ARITH:
                        System.out.println("ARITH");
                        break;
                    case Token.CAT_CODE.MEMORY:
                        System.out.println("MEMORY - Lex: " + token.lexeme);
                        break;
                    default:
                        System.out.println("UNKNOWN");
                }

                 */

            } while ( token.category!= Token.CAT_CODE.EOF);

            System.out.println("Reached the end of the file.");
        }
        catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            System.exit(1);
        }
        finally {
            myScanner.closeScanner();
        }

        System.out.println("Finishing successfully.");
        System.exit(0);

    }
}
