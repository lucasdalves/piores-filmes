package com.dev.piorfilme.service;

import com.dev.piorfilme.entities.Movie;
import com.dev.piorfilme.entities.MovieOut;
import com.dev.piorfilme.entities.WorstMovies;
import com.dev.piorfilme.repositories.MoviesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class WorstMoviesService {

    @Autowired
    private MoviesRepository repository;



    public WorstMovies fetchWorstMovies() {
        WorstMovies worstMovies = new WorstMovies();
        List<Movie> movies = repository.fetch();


        List<MovieOut> allMovies = new ArrayList<>();
        Optional<MovieOut> min;
        Optional<MovieOut> max;
        List<Movie> moviesAux = new ArrayList<>();
        Movie lastMovie = null;

        for (int i=0; i<movies.size();i++){
            boolean alreadyRead = false;
            for(MovieOut movie : allMovies){
                if (movie.getProducer().equals(movies.get(i).getProducers())) {
                    alreadyRead = true;
                    break;
                }
            }

            if(alreadyRead){
                continue;
            }

            int index = i;
            moviesAux = movies.stream().filter(m -> m.getProducers().equals(movies.get(index).getProducers())).toList();

            for(int x =0; x<moviesAux.size()-1;x++){
                int interval = Integer.parseInt(moviesAux.get(x).getYearMovie()) - Integer.parseInt(moviesAux.get(x+1).getYearMovie());
                MovieOut m = new MovieOut();
                m.setInterval(interval);
                m.setProducer(moviesAux.get(x).getProducers());
                m.setPreviousWin(Integer.parseInt(moviesAux.get(x+1).getYearMovie()));
                m.setFollowingWin(Integer.parseInt(moviesAux.get(x).getYearMovie()));
                allMovies.add(m);
            }

        }

        Integer minInterval = allMovies.stream()
                .map(MovieOut::getInterval)
                .min(Integer::compareTo)
                .orElse(null);

        Integer maxInterval = allMovies.stream()
                .map(MovieOut::getInterval)
                .max(Integer::compareTo)
                .orElse(null);

        worstMovies.setMin(allMovies.stream()
                .filter(m -> m.getInterval() != null && m.getInterval().equals(minInterval))
                .toList());

        worstMovies.setMax(allMovies.stream()
                .filter(m -> m.getInterval() != null && m.getInterval().equals(maxInterval))
                .toList());

        return worstMovies;
    }
}
