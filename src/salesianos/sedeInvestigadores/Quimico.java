package salesianos.sedeInvestigadores;


import java.util.ArrayList;
import java.util.Collections;

public class Quimico extends Investigador implements TrabajoDual {

    private ArrayList<String> elementos;

    public Quimico(String nombre, String especialidad, double sueldo) {

        super(nombre, especialidad, sueldo);

        elementos = new ArrayList<>();
    }

    public void agregarElemento(String elemento) {

        elementos.add(elemento);
    }

    @Override
    public String estadoSueldo() {

        if(sueldo < 1200) {

            return "El quimico solicita aumento.";
        }

        return "Sueldo correcto.";
    }

    @Override
    public void trabajar() {

        Collections.reverse(elementos);

        System.out.println("Elementos invertidos:");
        System.out.println(elementos);
    }

    // HACE EL TRABAJO DEL BIOLOGO

    @Override
    public void trabajoDual() {

        Collections.sort(elementos,
                (a, b) -> Integer.compare(a.length(), b.length()));

        if(!elementos.isEmpty()) {

            elementos.remove(elementos.size() - 1);
        }

        System.out.println("Lista ordenada:");
        System.out.println(elementos);
    }
}