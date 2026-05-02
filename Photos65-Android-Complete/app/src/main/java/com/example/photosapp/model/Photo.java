package com.example.photosapp.model;
import java.io.Serializable;
import java.util.ArrayList;
public class Photo implements Serializable {
    private String uri;
    private ArrayList<Tag> tags = new ArrayList<>();
    public Photo(String uri){this.uri=uri;}
    public String getUri(){return uri;}
    public ArrayList<Tag> getTags(){return tags;}
    public void addTag(Tag t){tags.add(t);}
    public void removeTag(Tag t){tags.remove(t);}
}