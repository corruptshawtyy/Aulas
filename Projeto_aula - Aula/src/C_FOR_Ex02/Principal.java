/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package C_FOR_Ex02;
import javax.swing.JOptionPane;
/**
 *
 * @author Aluno
 */
public class Principal {
    public static void main(String[]args){
        Cam cam = new Cam();
        
        JOptionPane.showMessageDialog(null, cam.andar(
                Integer.parseInt(
                JOptionPane.showInputDialog("Informe o primeiro número: ")),
                Integer.parseInt(
                JOptionPane.showInputDialog("Informe o segundo número: "))
        ));
    }
}
