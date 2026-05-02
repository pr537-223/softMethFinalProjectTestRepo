package com.example.photosapp.model;
import java.io.Serializable;
public class Tag implements Serializable {
    private String type,value;
    public Tag(String t,String v){type=t.toLowerCase();value=v.toLowerCase();}
    public String getType(){return type;}
    public String getValue(){return value;}
}