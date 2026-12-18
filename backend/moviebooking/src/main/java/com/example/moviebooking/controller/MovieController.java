package com.example.moviebooking.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.moviebooking.DTO.RequestDTO.MovieRequestDTO;
import com.example.moviebooking.DTO.ResponseDTO.MovieListResponseDTO;
import com.example.moviebooking.DTO.ResponseDTO.MovieResponseDTO;
import com.example.moviebooking.service.MovieService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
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

    //needs work
    @PostMapping
    public ResponseEntity<MovieResponseDTO> createMovie(@RequestBody MovieRequestDTO movieReq)
    {
        MovieResponseDTO response = movieService.createMovie(movieReq.getTitle(), movieReq.getDescription(), movieReq.getGenre());
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<MovieListResponseDTO> searchAllMovie()
    {
        MovieListResponseDTO response = movieService.searchAllMovies();
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MovieResponseDTO> searchMovie(@PathVariable Integer id)
    {
        MovieResponseDTO response = movieService.searchMovieById(id);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/search")
    public ResponseEntity<MovieResponseDTO> searchMovieByTitle(@RequestParam String title)
    {
        MovieResponseDTO response = movieService.searchMovieByTitle(title);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("/{id}/update")
    public ResponseEntity<MovieResponseDTO> updateMovieDetails(@PathVariable Integer id,@RequestBody MovieRequestDTO movieReq)
    {
        MovieResponseDTO response = movieService.updateMovieDetails(id,movieReq.getTitle(),movieReq.getDescription(),movieReq.getGenre());
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<MovieResponseDTO> deleteMovie(@PathVariable Integer id)
    {
        MovieResponseDTO response = movieService.deleteMovie(id);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
