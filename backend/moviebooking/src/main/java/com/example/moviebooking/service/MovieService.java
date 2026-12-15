package com.example.moviebooking.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.moviebooking.DTO.ResponseDTO.MovieResponseDTO;
import com.example.moviebooking.entity.Movie;
import com.example.moviebooking.exceptions.MovieException;
import com.example.moviebooking.repository.MovieRepository;

@Service 
public class MovieService 
{
    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository)
    {
        this.movieRepository=movieRepository;
    }

    public MovieResponseDTO createMovie(String title,String description,String genre)
    {
        Movie search = movieRepository.findByTitle(title);
        if(search==null)
        {
            Movie movie = new Movie(title, description, genre);
            movieRepository.save(movie);
            return new MovieResponseDTO(true,"Movie entity created successfully",movie.getTitle(), movie.getDescription(), movie.getGenre());
        }
        else
        {
            return new MovieResponseDTO(false, "Movie entity already exists thus creation of movie entity failed", search.getTitle(), search.getDescription(), search.getGenre());
        }
    }

    public MovieResponseDTO searchMovieByTitle(String title)
    {
        Movie movie  = movieRepository.findByTitle(title);
        if(movie==null)
        {
            return new MovieResponseDTO(true,"No Movie found with provided title",title, null, null);    
        }
        return new MovieResponseDTO(true,"Movie found via Title",movie.getTitle(), movie.getDescription(), movie.getGenre());
    }

    @Transactional
    public MovieResponseDTO updateMovieTitle(String title,String newTitle)
    {
        Movie movie = movieRepository.findByTitle(title);
        if(movie==null)
        {
            throw new MovieException("updating movie title failed because movie could not be found in database");
        }
        else
        {
            movie.setTitle(newTitle);
            return new MovieResponseDTO(true,"Movie title updated successfully",movie.getTitle(), movie.getDescription(), movie.getGenre());
        }
        
    }

    @Transactional
    public MovieResponseDTO updateMovieDescription(String title,String newDescription)
    {
        Movie movie = movieRepository.findByTitle(title);
        if(movie==null)
        {
           throw new MovieException("updating movie description failed because movie could not be found in database");
        }
        else
        {
            movie.setDescription(newDescription);
            return new MovieResponseDTO(true,"Movie description updated successfully",movie.getTitle(), movie.getDescription(), movie.getGenre());
        }
    }

    @Transactional
    public MovieResponseDTO updateMovieGenre(String title,String newGenre)
    {
        Movie movie = movieRepository.findByTitle(title);
        if(movie==null)
        {
            throw new MovieException("updating movie genre failed because movie could not be found in database");
        }
        else
        {
            movie.setGenre(newGenre);
            return new MovieResponseDTO(true,"Movie genre updated successfully",movie.getTitle(), movie.getDescription(), movie.getGenre());
        }
    }
}
