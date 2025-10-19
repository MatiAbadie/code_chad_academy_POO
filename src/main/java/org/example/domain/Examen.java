package org.example.domain;

import java.util.ArrayList;
import java.util.List;

public class Estudiante {
    private String nombre;
    private List<Integer> notas;

    public Estudiante(String nombre, int nota1, int nota2, int nota3) {
        this.nombre = nombre;
        this.notas = new ArrayList<>();
        notas.add(nota1);
        notas.add(nota2);
        notas.add(nota3);
    }

    public String getNombre() {
        return nombre;
    }

    public List<Integer> getNotas() {
        return notas;
    }

    public void agregarNota(int nota) {
        notas.add(nota);
    }

    public int getTotal() {
        return notas.stream().mapToInt(Integer::intValue).sum();
    }

    public double getPromedio() {
        return getTotal() / (double) notas.size();
    }
}
