/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package B_IF_Ex03;
import javax.swing.JOptionPane;

/**
 *
 * @author Aluno
 */
public class Principal {
    public static void main(String[]args){
        Number num = new Number();
        
        JOptionPane.showMessageDialog(null, num.var(
        Integer.parseInt(JOptionPane.showInputDialog("Informe o primeiro número: ")),
        Integer.parseInt(JOptionPane.showInputDialog("Informe o primeiro número: ")),
        Integer.parseInt(JOptionPane.showInputDialog("Informe o primeiro número: ")),
        Integer.parseInt(JOptionPane.showInputDialog("Informe o primeiro número: "))));
    }
}
