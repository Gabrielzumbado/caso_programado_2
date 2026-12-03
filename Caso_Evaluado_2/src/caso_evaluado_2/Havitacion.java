/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package caso_evaluado_2;

/**
 *
 * @author gabrielzumbadoortiz
 * class para la havitaciones 
 */
public class Havitacion {
    //Atributos de las abitaciones 
    private String numeroPiso;
    private String tipoHavitacion;
    private double precio;
    private boolean estado;
    private boolean condicion;
    private double  totalNoche;
    
    // constructo vacio calcular noches  

    public Havitacion(double totalNoche) {
        this.totalNoche = 0;
    }
    

    //Construtores del los atributos 
    public Havitacion(String numeroPiso, String tipoHavitacion, double precio, boolean estado, boolean condicion) {
        this.numeroPiso = numeroPiso;
        this.tipoHavitacion = tipoHavitacion;
        this.precio = precio;
        this.estado = estado;
        this.condicion = condicion;
        resultadosnoches();
        
    }
    //precio por las noches 
    public void resultadosnoches(){
        double calculo= this.precio;
        if (this.tipoHavitacion != null) {
            if (this.tipoHavitacion.equalsIgnoreCase("Simple")) {
                calculo += this.precio*40;   
            } else if (this.tipoHavitacion.equalsIgnoreCase("Doble")) {
                calculo += this.precio*60;   
        }
        
    } 
  }

   //getters & setters
    public String getNumeroPiso() {
        return numeroPiso;
    }

    public void setNumeroPiso(String numeroPiso) {
        this.numeroPiso = numeroPiso;
    }

    public String getTipoHavitacion() {
        return tipoHavitacion;
    }

    public void setTipoHavitacion(String tipoHavitacion) {
        this.tipoHavitacion = tipoHavitacion;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public boolean isCondicion() {
        return condicion;
    }

    public void setCondicion(boolean condicion) {
        this.condicion = condicion;
    }

    public double getTotalNoche() {
        return totalNoche;
    }

    public void setTotalNoche(double totalNoche) {
        this.totalNoche = totalNoche;
    }
    

    //para debolver los datos 
    @Override
    public String toString() {
        return "Havitacion{" + "numeroPiso=" + numeroPiso + ", tipoHavitacion=" + tipoHavitacion + ", precio=" + precio + ", estado=" + estado + ", condicion=" + condicion + ", totalNoche=" + totalNoche + '}';
    }
    
    
}    
