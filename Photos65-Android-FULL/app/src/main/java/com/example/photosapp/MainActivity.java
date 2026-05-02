package com.example.photosapp;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.*;
import com.example.photosapp.adapter.AlbumAdapter;
import com.example.photosapp.model.PhotoAppData;
public class MainActivity extends AppCompatActivity {
    PhotoAppData data;
    protected void onCreate(Bundle b){
        super.onCreate(b);
        setContentView(R.layout.activity_main);
        data=PhotoAppData.load(this);
        RecyclerView rv=findViewById(R.id.recyclerAlbums);
        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(new AlbumAdapter(this,data.getAlbums()));
        ((Button)findViewById(R.id.btnSearch))
            .setOnClickListener(v->startActivity(new Intent(this,SearchActivity.class)));
    }
    protected void onPause(){super.onPause();data.save(this);}
}