// El archivo pertenece al paquete "modelo"
package modelo;

public class Estudiante {
    private String nombre;
    private String carrera;

    public Estudiante(String nombre, String carrera) {
        this.nombre = nombre;
        this.carrera = carrera;
    }

    public String saludar() {
        return "Soy un estudiante";
    }

    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Carrera: " + carrera);
    }
}