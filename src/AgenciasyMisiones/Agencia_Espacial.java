/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AgenciasyMisiones;


public class Agencia_Espacial {
    
    private int id = -1;
    private String nombre;
    private String Pais;
    private int Fundacion_anio;
    private String Mail;
    
    public Agencia_Espacial(){
        
    }

    public Agencia_Espacial(int id, String nombre, String Pais, int Fundacion_anio, String Mail) {
        this.id = id;
        this.nombre = nombre;
        this.Pais = Pais;
        this.Fundacion_anio = Fundacion_anio;
        this.Mail = Mail;
    }
    
    public int getId(){
        return id;
    }
    
    public int setId(int Id){
        return this.id;
    }
    
    public String getNombre(){
        return nombre;
    }
    
    public String setNombre(){
        return this.nombre;
    }
    
    public String getPais(){
        return Pais;
        
    }
    
    public int getFundacion(){
        return Fundacion_anio;
    }
    
    public String getMail(){
        return Mail;
    }
    
    
}
