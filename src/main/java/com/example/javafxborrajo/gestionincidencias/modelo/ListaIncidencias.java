package com.example.javafxborrajo.gestionincidencias.modelo;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class ListaIncidencias {
    private ObservableList<Incidencia> ListaIncidencias;

    public ListaIncidencias() {
        ListaIncidencias = FXCollections.observableArrayList();
        cargarDatosPorDefecto();

    }

    public ListaIncidencias(ObservableList<Incidencia> listaIncidencias) {
        ListaIncidencias = listaIncidencias;
    }

    public void addIncidencia(Incidencia incidencia) {
        if(incidencia != null) {
            this.ListaIncidencias.add(incidencia);
        }

    }

    public ObservableList<Incidencia> getListaIncidencias() {
        return ListaIncidencias;
    }

    public void removeIncidencia(Incidencia incidencia) {
        if(incidencia != null) {
            this.ListaIncidencias.remove(incidencia);
        }

    }
    public void cargarDatosPorDefecto (){
        ListaIncidencias.add(new Incidencia(generarId(), "Sin conexión a internet", "PC-01", Prioridad.Alta, false));
        ListaIncidencias.add(new Incidencia(generarId(),"Monitor no enciende", "PC-08", Prioridad.Media, false));
        ListaIncidencias.add(new Incidencia(generarId(),"Impresora atascada", "Recepción", Prioridad.Alta, true));
        ListaIncidencias.add(new Incidencia(generarId(),"Fallo en servidor de correo", "Servidor-01", Prioridad.Critica, false));
        ListaIncidencias.add(new Incidencia(generarId(),"Teclado con teclas rotas", "Aula-2-PC05", Prioridad.Baja, true));



    }

    public int generarId(){
        int max = 0;
        System.out.println("Número de incidencias: "  + this.ListaIncidencias.size());
        if (this.ListaIncidencias != null) {
            for (Incidencia incidencia : this.ListaIncidencias) {
                System.out.println("Incidencia: " + incidencia.getTitulo() + " " + incidencia.getId());
                if (incidencia.getId() > max) {
                    max = incidencia.getId();
                }
            }
        }
        System.out.println("id generado...." + (max+1));
        return max + 1;
    }
}
