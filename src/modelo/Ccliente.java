/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author lucia
 */
public class Ccliente {
    //atributos
    int id;
    String nombres;
    String apellidos;
    String telefono;
    String ciudad;
    int ncuenta;
    double saldo;
    Boolean estado;
    //constructo vacio y con parametros
    public Ccliente(){
        
    }
    //sobrecarga de metodos(poliformismo)
    public Ccliente(int id, String nombres, String apellidos, String telefono, String ciudad,int ncuenta,double saldo, boolean estado){
        this.id=id;
        this.nombres=nombres;
        this.apellidos=apellidos;
        this.ciudad=ciudad;
        this.telefono=telefono;
        this.ncuenta=ncuenta;
        this.saldo=saldo;
        this.estado=estado;
    }
    //metodos para sacar atributos del objeto (get)
    public int getId() {
        return id;
    }
    public String getNombres() {
        return nombres;
    }
    public String getApellidos() {
        return apellidos;
    }
    public String getTelefono() {
        return telefono;
    }

    public String getCiudad() {
        return ciudad;
    }

    public int getNcuenta() {
        return ncuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public Boolean getEstado() {
        return estado;
    }
}
