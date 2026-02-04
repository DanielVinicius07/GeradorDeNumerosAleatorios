import java.util.Random;

import javax.swing.JOptionPane;

public class Aleatorio3 {
    public static void main(String[] args) {
        Random gerador = new Random(); //Criei a variável Random
        String faces = JOptionPane.showInputDialog(null, "Quantas faces tem o dado?"); //Faço a pergunta atráves da caixa do JOPtionPane e atribuo a váriavel
        int facesDado = Integer.parseInt(faces);// Aqui eu estou tranformando o valor em inteiro através da classe Integer

        int resultado = 1 + gerador.nextInt(facesDado); //Criei uma variavel pra receber o valor do resultado o mínimo sempre será 1

        JOptionPane.showMessageDialog(null, "Você tirou " + resultado + " no dado"); // Aqui eu mostro o resultado
    }
}
