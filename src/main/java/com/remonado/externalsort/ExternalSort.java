package com.remonado.externalsort;

import java.io.*;
import java.util.*;

public class ExternalSort {
    public static void main(String[] args) {
        try { //busca los chunks generados, en este caso 17 y los almacena en un arraylist
            List<File> tempFiles = new ArrayList<>();
            String chunksPath = "src/main/resources/chunks/";
            for (int i = 1; i <= 17; i++) {
                File file = new File(
                        chunksPath + "chunk_" + i + ".dat"
                );

                tempFiles.add(file);
            }
            sortChunkFiles(tempFiles); //funcion utilizada para ordenar todos los archivos por separado
            mergeFiles(tempFiles, "ordenados.txt"); //funcion para unir todos los archivos en uno solo

            System.out.println("Archivo ordenado generado correctamente.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }




    static class Persona { //clase q representa un registro, en este caso de una persona

        int id;
        String nombre;
        String pais;

        public Persona(int id, String nombre, String pais) {
            this.id = id;
            this.nombre = nombre;
            this.pais = pais;
        }

        public static Persona fromLine(String line) {

            String[] parts = line.split(",");

            int id = Integer.parseInt(parts[0]);

            return new Persona(id, parts[1], parts[2]);
        }

        @Override
        public String toString() {
            return id + "," + nombre + "," + pais;
        }
    }
    static class HeapNode { //clase que representa el regstro y su buffer

        Persona persona;
        BufferedReader reader;

        public HeapNode(Persona persona,
                        BufferedReader reader) {

            this.persona = persona;
            this.reader = reader;
        }
    }
    public static void sortChunkFiles(List<File> tempFiles)
            throws Exception {

        for (File file : tempFiles) {

            List<Persona> personas = new ArrayList<>();
            BufferedReader br = new BufferedReader( //almacena el archivo en un buffer
                    new FileReader(file)
            );

            String line;

            while ((line = br.readLine()) != null) {
                personas.add(Persona.fromLine(line)); //guarda las personas del buffer del archivo leido
            }
            br.close();
            Collections.sort(personas, Comparator.comparingInt(p -> p.id)); //ordena por id
            BufferedWriter bw = new BufferedWriter(new FileWriter(file)); //reescribe el archivo ya ordenado
            for (Persona p : personas) {
                bw.write(p.toString());
                bw.newLine();
            }
            bw.close();
            System.out.println(
                    file.getName() + " ordenado."
            );
        }
    }
    public static void mergeFiles(List<File> tempFiles, String outputFile) throws Exception {
        PriorityQueue<HeapNode> minHeap = new PriorityQueue<>(Comparator.comparingInt(node -> node.persona.id));
        //estructura min heap

        List<BufferedReader> readers = new ArrayList<>();
        for (File file : tempFiles) {
            BufferedReader br = new BufferedReader(new FileReader(file), 8192); // obtiene los registros de todos los archivos en un buffer pequeño
            readers.add(br);
            String line = br.readLine();
            if (line != null) {
                Persona p = Persona.fromLine(line);
                minHeap.add(new HeapNode(p, br));
            }
        }
        BufferedWriter bw = new BufferedWriter(
                new FileWriter(outputFile)
        );

        while (!minHeap.isEmpty()) { // union de archivos
            HeapNode minNode = minHeap.poll();
            // Escribir menor elemento
            bw.write(minNode.persona.toString());
            bw.newLine();
            // Leer siguiente del mismo archivo
            String nextLine = minNode.reader.readLine();
            if (nextLine != null) {
                Persona nextPersona =
                        Persona.fromLine(nextLine);
                minHeap.add(
                        new HeapNode(nextPersona,
                                minNode.reader)
                );
            }
        }

        bw.close();

        //cierra buffers y borra archivos temporales
        for (BufferedReader br : readers) {
            br.close();
        }
        for (File file : tempFiles) {
            file.delete();
        }
    }
}
