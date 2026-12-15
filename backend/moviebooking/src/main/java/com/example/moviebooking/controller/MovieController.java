package com.example.moviebooking.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.moviebooking.DTO.RequestDTO.MovieRequestDTO;
import com.example.moviebooking.DTO.ResponseDTO.MovieResponseDTO;
import com.example.moviebooking.service.MovieService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController
@RequestMapping("/movie")
public class MovieController 
{
    private final MovieService movieService;
    
    public MovieController(MovieService movieService)
    {
        this.movieService=movieService;
    }

    @PostMapping("/create")
    public ResponseEntity<MovieResponseDTO> createMovie(@RequestBody MovieRequestDTO movieReq)
    {
        MovieResponseDTO response = movieService.createMovie(movieReq.getTitle(), movieReq.getDescription(), movieReq.getGenre());
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/{title}")
    public ResponseEntity<MovieResponseDTO> searchMovie(@PathVariable String title)
    {
        MovieResponseDTO response = movieService.searchMovieByTitle(title);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("/{title}/title")
    public ResponseEntity<MovieResponseDTO> updateMovieTitle(@PathVariable String title,@RequestParam String newTitle)
    {
        MovieResponseDTO response = movieService.updateMovieTitle(title,newTitle);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("/{title}/description")
    public ResponseEntity<MovieResponseDTO> updateMovieDescription(@PathVariable String title,@RequestParam String description)
    {
        MovieResponseDTO response = movieService.updateMovieDescription(title,description);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("/{title}/genre")
    public ResponseEntity<MovieResponseDTO> updateMovieGenre(@PathVariable String title,@RequestParam String genre)
    {
        MovieResponseDTO response = movieService.updateMovieGenre(title,genre);
        return new ResponseEntity<>(response, HttpStatus.OK);
    } 
}
