package com.smarttask.service;

import com.smarttask.model.Tarea;
import com.smarttask.model.TareaNormal;
import com.smarttask.model.TareaUrgente;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class GestorTareasTest {

    private GestorTareas gestor;

    @BeforeEach
    void setUp() {
        gestor = new GestorTareas();
    }

    @Test
    void testAgregarTarea() {
        Tarea tarea = new TareaNormal(0, "Comprar insumos");
        gestor.agregarTarea(tarea);

        assertEquals(1, tarea.getId());
        assertEquals(1, gestor.getTareas().size());

        Tarea segunda = new TareaUrgente(0, "Entregar informe", 3);
        gestor.agregarTarea(segunda);

        assertEquals(2, segunda.getId());
        assertEquals(2, gestor.getTareas().size());
    }

    @Test
    void testListarTareas() {
        gestor.agregarTarea(new TareaNormal(0, "Tarea activa"));
        Tarea completada = new TareaUrgente(0, "Tarea completada", 5);
        gestor.agregarTarea(completada);
        gestor.marcarComoCompletada(completada.getId());

        ByteArrayOutputStream salida = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(salida));

        gestor.listarTareas();

        System.setOut(originalOut);
        String resultado = salida.toString();

        assertTrue(resultado.contains("TAREAS ACTIVAS"));
        assertTrue(resultado.contains("TAREAS COMPLETADAS"));
        assertTrue(resultado.contains("Tarea activa"));
        assertTrue(resultado.contains("Tarea completada"));
    }

    @Test
    void testMarcarComoCompletada() {
        Tarea tarea = new TareaNormal(0, "Revisar código");
        gestor.agregarTarea(tarea);

        assertFalse(tarea.isCompletado());

        gestor.marcarComoCompletada(tarea.getId());

        assertTrue(tarea.isCompletado());
    }
}
