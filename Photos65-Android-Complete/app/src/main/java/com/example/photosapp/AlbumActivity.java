package com.example.photosapp;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.*;
import com.example.photosapp.adapter.PhotoAdapter;
import com.example.photosapp.model.*;
public class AlbumActivity extends AppCompatActivity {
    PhotoAppData data; int index;
    protected void onCreate(Bundle b){
        super.onCreate(b);
        setContentView(R.layout.activity_album);
        data=PhotoAppData.load(this);
        index=getIntent().getIntExtra("index",0);
        RecyclerView rv=findViewById(R.id.recyclerPhotos);
        rv.setLayoutManager(new GridLayoutManager(this,3));
        rv.setAdapter(new PhotoAdapter(this,data.getAlbums().get(index).getPhotos(),index));
        findViewById(R.id.btnAddPhoto).setOnClickListener(v->{
            Intent i=new Intent(Intent.ACTION_PICK); i.setType("image/*");
            startActivityForResult(i,1);
        });
    }
    protected void onActivityResult(int r,int c,Intent d){
        super.onActivityResult(r,c,d);
        if(r==1&&c==RESULT_OK){
            Uri u=d.getData();
            data.getAlbums().get(index).addPhoto(new Photo(u.toString()));
        }
    }
    protected void onPause(){super.onPause();data.save(this);}
}