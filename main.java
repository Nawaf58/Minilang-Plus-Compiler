import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;
import org.antlr.v4.gui.TreeViewer;
import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.*;
import java.io.IOException;
import java.util.Arrays;
import java.util.Scanner;


public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // --- User Interface: Test Case Selection ---
        System.out.println("--- MiniLang+ GUI Test Runner ---");
        System.out.println("1. Valid Test 1 (Strings/If-Else)");
        System.out.println("2. Valid Test 2 (For Loop)");
        System.out.println("3. Invalid Test 1 (Missing Semicolon)");
        System.out.println("4. Invalid Test 2 (Missing Parenthesis)");
        System.out.print("Choose a test case (1-4): ");
        
        int choice = scanner.nextInt();
        String fileName = "";

        switch (choice) {
            case 1: fileName = "valid1.txt"; break;
            case 2: fileName = "valid2.txt"; break;
            case 3: fileName = "invalid1.txt"; break;
            case 4: fileName = "invalid2.txt"; break;
            default: 
                System.out.println("Invalid choice.");
                return;
        }
        
        try {
            //Lexical Analysis
            // Convert input file to a character stream
            CharStream input = CharStreams.fromFileName(fileName);
            // Initialize the generated Lexer
            MiniLangLexer lexer = new MiniLangLexer(input);
            // Create a buffer of tokens between the lexer and parser
            CommonTokenStream tokens = new CommonTokenStream(lexer);

            //Syntactic Analysis
            // Initialize the generated Parser
            MiniLangParser parser = new MiniLangParser(tokens);
            
            /* If the input is invalid, ANTLR will automatically print 
             * syntax errors with line numbers to the Console. 
             */
            ParseTree tree = parser.program(); 
            
            //Printing the tree on the console
            System.out.println("\nTextual Parse Tree (" + fileName + ")");
            System.out.println(tree.toStringTree(parser));
            
            //GUI Construction (Parse Tree Inspector)
            JFrame frame = new JFrame("MiniLang+ Parse Tree Inspector - " + fileName);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout());

            // Initialize the ANTLR TreeViewer 
            TreeViewer viewer = new TreeViewer(Arrays.asList(parser.getRuleNames()), tree);
            viewer.setScale(1.5);

            
            JScrollPane scrollPane = new JScrollPane(viewer);
            frame.add(scrollPane, BorderLayout.CENTER);

            //Zoom Controls (Slider)
            JSlider zoomSlider = new JSlider(JSlider.HORIZONTAL, 10, 500, 150); 
            zoomSlider.addChangeListener(new ChangeListener() {
                @Override
                public void stateChanged(ChangeEvent e) {
                    double scale = zoomSlider.getValue() / 100.0;
                    viewer.setScale(scale);
                    viewer.revalidate(); 
                    viewer.repaint();
                }
            });

            // Create bottom panel for the zoom slider
            JPanel bottomPanel = new JPanel();
            bottomPanel.add(new JLabel("Zoom: "));
            bottomPanel.add(zoomSlider);
            frame.add(bottomPanel, BorderLayout.SOUTH);

            //Finalize frame
            frame.setSize(1200, 800);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            System.out.println("Success: Displaying GUI for " + fileName);
            System.out.println("Check the console below for any syntax error reports.");

        } catch (IOException e) {
            // Handle cases where .txt files are missing from the project root
            System.err.println("Error: File " + fileName + " not found. " +
                               "Ensure it is in the main MiniLangPlus project folder.");
        }
    }
}