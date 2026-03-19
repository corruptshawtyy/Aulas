/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package B_SWITCH_Ex01;
import javax.swing.JOptionPane;
/**
 *
 * @author Aluno
 */
public class Principal {
    public static void main(String[]args){
        Operacao operacao = new Operacao();
        
        JOptionPane.showMessageDialog(null, operacao.calcular(
                Integer.parseInt(JOptionPane.showInputDialog("")), 
                Integer.parseInt(JOptionPane.showInputDialog("")), 
                Integer.parseInt(JOptionPane.showInputDialog(""))));
    }
}
