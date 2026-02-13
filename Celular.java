package Celular;

public class Celular {
    private String marca;
    private String modelo;
    private int almacenamiento;

    //Constructor vacio
    public Celular(){

    }
    //Constructor con parámetros
    public Celular(String marca, String modelo, int almacenamiento){
        this.marca = marca;
        this.modelo = modelo;
        this.almacenamiento = almacenamiento;
    }

    //Getters & Setters


    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAlmacenamiento() {
        return almacenamiento;
    }

    public void setAlmacenamiento(int almacenamiento) {
        this.almacenamiento = almacenamiento;
    }

    // to String
    public String toString(){
        return "Celular{" +
                "marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", almacenamiento=" + almacenamiento + "GB" +
                '}';



    }

}
