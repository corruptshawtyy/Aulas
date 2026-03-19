/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package B_IF_Ex02;
import javax.swing.JOptionPane;
/**
 *
 * @author Aluno
 */
public class FazendaPrinc {

    public static void main(String[]args){
        Agua agua = new Agua();
        
        JOptionPane.showMessageDialog(null, "A amostra foi classificada como: " + 
                agua.definir(
                Double.parseDouble(JOptionPane.showInputDialog("Informe a pontuação de água na amostra:")
                )))
        ;
    }
}
