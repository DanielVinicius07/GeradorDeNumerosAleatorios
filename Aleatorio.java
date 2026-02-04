import javax.swing.JOptionPane;

public class Aleatorio {
    public static void main(String[] args) {

        //metodo .random
        int dado6Faces = 1 + (int) (Math.random() * 6); //Criei uma variavel que no seu valor vai receber um número aleatorio de 1 a 6
        JOptionPane.showMessageDialog(null, dado6Faces);
    }
}