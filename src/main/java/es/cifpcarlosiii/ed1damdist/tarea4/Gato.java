/**
 * @author mariaelbal
 * modifcaciones azuldelgado
 * subclase gato, métodos que definen la clase, dormir, maullar. atributo pelos
 */
package es.cifpcarlosiii.ed1damdist.tarea4;

public class Gato extends Mamifero {

    public int pelos;

    public Gato(String nombre) {
        super(nombre);
    }

    public int getPelos() {
        return pelos;
    }

    public void setPelos(int pelos) {
        this.pelos = pelos;
    }
    /**
     * Encapsulacion del atributo pelos
     *
     */

    @Override
    void dormir() {
        System.out.println("El gato se pasa todo el día durmiendo");
    }

    void maullar() {
        System.out.println("Es lo que hacen los gatos");
    }

    @Override
    void relacionar(Animal p) {
        System.out.println("Con el gato: " + p.ToString());
    }

}
