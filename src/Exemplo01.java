import static javax.swing.JOptionPane.*;
import static java.lang.Integer.parseInt;

public class Exemplo01 {
    public static void main(String[] args) {
        /*showMessageDialog(null,"bom dia");
        showInputDialog("Qual sua idade?");
        showConfirmDialog(null, "Tem certeza que deseja finalizar?");
         */
        int valor1, valor2, resultado;
        valor1 = parseInt(showInputDialog("Primeiro valor: "));
        valor2 = parseInt(showInputDialog("Segundo valor: "));
        resultado = valor1 + valor2;
        showMessageDialog(null, "resultado = " + resultado);
    }
}
