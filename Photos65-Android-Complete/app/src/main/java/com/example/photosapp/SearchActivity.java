package com.example.photosapp;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.example.photosapp.model.*;
import java.util.*;
public class SearchActivity extends AppCompatActivity {
    PhotoAppData data;
    protected void onCreate(Bundle b){
        super.onCreate(b);
        setContentView(R.layout.activity_search);
        data=PhotoAppData.load(this);
        AutoCompleteTextView i1=findViewById(R.id.input1);
        AutoCompleteTextView i2=findViewById(R.id.input2);
        Spinner s=findViewById(R.id.logicSpinner);
        ListView res=findViewById(R.id.results);
        s.setAdapter(new ArrayAdapter<>(this,android.R.layout.simple_spinner_dropdown_item,new String[]{"AND","OR"}));
        findViewById(R.id.btnSearch).setOnClickListener(v->{
            String v1=i1.getText().toString().toLowerCase();
            String v2=i2.getText().toString().toLowerCase();
            boolean and=s.getSelectedItem().toString().equals("AND");
            ArrayList<String> out=new ArrayList<>();
            for(Album a:data.getAlbums()){
                for(Photo p:a.getPhotos()){
                    boolean m1=false,m2=false;
                    for(Tag t:p.getTags()){
                        if(t.getValue().startsWith(v1))m1=true;
                        if(t.getValue().startsWith(v2))m2=true;
                    }
                    if((and&&m1&&m2)||(!and&&(m1||m2))) out.add(p.getUri());
                }
            }
            res.setAdapter(new ArrayAdapter<>(this,android.R.layout.simple_list_item_1,out));
        });
    }
}