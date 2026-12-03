/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package caso_evaluado_2;

/**
 *
 * @author gabrielzumbadoortiz
 */
public class Vector {
    //para deteminar la cantidad 
    private Havitacion[] vector;
    private int cantidadActual;
    
    public Vector(){
        this.vector = new Havitacion[5];
        this.cantidadActual=0;
    }
    public void cantidad(int par){
        int cantidad = pideUbicacion("Digite la Havitacion y el Piso");
        this.vector = new Havitacion[cantidad];
        this.cantidadActual=0;
        for (int i = 0; i < cantidad; i++) {
            this.vector[i]=cantidadActual (i+1);
            this.cantidadActual ++;
            
            
        }
    }

    private int pideUbicacion(String digite_la_Havitacion_y_el_Piso) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private Havitacion cantidadActual(int i) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
}
