package com.orbiplan.api.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class FileStorageService {

    // Lee la ruta desde application.properties (ej. /opt/orbiplan_archivos/) [cite: 173]
    @Value("${orbiplan.storage.path}")
    private String storagePath;

    public String guardarArchivoFisico(MultipartFile file) throws IOException {
        if (file.isEmpty()) {
            throw new RuntimeException("El archivo está vacío");
        }

        // Crear directorio si no existe
        File directorio = new File(storagePath);
        if (!directorio.exists()) {
            directorio.mkdirs();
        }

        // Generar nombre único para evitar colisiones
        String nombreArchivoUnico = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
        Path rutaDestino = Paths.get(storagePath + nombreArchivoUnico);

        // Guardar archivo físicamente
        Files.copy(file.getInputStream(), rutaDestino);

        return rutaDestino.toString(); // Retorna la ruta para guardarla en MySQL
    }
}