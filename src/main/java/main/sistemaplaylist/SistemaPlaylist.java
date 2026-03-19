/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package main.sistemaplaylist;

public class SistemaPlaylist {

    public static void main(String[] args) {

        playlist p = new playlist("Rock");

        p.agregarCancion("Numb", "Linkin Park", 200);
        p.agregarCancion("Bohemian Rhapsody", "Queen", 350);
        p.agregarCancion("Enter Sandman", "Metallica", 330);

        p.mostrarPlaylist();

        System.out.println("Duracion total: " + p.duracionTotal());

        System.out.println("Existe Numb: " + p.buscarCancion("Numb"));

        cancion larga = p.cancionMasLarga();

        System.out.println("Cancion mas larga: " + larga.titulo);

    }

}
