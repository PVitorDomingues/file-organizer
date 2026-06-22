package com.portfolio.fileorganizer.controller;

import com.portfolio.fileorganizer.service.FileOrganizerService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/arquivos")
public class FileController {

    private final FileOrganizerService fileOrganizerService;

    public FileController(FileOrganizerService fileOrganizerService) {
        this.fileOrganizerService = fileOrganizerService;
    }

    @PostMapping("/organizar")
    public String organizar(@RequestParam String caminhoPasta) {
        return fileOrganizerService.organizarDiretorio(caminhoPasta);
    }
}