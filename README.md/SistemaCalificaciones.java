import java.util.Scanner;
public class SistemaCalificaciones {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] nombres = new String[5];
        int[][] notas = new int[5][3];
        double[] promedios = new double[5];

        System.out.println("--- Registro de Estudiantes y Notas ---");
        for (int i = 0; i < 5; i++) {
            System.out.print("\nIngrese el nombre del estudiante " + (i + 1) + ": ");
            nombres[i] = sc.nextLine();

            for (int j = 0; j < 3; j++) {
                notas[i][j] = leerNota(sc, "Nota " + (j + 1) + " para " + nombres[i] + ": ");
            }
            //Calcular promedio por estudiante
            promedios[i] = calcularPromedio(notas[i]);
        }

        mostrarResultados(nombres, notas, promedios);
    }
    public static int leerNota(Scanner sc, String mensaje) {
        int nota = -1;
        while (nota < 0 || nota > 100) {
            try {
                System.out.print(mensaje);
                nota = Integer.parseInt(sc.nextLine());
                if (nota < 0 || nota > 100) {
                    System.out.println("Error: La nota debe estar entre 0 y 100.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un número entero válido.");
            }
        }
        return nota;
    }

    //Calcula el promedio de un array de notas
    public static double calcularPromedio(int[] notas) {
        int suma = 0;
        for (int n : notas) suma += n;
        return suma / (double) notas.length;
    }

    // Determina si aprobó (>= 51)
    public static String determinarEstado(double promedio) {
        return (promedio >= 51) ? "APROBADO" : "REPROBADO";
    }

    //Encuentra la nota más alta de toda la matriz
    public static int encontrarMaximo(int[][] notas) {
        int max = notas[0][0];
        for (int[] fila : notas) {
            for (int n : fila) {
                if (n > max) max = n;
            }
        }
        return max;
    }

    //Encuentra la nota más baja de toda la matriz
    public static int encontrarMinimo(int[][] notas) {
        int min = notas[0][0];
        for (int[] fila : notas) {
            for (int n : fila) {
                if (n < min) min = n;
            }
        }
        return min;
    }

    //Muestra los resultados con formato y cálculos adicionales
    public static void mostrarResultados(String[] nombres, int[][] notas, double[] promedios) {
        System.out.println("\n\n" + "=".repeat(60));
        System.out.printf("%-15s %-15s %-12s %-10s\n", "Estudiante", "Notas", "Promedio", "Estado");
        System.out.println("-".repeat(60));

        double sumaPromedios = 0;
        int aprobados = 0;
        int reprobados = 0;

        for (int i = 0; i < nombres.length; i++) {
            String estado = determinarEstado(promedios[i]);
            if (estado.equals("APROBADO")) aprobados++; else reprobados++;
            
            sumaPromedios += promedios[i];
            
            String notasStr = notas[i][0] + "," + notas[i][1] + "," + notas[i][2];
            System.out.printf("%-15s %-15s %-12.2f %-10s\n", nombres[i], notasStr, promedios[i], estado);
        }
        System.out.println("-".repeat(60));
        System.out.printf("Promedio General del Curso: %.2f\n", (sumaPromedios / 5));
        System.out.println("Nota Máxima del Curso: " + encontrarMaximo(notas));
        System.out.println("Nota Mínima del Curso: " + encontrarMinimo(notas));
        System.out.println("Cantidad de Aprobados: " + aprobados);
        System.out.println("Cantidad de Reprobados: " + reprobados);
    }
}

