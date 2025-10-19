package org.example.service;

import com.codechads.domain.Estudiante;
import java.util.List;

public class RankingService {

    public void mostrarRanking(List<Estudiante> estudiantes) {
        Estudiante mejorPromedio = obtenerMejorPromedio(estudiantes);
        Estudiante masRegular = obtenerMasRegular(estudiantes);
        Estudiante peorEnPrueba3 = obtenerPeorEnPrueba3(estudiantes);

        System.out.println("\n===== RANKING GENERAL =====");
        System.out.println("Mejor promedio: " + mejorPromedio.getNombre());
        System.out.println("Más regular: " + masRegular.getNombre());
        System.out.println("Peor en prueba 3: " + peorEnPrueba3.getNombre());
    }

    private Estudiante obtenerMejorPromedio(List<Estudiante> estudiantes) {
        return estudiantes.stream()
                .max((a, b) -> Double.compare(a.getPromedio(), b.getPromedio()))
                .orElse(null);
    }

    private Estudiante obtenerMasRegular(List<Estudiante> estudiantes) {
        return estudiantes.stream()
                .min((a, b) -> Integer.compare(rango(a), rango(b)))
                .orElse(null);
    }

    private Estudiante obtenerPeorEnPrueba3(List<Estudiante> estudiantes) {
        return estudiantes.stream()
                .min((a, b) -> Integer.compare(a.getNotas().get(2), b.getNotas().get(2)))
                .orElse(null);
    }

    private int rango(Estudiante e) {
        List<Integer> notas = e.getNotas();
        int max = notas.stream().mapToInt(Integer::intValue).max().orElse(0);
        int min = notas.stream().mapToInt(Integer::intValue).min().orElse(0);
        return max - min;
    }
}
