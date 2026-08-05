package com.smarttask.service;

import com.smarttask.model.Tarea;

/**
 * Define las operaciones básicas que debe soportar un gestor de tareas.
 */
public interface Accionable {

    void agregarTarea(Tarea tarea);

    void listarTareas();

    void eliminarTarea(int id);

    void marcarComoCompletada(int id);
}
