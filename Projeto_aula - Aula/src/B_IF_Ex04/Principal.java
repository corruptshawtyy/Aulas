/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package B_IF_Ex04;
import javax.swing.JOptionPane;
/**
 *
 * @author Aluno
 */
public class Principal {
    public static void main(String[]args){
        Peso_Altura P_A = new Peso_Altura();
                
        JOptionPane.showMessageDialog(null, P_A.entrar(
            Double.parseDouble(JOptionPane.showInputDialog("Informe o seu peso: ")),
            Double.parseDouble(JOptionPane.showInputDialog("Informe o sua altura: "))));

                
        
    }
}
