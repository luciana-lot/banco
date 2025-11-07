/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author lucia
 */
public class Ccajero {
    //atributos
    int id;
    int ndiez;
    int nveinte;
    int ncincuenta;
    int ncien;
    Boolean estado;
    //constructo vacio y con parametros
    public Ccajero(){
        
    }
    //sobrecarga de metodos(poliformismo)
    public Ccajero(int id,int ndiez, int nveinte,int ncincuenta,int ncien,Boolean estado){
        this.id=id;
        this.ndiez=ndiez;
        this.nveinte=nveinte;
        this.ncincuenta=ncincuenta;
        this.ncien=ncien;
        this.estado=estado;
    }
    
    //metodos para sacar atributos del objeto (get)
    public int getId() {
        return id;
    }

    public int getNdiez() {
        return ndiez;
    }

    public int getNveinte() {
        return nveinte;
    }

    public int getNcincuenta() {
        return ncincuenta;
    }

    public int getNcien() {
        return ncien;
    }

    public Boolean getEstado() {
        return estado;
    }
    
}
