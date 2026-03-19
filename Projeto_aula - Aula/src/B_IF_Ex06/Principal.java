/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package B_IF_Ex06;
import javax.swing.JOptionPane;
/**
 *
 * @author Aluno
 */
public class Principal {
    public static void main(String[]args){
        Calculos cal = new Calculos();
        
        JOptionPane.showMessageDialog(null, cal.calcular(
        JOptionPane.showInputDialog("Informe a operação:\nA-Adição\nS-Subtração\nM-Multiplicação\nD-Divisão"),
        Integer.parseInt(JOptionPane.showInputDialog("Informe o primeiro número inteiro: ")),
        Integer.parseInt(JOptionPane.showInputDialog("Informe o segundo número inteiro: "))
        ));
    }
}
