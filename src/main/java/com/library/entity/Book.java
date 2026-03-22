package com.library.entity;

import java.util.*;
import jakarta.persistence.*;

@Entity
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String title;

    @ManyToMany
    @JoinTable(
        name = "book_author",
        joinColumns = @JoinColumn(name = "book_id"),
        inverseJoinColumns = @JoinColumn(name = "author_id")
    )
    private List<Author> authors = new ArrayList<>();

    @ManyToMany(mappedBy = "books")
    private List<Member> members = new ArrayList<>();

    public int getId() { 
    	return id; 
    }
    public void setId(int id) { 
    	this.id = id; 
    }

    public String getTitle() { 
    	return title; 
    }
    public void setTitle(String title) { 
    	this.title = title; 
    }

    public List<Author> getAuthors() { 
    	return authors; 
    }
    public void setAuthors(List<Author> authors) { 
    	this.authors = authors; 
    }

    public List<Member> getMembers() { 
    	return members; 
    }
    public void setMembers(List<Member> members) { 
    	this.members = members; 
    }
}