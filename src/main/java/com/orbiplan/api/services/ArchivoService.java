package com.orbiplan.api.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ArchivoService {

    @Value("${storage.location}")
    private String storageLocation;

    public String guardarArchivo(MultipartFile file) throws IOException {
        Path root = Paths.get(storageLocation);

        if (!Files.exists(root)) {
            Files.createDirectories(root);
        }

        String nombreArchivo = System.currentTimeMillis() + "_" + file.getOriginalFilename();
        Files.copy(file.getInputStream(), root.resolve(nombreArchivo), StandardCopyOption.REPLACE_EXISTING);

        return nombreArchivo;
    }

    public List<String> listarTodo() {
        try {
            return Files.list(Paths.get(storageLocation))
                    .map(path -> path.getFileName().toString())
                    .collect(Collectors.toList());
        } catch (IOException e) {
            return List.of();
        }
    }
}