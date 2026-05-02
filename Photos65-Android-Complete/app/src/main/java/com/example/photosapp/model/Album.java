package com.example.photosapp.model;
import java.io.Serializable;
import java.util.ArrayList;
public class Album implements Serializable {
    private String name;
    private ArrayList<Photo> photos = new ArrayList<>();
    public Album(String name){this.name=name;}
    public String getName(){return name;}
    public void setName(String name){this.name=name;}
    public ArrayList<Photo> getPhotos(){return photos;}
    public void addPhoto(Photo p){photos.add(p);}
    public void removePhoto(Photo p){photos.remove(p);}
}