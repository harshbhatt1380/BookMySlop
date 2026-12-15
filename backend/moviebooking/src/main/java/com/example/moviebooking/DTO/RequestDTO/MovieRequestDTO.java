package com.example.moviebooking.DTO.RequestDTO;

public class MovieRequestDTO 
{
    private String title,description,genre;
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
