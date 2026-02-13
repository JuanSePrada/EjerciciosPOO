package Celular;

public class MainCelular {
    public static void main(String[] args){

        //Constructor vacío
        Celular celular1 = new Celular();
        celular1.setModelo("Huawei");
        celular1.setMarca("S23");
        celular1.setAlmacenamiento(256);

        //Constructor con parámetros
        Celular celular2 = new Celular("Apple", "iPhone 17", 128);

        System.out.println(celular1);
        System.out.println("----------------------");
        System.out.println(celular2);
        System.out.println("----------------------");
        System.out.println(celular2.getModelo());
        System.out.println("----------------------");


    }
}
