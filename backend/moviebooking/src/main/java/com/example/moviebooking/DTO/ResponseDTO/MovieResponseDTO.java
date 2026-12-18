package com.example.moviebooking.DTO.ResponseDTO;

public class MovieResponseDTO 
{
    private Integer id;
    private boolean success;
    private String message,title,description,genre;

    public MovieResponseDTO(Integer id,boolean success,String message,String title,String description,String genre)
    {
        this.id=id;
        this.success=success;
        this.message=message;
        this.title=title;
        this.description=description;
        this.genre=genre;
    }

    public Integer getId()
    {
        return id;
    }
    
    public String getMessage()
    {
        return message;
    }

    public boolean isSuccess()
    {
        return success;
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
