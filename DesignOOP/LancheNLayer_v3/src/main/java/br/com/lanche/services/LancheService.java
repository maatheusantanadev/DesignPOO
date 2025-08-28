package br.com.lanche.services;

import br.com.lanche.models.Lanche;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class LancheService {
    private static final String PASTA_IMAGENS = "produto_imagens/";

    // Salvar imagem com id do lanche
    public String salvarImagem(Lanche lanche) throws IOException {
        String caminhoImagemOriginal = lanche.getCaminhoImagem();

        Files.createDirectories(Paths.get(PASTA_IMAGENS));

        String extensao = getExtensaoArquivo(caminhoImagemOriginal);
        String nomeArquivo = lanche.getId() + extensao;

        Path destino = Paths.get(PASTA_IMAGENS + nomeArquivo);

        Files.copy(Paths.get(caminhoImagemOriginal), destino, StandardCopyOption.REPLACE_EXISTING);

        return destino.toString();
    }

    // Excluir imagem
    public boolean excluirImagem(Lanche lanche) throws IOException {
        String extensao = getExtensaoArquivo(lanche.getCaminhoImagem());
        Path caminhoImagem = Paths.get(PASTA_IMAGENS + lanche.getId() + extensao);

        if (Files.exists(caminhoImagem)) {
            Files.delete(caminhoImagem);
            return true;
        }
        return false;
    }

    // Substituir imagem
    public String substituirImagem(Lanche lanche, String novoCaminhoImagem) throws IOException {
        excluirImagem(lanche);

        lanche.setCaminhoImagem(novoCaminhoImagem);

        return salvarImagem(lanche);
    }

    private String getExtensaoArquivo(String caminhoArquivo) {
        int i = caminhoArquivo.lastIndexOf(".");
        return (i > 0) ? caminhoArquivo.substring(i) : "";
    }
}
