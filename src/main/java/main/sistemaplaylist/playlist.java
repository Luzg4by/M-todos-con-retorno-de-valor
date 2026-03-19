/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main.sistemaplaylist;

public class playlist {

    String nombre;
    cancion[] canciones = new cancion[20];
    int totalCanciones = 0;

    public playlist(String nombre) {
        this.nombre = nombre;
    }

    public void agregarCancion(cancion c) {

        if (totalCanciones < canciones.length) {

            canciones[totalCanciones] = c;
            totalCanciones++;

        } else {

            System.out.println("Playlist llena");

        }

    }

    public void agregarCancion(String titulo, String artista, int duracion) {

        cancion c = new cancion(titulo, artista, duracion);
        agregarCancion(c);

    }

    public void mostrarPlaylist() {

        System.out.println("Playlist: " + nombre);

        for (int i = 0; i < totalCanciones; i++) {

            System.out.println((i + 1) + " - " + canciones[i].titulo);

        }

    }

    public boolean buscarCancion(String titulo) {

        for (int i = 0; i < totalCanciones; i++) {

            if (canciones[i].titulo.equals(titulo)) {
                return true;
            }

        }

        return false;

    }

    public int duracionTotal() {

        int total = 0;

        for (int i = 0; i < totalCanciones; i++) {

            total += canciones[i].duracion;

        }

        return total;

    }

    public cancion cancionMasLarga() {

        cancion mayor = canciones[0];

        for (int i = 1; i < totalCanciones; i++) {

            if (canciones[i].duracion > mayor.duracion) {

                mayor = canciones[i];

            }

        }

        return mayor;

    }

}