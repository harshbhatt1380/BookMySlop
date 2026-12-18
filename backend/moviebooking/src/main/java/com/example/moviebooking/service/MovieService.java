package com.example.moviebooking.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.moviebooking.DTO.ResponseDTO.MovieListResponseDTO;
import com.example.moviebooking.DTO.ResponseDTO.MovieResponseDTO;
import com.example.moviebooking.DTO.ResponseDTO.MovieSummaryDTO;
import com.example.moviebooking.entity.Movie;
import com.example.moviebooking.exceptions.MovieAlreadyExistsException;
import com.example.moviebooking.exceptions.MovieNotFoundException;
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
            return new MovieResponseDTO(movie.getId(),true,"Movie entity created successfully",movie.getTitle(), movie.getDescription(), movie.getGenre());
        }
        else
        {
           throw new MovieAlreadyExistsException("Movie already exists in database thus creation failed");
        }
    }

    public MovieListResponseDTO searchAllMovies()
    {
        List<Movie> movieList = movieRepository.findAll();
        List<MovieSummaryDTO> movieListDTO= new ArrayList<>();
        for(Movie m : movieList)
        {
            movieListDTO.add(new MovieSummaryDTO(m.getId(), m.getTitle(), m.getGenre(), m.getDescription()));
        }
        return new MovieListResponseDTO(true, "Following is list of all movies", movieListDTO);
    }

    public MovieResponseDTO searchMovieById(Integer id)
    {
        Optional<Movie> optionalMovie = movieRepository.findById(id);
        if(optionalMovie.isEmpty())
        {
            throw new MovieNotFoundException("No movie found with provided id");
        }
        else
        {
            Movie movie =  optionalMovie.get();
            return new MovieResponseDTO(movie.getId(),true, "Movie was found successfully via id", movie.getTitle(), movie.getDescription(), movie.getGenre());
        }
    }

    public MovieResponseDTO searchMovieByTitle(String title)
    {
        Movie movie  = movieRepository.findByTitle(title);
        if(movie==null)
        {
            throw new MovieNotFoundException("No movie with given title found in database");
        }
        else
        {
            return new MovieResponseDTO(movie.getId(),true,"Movie search via title was successful", movie.getTitle(), movie.getDescription(), movie.getGenre());
        }
    }

    @Transactional
    public MovieResponseDTO updateMovieDetails(Integer id,String title,String description,String genre)
    {
        Optional<Movie> optionalMovie = movieRepository.findById(id);
        if(optionalMovie.isEmpty())
        {
            throw new MovieNotFoundException("updating movie details failed because movie could not be found in database");
        }
        else
        {
            if(movieRepository.findByTitle(title)!=null)
            {
                throw new MovieAlreadyExistsException("Movie already exists in database thus updating movie details failed kindly delete old entry of movie first to continue");
            }
            else
            {
                Movie movie = optionalMovie.get();
                movie.setTitle(title);
                movie.setDescription(description);
                movie.setGenre(genre);
                return new MovieResponseDTO(movie.getId(),true,"Movie details updated successfully",movie.getTitle(), movie.getDescription(), movie.getGenre());
            }
        }
    }

    public MovieResponseDTO deleteMovie(Integer id)
    {
        Optional<Movie> movie =  movieRepository.findById(id);
        if(movie.isPresent())
        {
            Movie removedMovie = movie.get();
            movieRepository.delete(removedMovie);
            return new MovieResponseDTO(removedMovie.getId(), true, "Movie removed successfully", removedMovie.getTitle(), removedMovie.getDescription(), removedMovie.getGenre());
        }
        else
        {
            throw new MovieNotFoundException("No movie with given Id present thus movie deletion failed");
        }
    }
}
