package com.makers.makersbnb_coach_support_code.model;

import jakarta.persistence.*;

@Entity
@Table(name="PLANETS")
public class Planet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String description;
    private String name;

    public Planet() {

    }

    public Planet(String description, String name) {
        this.description = description;
        this.name = name;
    }

    public String getDescription () {
        return description;
    }

    public String getName () {
        return name;
    }

    public void setDescription (String newDescription) {
        description = newDescription;
    }

    public void setName(String name) {
        this.name = name;
    }
}
