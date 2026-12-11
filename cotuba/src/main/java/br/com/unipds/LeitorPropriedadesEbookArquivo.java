package br.com.unipds;

import jakarta.enterprise.context.ApplicationScoped;

import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

@ApplicationScoped
public class LeitorPropriedadesEbookArquivo implements LeitorPropriedadesEbook {

    @Override
    public void ler(Path diretorioDosMD, Ebook ebook) {

        Path arquivoProperties = diretorioDosMD.resolve("ebook.properties");

        if (!arquivoProperties.toFile().exists()) {
            throw new IllegalStateException("Arquivo ebook.properties não encontrado em: " + arquivoProperties);
        }

        Properties properties = new Properties();
        try (Reader reader = Files.newBufferedReader(arquivoProperties, StandardCharsets.UTF_8)) {
            properties.load(reader);
        } catch (IOException e) {
            throw new IllegalStateException("Erro ao ler arquivo: " + arquivoProperties, e);
        }

        String propriedadeTitulo = "cotuba.ebook.titulo";
        String titulo = properties.getProperty(propriedadeTitulo);
        validarPropriedade(titulo, propriedadeTitulo);

        String propriedadeAutor = "cotuba.ebook.autor";
        String autor = properties.getProperty(propriedadeAutor);
        validarPropriedade(autor, propriedadeTitulo);

        ebook.setTitulo(properties.getProperty("cotuba.ebook.titulo"));
        ebook.setAutor(properties.getProperty("cotuba.ebook.autor"));
    }

    private static void validarPropriedade(String valor, String propriedade) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("Propriedade inválida: " + propriedade);
        }
    }
}
