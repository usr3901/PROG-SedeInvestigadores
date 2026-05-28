package salesianos.sedeInvestigadores;

public abstract class Investigador {

    protected String nombre;
    protected String especialidad;
    protected double sueldo;

    public Investigador(String nombre, String especialidad, double sueldo) {

        this.nombre = nombre;
        this.especialidad = especialidad;
        this.sueldo = sueldo;
    }

    // GETTERS

    public String getNombre() {
        return nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public double getSueldo() {
        return sueldo;
    }

    // SETTERS

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }

    // METODOS

    public void identificacion() {

        System.out.println("Nombre: " + nombre);
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Sueldo: " + sueldo);
    }

    public int suma(int a, int b) {

        return a + b;
    }

    public int resta(int a, int b) {

        return a - b;
    }

    // ABSTRACTOS

    public abstract String estadoSueldo();

    public abstract void trabajar();
}