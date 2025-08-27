package com.dev.piorfilme;

import com.dev.piorfilme.service.CsvImporter;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class Loader implements CommandLineRunner {


    private CsvImporter importer;

    public void DataLoader(CsvImporter importer) {
        this.importer = importer;
    }

    public Loader(CsvImporter importer) {
        this.importer = importer;
    }

    @Override
    public void run(String... args) {
        importer.importCsv("src/main/resources/Movielist.csv");
    }
}
