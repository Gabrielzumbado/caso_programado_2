/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package caso_evaluado_2;

import javax.swing.JOptionPane;

/**
 *
 * @author gabrielzumbadoortiz
 */
public class Matris {
    //para la cantidad de pisos
    private String[][] matriz;
    
    public void matriHotel(){
        try {
            int filas = Integer.parseInt(JOptionPane.showInputDialog("Digite las Habitacion"));
            int columna = Integer.parseInt(JOptionPane.showInputDialog("Digite el Piso"));
            
            //dimensiones
            if (filas <= 0 || columna <= 0) {
                JOptionPane.showMessageDialog(null, "Error: los Pisos y Habitaciones deben estar en el rango de 1 y 5");
                return;
                
            }
            //memoria
            this.matriz = new String[filas][columna];
            //ciclofor [i]
            for (int i = 0; i < matriz.length; i++) {
            //ciclofor[j]
                for (int j = 0; j < matriz[i].length; j++) {
                    matriz[i][j]=JOptionPane.showInputDialog("Digite el numero de Habitacio[" +i+ "]Piso[" +j+ "]:");
                }
                
                
            }
            JOptionPane.showMessageDialog(null,"Havitacion y Piso correcto.");
            
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Erro Habitacio y Piso incorrecto");
            
            
        }
    }
    
    
}
