package com.dev.piorfilme.controller;

import com.dev.piorfilme.entities.WorstMovies;
import com.dev.piorfilme.service.WorstMoviesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class WorstMoviesController {

    @Autowired
    private WorstMoviesService worstMoviesService;

    @GetMapping("/worst-movies")
    public WorstMovies fetchWorstMovies(){
        return worstMoviesService.fetchWorstMovies();
    }

}
