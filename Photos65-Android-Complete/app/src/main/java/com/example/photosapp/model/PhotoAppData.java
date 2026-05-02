package com.example.photosapp.model;
import android.content.Context;
import java.io.*;
import java.util.ArrayList;
public class PhotoAppData implements Serializable {
    private ArrayList<Album> albums=new ArrayList<>();
    public ArrayList<Album> getAlbums(){return albums;}
    public void save(Context c){
        try(ObjectOutputStream o=new ObjectOutputStream(c.openFileOutput("data.ser",0))){
            o.writeObject(this);
        }catch(Exception e){e.printStackTrace();}
    }
    public static PhotoAppData load(Context c){
        try(ObjectInputStream i=new ObjectInputStream(c.openFileInput("data.ser"))){
            return (PhotoAppData)i.readObject();
        }catch(Exception e){return new PhotoAppData();}
    }
}