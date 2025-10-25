
import java.io.Serializable;
import java.util.Collections;
import java.util.List;

public class Vehiculo implements Serializable {
    int id;
    String modelo;
    String marca;
    int ano;
    String descripcion;

    public Vehiculo(int id,String modelo, String marca, int ano, String descripcion){
        this.id=id;
        this.modelo=modelo;
        this.marca=marca;
        this.ano=ano;
        this.descripcion=descripcion;
    }
    public Vehiculo(String modelo, String marca, int ano, String descripcion) {
        this.modelo = modelo;
        this.marca = marca;
        this.ano = ano;
        this.descripcion = descripcion;
    }

    public int getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getAno() {
        return ano;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }


    public String toString(){
        List<String> cadena;
        cadena = Collections.singletonList("Id :"+getId()+" Modelo: " + getModelo() + " Marca: " + getMarca() + "Ano: " + getAno() + "Descripcion: " + getDescripcion());
        return cadena.toString();
    }
}