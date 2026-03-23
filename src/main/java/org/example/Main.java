package org.example;

import java.util.Scanner;


public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Lectura de datos
        System.out.print("Introduce la nota del examen (0-10): ");
        double examen = scanner.nextDouble();

        System.out.print("Introduce la nota de prácticas (0-10): ");
        double practicas = scanner.nextDouble();

        System.out.print("Introduce la nota del proyecto (0-10): ");
        double proyecto = scanner.nextDouble();

        System.out.print("Introduce el porcentaje de asistencia (0-100): ");
        double asistencia = scanner.nextDouble();

        scanner.close();

        //Procesamiento y salida
        String resultado = calcularResultado(examen, practicas, proyecto, asistencia);
        System.out.println(resultado);
    }

    public static String calcularResultado(double examen, double practicas, double proyecto, double asistencia) {

        // Regla 1 Validar notas
        if (examen < 0 || examen > 10 ||
                practicas < 0 || practicas > 10 ||
                proyecto < 0 || proyecto > 10) {
            return "Error: nota no válida";
        }

        // Regla 2 Validar asistencia
        if (asistencia < 0 || asistencia > 100) {
            return "Error: asistencia no válida";
        }

        // Regla 3 Comprobar asistencia mínima
        if (asistencia < 75) {
            return "No apto por faltas";
        }

        // Regla 4 Calcular nota final
        double notaFinal = examen * 0.5 + practicas * 0.3 + proyecto * 0.2;

        // Reglas 5, 6 y 7 Determinar calificación
        if (notaFinal < 5) {
            return "Suspenso";
        } else if (notaFinal < 9) {
            return "Aprobado";
        } else {
            return "Sobresaliente";
        }
    }
}


