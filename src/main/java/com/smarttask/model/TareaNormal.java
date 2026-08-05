package com.smarttask.model;

/**
 * Representa una tarea de tipo normal.
 */
public class TareaNormal extends Tarea {

    public TareaNormal(int id, String nombre) {
        super(id, nombre);
    }

    @Override
    public String toString() {
        return "[NORMAL] ID: " + getId() + " | " + getNombre() + " | Completado: " + isCompletado();
    }
}
