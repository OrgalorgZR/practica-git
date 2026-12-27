package principal;

import modelo.Estudiante;

public class Main {
    public static void main(String[] args) {
        Estudiante e = new Estudiante("Ana Perez", "Software");
        System.out.println(e.saludar());
        e.mostrarInformacion();
        Estudiante yo = new Estudiante("Marlon Guevara", "Tecnologias de la Informacion");
        yo.mostrarInformacion();
    }
}