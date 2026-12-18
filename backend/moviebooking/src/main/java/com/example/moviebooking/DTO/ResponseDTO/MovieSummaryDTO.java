package com.example.moviebooking.DTO.ResponseDTO;

public class MovieSummaryDTO 
{
    private Integer id;
    private String title;
    private String genre;
    private String description;

    public MovieSummaryDTO(Integer id,String title,String genre,String description)
    {
        this.id=id;
        this.title=title;
        this.genre=genre;
        this.description=description;
    }
    
    public Integer getId()
    {
        return id;
    }

    public String getTitle()
    {
        return title;
    }

    public String getGenre()
    {
        return genre;
    }

    public String getDescription()
    {
        return description;
    }
}
