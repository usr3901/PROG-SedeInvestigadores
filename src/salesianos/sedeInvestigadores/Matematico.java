package salesianos.sedeInvestigadores;

public class Matematico extends Investigador {

    private int[][] resultadosActuales;

    public Matematico(String nombre, String especialidad, double sueldo) {

        super(nombre, especialidad, sueldo);

        resultadosActuales = new int[][]{
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };
    }

    @Override
    public String estadoSueldo() {

        if(sueldo < 1800) {

            return "El matematico solicita aumento.";
        }

        return "Sueldo correcto.";
    }

    // MULTIPLICA MATRIZ

    public void trabajar(int numero) {

        for(int i = 0; i < resultadosActuales.length; i++) {

            for(int j = 0; j < resultadosActuales[i].length; j++) {

                resultadosActuales[i][j] *= numero;
            }
        }

        mostrarMatriz();
    }

    // SUMA MATRICES

    public void trabajar(int[][] matriz) {

        for(int i = 0; i < resultadosActuales.length; i++) {

            for(int j = 0; j < resultadosActuales[i].length; j++) {

                resultadosActuales[i][j] += matriz[i][j];
            }
        }

        mostrarMatriz();
    }

    @Override
    public void trabajar() {

        System.out.println("El matematico esta trabajando.");
    }

    public void mostrarMatriz() {

        System.out.println("Matriz actual:");

        for(int i = 0; i < resultadosActuales.length; i++) {

            for(int j = 0; j < resultadosActuales[i].length; j++) {

                System.out.print(resultadosActuales[i][j] + " ");
            }

            System.out.println();
        }
    }
}