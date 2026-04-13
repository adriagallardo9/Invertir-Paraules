import java.io.*;
import java.util.Scanner;

public class InvertirParaules {

    public static void main(String[] args) {
        File fitxerEntrada = new File("arxiu.txt");
        File fitxerSortida = new File("arxiu_invertit.txt");

        try (
            Scanner lector = new Scanner(fitxerEntrada);
            PrintWriter escriptor = new PrintWriter(new FileWriter(fitxerSortida))
        ) {
            while (lector.hasNextLine()) {
                String liniaOriginal = lector.nextLine();
                
                String liniaInvertida = new StringBuilder(liniaOriginal).reverse().toString();
                
                escriptor.println(liniaInvertida);
            }
            
            System.out.println("S'ha invertit el text correctament a '" + fitxerSortida.getName() + "'.");

        } catch (FileNotFoundException e) {
            System.out.println("Error: El fitxer '" + fitxerEntrada.getName() + "' no s'ha trobat.");
        } catch (IOException e) {
            System.out.println("Ha sorgit un error durant el procés de lectura o escriptura.");
        }
    }
}