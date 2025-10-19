package org.example.service;

import com.codechads.domain.Estudiante;
import com.codechads.domain.Nivel;
import java.util.Collections;
import java.util.List;

public class EvaluacionService {

    public void calcularNotas(Estudiante e) {
        List<Integer> notas = e.getNotas();
        int nota1 = notas.get(0);
        int nota2 = notas.get(1);
        int nota3 = notas.get(2);

        int nota4 = (nota2 < 60) ? 100 : nota2;
        int nota5 = (nota1 + nota3 > 150) ? 95 : 70;

        e.agregarNota(nota4);
        e.agregarNota(nota5);
    }

    public void mostrarResultados(Estudiante e) {
        List<Integer> notas = e.getNotas();
        System.out.println("Alumno: " + e.getNombre());
        System.out.println("Notas: " + notas);

        int aprobadas = (int) notas.stream().filter(n -> n >= 60).count();
        if (aprobadas == 5)
            System.out.println("Resultado: Aprobaste todas. ¡Backend Sensei!");
        else if (aprobadas == 0)
            System.out.println("Resultado: No aprobaste ninguna. ¡Sos un clon de frontend!");
        else
            System.out.println("Resultado: Algunas aprobadas. Sos un refactor en progreso.");

        mostrarMayorSalto(notas);
        mostrarProgreso(notas);
        mostrarOrdenadas(notas);
        mostrarNivel(e.getTotal());
    }

    private void mostrarMayorSalto(List<Integer> notas) {
        int mayorSalto = 0, desde = 0;
        for (int i = 0; i < notas.size() - 1; i++) {
            int salto = Math.abs(notas.get(i + 1) - notas.get(i));
            if (salto > mayorSalto) {
                mayorSalto = salto;
                desde = i;
            }
        }
        System.out.println("Mayor salto: " + mayorSalto + " puntos entre prueba " + (desde + 1) + " y " + (desde + 2));
    }

    private void mostrarProgreso(List<Integer> notas) {
        boolean progresivo = true;
        for (int i = 0; i < notas.size() - 1; i++) {
            if (notas.get(i + 1) <= notas.get(i)) progresivo = false;
        }
        if (progresivo)
            System.out.println("¡Nivel PROGRESIVO! Sos un Stone Chad en crecimiento 📈");
    }

    private void mostrarOrdenadas(List<Integer> notas) {
        List<Integer> copia = notas.stream().toList();
        copia = copia.stream().sorted(Collections.reverseOrder()).toList();
        System.out.println("Notas ordenadas: " + copia);
    }

    private void mostrarNivel(int total) {
        Nivel nivel;
        if (total < 250) nivel = Nivel.NORMIE;
        else if (total < 350) nivel = Nivel.SOFT_CHAD;
        else if (total < 450) nivel = Nivel.CHAD;
        else nivel = Nivel.STONE_CHAD;
        System.out.println("Nivel final: " + nivel.getDescripcion());
    }
}
