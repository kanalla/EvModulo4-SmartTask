package com.smarttask.service;

import com.smarttask.model.Tarea;

import java.util.ArrayList;
import java.util.List;

/**
 * Gestiona la colección de tareas de la aplicación SmartTask.
 */
public class GestorTareas implements Accionable {

    private List<Tarea> tareas;
    private int siguienteId;

    public GestorTareas() {
        this.tareas = new ArrayList<>();
        this.siguienteId = 1;
    }

    @Override
    public void agregarTarea(Tarea tarea) {
        tarea.setId(siguienteId);
        siguienteId++;
        tareas.add(tarea);
    }

    @Override
    public void listarTareas() {
        System.out.println("TAREAS ACTIVAS");
        for (Tarea tarea : tareas) {
            if (!tarea.isCompletado()) {
                System.out.println(tarea.toString());
            }
        }

        System.out.println("TAREAS COMPLETADAS");
        for (Tarea tarea : tareas) {
            if (tarea.isCompletado()) {
                System.out.println(tarea.toString());
            }
        }
    }

    @Override
    public void eliminarTarea(int id) {
        Tarea encontrada = buscarPorId(id);
        if (encontrada == null) {
            System.out.println("Tarea no encontrada.");
            return;
        }
        tareas.remove(encontrada);
    }

    @Override
    public void marcarComoCompletada(int id) {
        Tarea encontrada = buscarPorId(id);
        if (encontrada == null) {
            System.out.println("Tarea no encontrada.");
            return;
        }
        encontrada.setCompletado(true);
    }

    /**
     * Busca una tarea por su ID utilizando un ciclo simple.
     *
     * @param id identificador de la tarea a buscar.
     * @return la tarea encontrada, o null si no existe.
     */
    public Tarea buscarPorId(int id) {
        for (Tarea tarea : tareas) {
            if (tarea.getId() == id) {
                return tarea;
            }
        }
        return null;
    }

    public List<Tarea> getTareas() {
        return tareas;
    }
}
