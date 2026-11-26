/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AgenciasyMisiones;

import Tipo_Mision.Tipo;
import Tipo_Mision.Tipo_NoTripulada;

public class Misiones extends Agencia_Espacial{
    private int Idmision = -1;
    private String nombre;
    private String destino;
    private double presupuesto;
    private int duracion_dias;
    private int Idagencia;

    public Misiones(String nombre, String destino, double presupuesto, int duracion_dias, int Idagencia) {
        this.nombre = nombre;
        this.destino = destino;
        this.presupuesto = presupuesto;
        this.duracion_dias = duracion_dias;
        this.Idagencia = Idagencia;
    }
    
    
    
    public int getId(){
        return Idmision;
    }
    
    public int setId(){
        return this.Idmision;
    }

    public String getNombre() {
        return nombre;
    }
    
    public String setNombre(){
        return this.nombre;
    }

    public String getDestino() {
        return destino;
    }

    public double getPresupuesto() {
        return presupuesto;
    }

    public int getDuracion_dias() {
        return duracion_dias;
    }

    public int getIdagencia() {
        return Idagencia;
    }
    
    public int setIdagencia(){
        return this.Idagencia;
    }
}
