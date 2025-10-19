package org.example;


import java.util.List;

public class Main {
    public static void main(String[] args) {
        EvaluacionService evaluacionService = new EvaluacionService();
        RankingService rankingService = new RankingService();

        // Crear estudiantes
        Estudiante e1 = new Estudiante("Matías", 70, 55, 80);
        Estudiante e2 = new Estudiante("Ana", 60, 65, 70);
        Estudiante e3 = new Estudiante("Luis", 100, 90, 85);
        Estudiante e4 = new Estudiante("Sofía", 40, 50, 60);

        // Calcular notas y mostrar resultados individuales
        List<Estudiante> estudiantes = List.of(e1, e2, e3, e4);
        for (Estudiante e : estudiantes) {
            evaluacionService.calcularNotas(e);
            evaluacionService.mostrarResultados(e);
            System.out.println();
        }

        // Mostrar ranking general
        rankingService.mostrarRanking(estudiantes);
    }
}
