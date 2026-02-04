import java.util.Random;

import javax.swing.JOptionPane;

public class Aleatorio2 {
    //Classe Random
    public static void main(String[] args) {
        Random gerador = new Random(); //Criei a classe Random (posso usar o seed só colocar um número entre os parenteses assim gerando o mesmo número sempre)
        int numero = 1 + gerador.nextInt(100); // Criei a variavel número que vai receber um valor gerado de 1 a 100
        JOptionPane.showMessageDialog(null, numero);
    }
}
