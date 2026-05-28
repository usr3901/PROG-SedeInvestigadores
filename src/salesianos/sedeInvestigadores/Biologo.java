package salesianos.sedeInvestigadores;

import java.util.ArrayList;
import java.util.Collections;

public class Biologo extends Investigador implements TrabajoDual {

    private ArrayList<String> especimenes;

    public Biologo(String nombre, String especialidad, double sueldo) {

        super(nombre, especialidad, sueldo);

        especimenes = new ArrayList<>();
    }

    public void agregarEspecimen(String especimen) {

        especimenes.add(especimen);
    }

    @Override
    public String estadoSueldo() {

        if(sueldo < 1500) {

            return "El biologo solicita aumento.";
        }

        return "Sueldo correcto.";
    }

    @Override
    public void trabajar() {

        Collections.sort(especimenes,
                (a, b) -> Integer.compare(a.length(), b.length()));

        if(!especimenes.isEmpty()) {

            especimenes.remove(especimenes.size() - 1);
        }

        System.out.println("Lista ordenada:");
        System.out.println(especimenes);
    }

    // HACE EL TRABAJO DEL QUIMICO

    @Override
    public void trabajoDual() {

        Collections.reverse(especimenes);

        System.out.println("Lista invertida:");
        System.out.println(especimenes);
    }
}