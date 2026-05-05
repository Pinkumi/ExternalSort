package com.remonado.externalsort;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class DivisorArchivo {

    public static void main(String[] args) throws Exception {
        String inputFile = "personas.txt"; //nombre del archivo a dividir
        long maxChunkSize = 200L * 1024 * 1024; // archivos temporales de 200 MB
        // Carpeta destino dentro de resources
        String outputDir = "src/main/resources/chunks";
        // Crear carpeta si no existe
        Path outputPath = Paths.get(outputDir);
        if (!Files.exists(outputPath)) {
            Files.createDirectories(outputPath);
        }
        BufferedReader br = new BufferedReader(
                new FileReader(inputFile)
        );
        int chunkIndex = 1; //indice de archivo temporal
        long currentSize = 0;
        BufferedWriter bw = new BufferedWriter(
                new FileWriter(
                        outputDir + "/chunk_" + chunkIndex + ".dat" //creacion del archivo temporal
                )
        );
        String line;
        while ((line = br.readLine()) != null) {//mientras haya lineas por leer en el archivo
            long lineSize =
                    line.getBytes().length +
                            System.lineSeparator().getBytes().length; //obtenemos el tamaño de la linea
            // Si excede tamaño creamos un nuevo chunk
            if (currentSize + lineSize > maxChunkSize) { //si aun tiene espacio escribimos en el chunk
                bw.close();
                chunkIndex++;
                bw = new BufferedWriter(
                        new FileWriter(
                                outputDir + "/chunk_" + chunkIndex + ".dat"
                        )
                );
                currentSize = 0;
            }
            bw.write(line);
            bw.newLine();
            currentSize += lineSize;
        }
        bw.close();
        br.close();
        System.out.println("Chunks generados en: " + outputDir);
    }
}