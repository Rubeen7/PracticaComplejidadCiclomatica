package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class MainTest {

    // Camino 1: alguna nota fuera de rango
    @Test
    void notaInvalida() {
        assertEquals("Error: nota no válida",
                Main.calcularResultado(-1, 5, 5, 80));
    }

    // Camino 2: asistencia fuera de rango
    @Test
    void asistenciaInvalida() {
        assertEquals("Error: asistencia no válida",
                Main.calcularResultado(5, 5, 5, 150));
    }

    // Camino 3: asistencia < 75
    @Test
    void noAptoPorFaltas() {
        assertEquals("No apto por faltas",
                Main.calcularResultado(9, 9, 9, 74));
    }

    // Camino 4: nota final < 5
    @Test
    void suspenso() {
        assertEquals("Suspenso",
                Main.calcularResultado(3, 3, 3, 80));
    }

    // Camino 5: 5 <= nota final < 9
    void aprobado() {
        assertEquals("Aprobado",
                Main.calcularResultado(6, 6, 6, 80));
    }

    // Camino 6: nota final >= 9
    @Test
    void sobresaliente() {
        assertEquals("Sobresaliente",
                Main.calcularResultado(10, 10, 10, 80));
    }
}