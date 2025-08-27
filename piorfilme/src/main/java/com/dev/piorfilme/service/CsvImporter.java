package com.dev.piorfilme.service;

import com.dev.piorfilme.entities.Movie;
import com.dev.piorfilme.repositories.MoviesRepository;
import com.opencsv.CSVParserBuilder;
import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.FileReader;
import java.util.List;

@Service
public class CsvImporter {

    @Autowired
    private MoviesRepository moviesRepository;

    @Transactional
    public void importCsv(String filePath) {
        try (CSVReader reader = new CSVReaderBuilder(new FileReader(filePath))
                .withCSVParser(new CSVParserBuilder().withSeparator(';').build())
                .build()) {

            List<String[]> rows = reader.readAll();

            for (int i = 1; i < rows.size(); i++) {
                String[] row = rows.get(i);

                Movie movie = new Movie();
                movie.setYearMovie(row[0]);
                movie.setTitle(row[1]);
                movie.setStudios(row[2]);
                movie.setProducers(row[3]);
                movie.setWinner("yes".equalsIgnoreCase(row[4]));

                moviesRepository.save(movie);
            }
        } catch (Exception e) {
            throw new RuntimeException("Erro ao importar CSV", e);
        }
    }
}
