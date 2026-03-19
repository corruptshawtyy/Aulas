/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package B_IF_Ex05;
import javax.swing.JOptionPane;
/**
 *
 * @author Aluno
 */
public class Principal {
    public static void main(String[]args){
        Triang tri = new Triang();
        
        JOptionPane.showMessageDialog(null, tri.calcular(
                Double.parseDouble(JOptionPane.showInputDialog("Informe o valor do lado A: ")), 
                Double.parseDouble(JOptionPane.showInputDialog("Informe o valor do lado B: ")),
                Double.parseDouble(JOptionPane.showInputDialog("Informe o valor do lado C: "))
        ));
    }
}
