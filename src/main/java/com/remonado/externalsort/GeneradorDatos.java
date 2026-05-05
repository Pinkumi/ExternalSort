package com.remonado.externalsort;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Random;

public class GeneradorDatos {

    public static void main(String[] args) throws Exception {

        String[] nombres = { //Arreglo de nombres para poner aleatoriamente
                "Jose", "Maria", "Juan", "Luis",
                "Ana", "Pedro", "Lucia", "Miguel"
        };

        String[] paises = { //Arreglo de paises para colocar aleatoriamente
                "Mexico", "USA", "Canada",
                "Argentina", "Chile", "Peru"
        };

        Random random = new Random();
        long targetSize = 3L * 1024 * 1024 * 1024; // maximo tamaño, use 3GB ya que no cuento con mucho
        // almacenamiento libre en mi computador
        long currentSize = 0;
        BufferedWriter bw = new BufferedWriter( //creamos el archivo
                new FileWriter("personas.txt"),
                1024 * 1024
        );

        while(currentSize < targetSize) { //Mientras no lleguemos a la cantidad de bytes definidos
            int id = random.nextInt(999999999);//id aleatoria del 0 al 99999999
            String nombre =
                    nombres[random.nextInt(nombres.length)]; //nombre aleatorio del arreglo de nombres
            String pais =
                    paises[random.nextInt(paises.length)]; //Pais aleatorio del arreglo de paises
            String linea =
                    id + "," + nombre + "," + pais; //creamos la linea a escribir

            bw.write(linea);//la escribimos en el archivo
            bw.newLine(); //salto de linea
            currentSize +=
                    linea.getBytes(StandardCharsets.UTF_8).length + 1; //obtenemos el tamaño de la linea para seguir comparando
        }
        bw.close();
        System.out.println("Archivo generado.");
    }
}