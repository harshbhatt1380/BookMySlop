package com.example.moviebooking.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;

@Entity 
public class Movie 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true)
    @NotBlank(message = "Title cannot be blank")
    private String title;

    @NotBlank(message = "Description cannot be blank")
    private String description;

    @NotBlank(message = "Genre cannot be blank")
    private String genre;
    
    public Movie(String title,String description,String genre)
    {
        this.genre=genre;
        this.description=description;
        this.title=title;
    }
    
    protected Movie()
    {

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

    public Integer getId()
    {
        return id;
    }
}
