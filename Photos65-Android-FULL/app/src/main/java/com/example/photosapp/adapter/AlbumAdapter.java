package com.example.photosapp.adapter;
import android.app.AlertDialog;
import android.content.*;
import android.view.*;
import android.widget.*;
import androidx.recyclerview.widget.RecyclerView;
import com.example.photosapp.*;
import com.example.photosapp.model.*;
import java.util.ArrayList;
public class AlbumAdapter extends RecyclerView.Adapter<AlbumAdapter.VH>{
    Context c; ArrayList<Album> a;
    public AlbumAdapter(Context c,ArrayList<Album>a){this.c=c;this.a=a;}
    static class VH extends RecyclerView.ViewHolder{
        TextView t; VH(View v){super(v);t=v.findViewById(R.id.albumName);}
    }
    public VH onCreateViewHolder(ViewGroup p,int v){
        return new VH(LayoutInflater.from(c).inflate(R.layout.item_album,p,false));
    }
    public void onBindViewHolder(VH h,int i){
        h.t.setText(a.get(i).getName());
        h.itemView.setOnClickListener(v->{
            Intent it=new Intent(c,AlbumActivity.class);
            it.putExtra("index",i); c.startActivity(it);
        });
    }
    public int getItemCount(){return a.size();}
}