package com.library.app.model;
import jakarta.persistence.*;


@Entity
@Table(name = "authors")


public class Author {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;
    private String name;
    private String country;

    public Author(String name, String country){
        this.country = country;
        this.name = name ;
    }

    protected Author() {}

    public Long getId(){
        return this.id;
    }

    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return this.name;
    }
    public void setCountry(String country){
        this.country=country;
    }
    public String getCountry(){
        return this.country;
    }
}
