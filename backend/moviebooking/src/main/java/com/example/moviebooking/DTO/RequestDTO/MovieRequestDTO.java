package com.example.moviebooking.DTO.RequestDTO;

import jakarta.validation.constraints.NotBlank;

public class MovieRequestDTO 
{
    @NotBlank(message="Movie title cannot be empty")
    private String title;

    @NotBlank(message="Movie description cannot be empty")
    private String description;

    @NotBlank(message="Movie genre cannot be empty")
    private String genre;

    public MovieRequestDTO(String title,String description,String genre)
    {
        this.title=title;
        this.description=description;
        this.genre=genre;
    }
    
    public void setTitle(String title)
    {
        this.title=title;
    }

    public void setDescription(String description)
    {
        this.description=description;
    }

    public void setGenre(String genre)
    {
        this.genre=genre;
    }

    public String getTitle()
    {
        return title;
    }

    public String getDescription()
    {
        return description;
    }

    public String getGenre()
    {
        return genre;
    }
}
