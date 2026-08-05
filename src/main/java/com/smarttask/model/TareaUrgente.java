package com.smarttask.model;

/**
 * Representa una tarea de tipo urgente, con un plazo límite en días.
 */
public class TareaUrgente extends Tarea {

    private int diasLimite;

    public TareaUrgente(int id, String nombre, int diasLimite) {
        super(id, nombre);
        this.diasLimite = diasLimite;
    }

    public int getDiasLimite() {
        return diasLimite;
    }

    public void setDiasLimite(int diasLimite) {
        this.diasLimite = diasLimite;
    }

    /**
     * Indica si la tarea urgente está vencida.
     *
     * @return true si diasLimite es menor o igual a 0, false en caso contrario.
     */
    public boolean estaVencida() {
        return diasLimite <= 0;
    }

    @Override
    public String toString() {
        return "[URGENTE] ID: " + getId() + " | " + getNombre() + " | Completado: " + isCompletado()
                + " | Días límite: " + diasLimite;
    }
}
