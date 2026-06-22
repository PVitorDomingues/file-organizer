package com.portfolio.fileorganizer.service;

import org.springframework.stereotype.Service;
import java.io.IOException;
import java.nio.file.*;
import java.util.stream.Stream;

@Service
public class FileOrganizerService {

    public String organizarDiretorio(String caminhoOrigem) {
        Path origem = Paths.get(caminhoOrigem);

        if (!Files.exists(origem) || !Files.isDirectory(origem)) {
            return "Erro: O caminho informado não existe ou não é uma pasta válida.";
        }

        try (Stream<Path> arquivos = Files.list(origem)) {
            long arquivosMovidos = arquivos
                    .filter(Files::isRegularFile) 
                    .mapToLong(arquivo -> moverArquivo(arquivo, origem))
                    .sum();

            return "Sucesso! " + arquivosMovidos + " arquivos foram organizados.";
        } catch (IOException e) {
            return "Erro ao ler a pasta de origem: " + e.getMessage();
        }
    }

    private long moverArquivo(Path arquivo, Path pastaOrigem) {
        String nomeArquivo = arquivo.getFileName().toString();
        String extensao = getExtensao(nomeArquivo).toUpperCase();

        if (extensao.isEmpty()) {
            extensao = "SEM_EXTENSAO";
        }

        Path pastaDestino = pastaOrigem.resolve(extensao + "s");

        try {
            if (!Files.exists(pastaDestino)) {
                Files.createDirectories(pastaDestino);
            }
            Files.move(arquivo, pastaDestino.resolve(nomeArquivo), StandardCopyOption.REPLACE_EXISTING);
            return 1;
        } catch (IOException e) {
            System.err.println("Erro ao mover: " + nomeArquivo + " - " + e.getMessage());
            return 0;
        }
    }

    private String getExtensao(String nomeArquivo) {
        int i = nomeArquivo.lastIndexOf('.');
        if (i > 0) {
            return nomeArquivo.substring(i + 1);
        }
        return "";
    }
}