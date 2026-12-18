package com.example.moviebooking.DTO.ResponseDTO;

import java.util.List;


public class MovieListResponseDTO 
{
    private boolean success;
    private String message;
    private List<MovieSummaryDTO> movieList;
    
    public MovieListResponseDTO(boolean success,String message,List<MovieSummaryDTO> movieList)
    {
        this.success=success;
        this.message=message;
        this.movieList=movieList;
    }

    public String getMessage()
    {
        return message;
    }

    public boolean isSuccess()
    {
        return success;
    }

    public List<MovieSummaryDTO> getMovieList()
    {
        return movieList;
    }
}
