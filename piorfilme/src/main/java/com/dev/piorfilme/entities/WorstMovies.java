package com.dev.piorfilme.entities;

import lombok.Getter;

import java.util.List;

public class WorstMovies {
    private List<MovieOut> min;
    private List<MovieOut> max;

    public void setMin(List<MovieOut> min) {
        this.min = min;
    }

    public void setMax(List<MovieOut> max) {
        this.max = max;
    }
}
