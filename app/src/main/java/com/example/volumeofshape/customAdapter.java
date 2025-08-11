package com.example.volumeofshape;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

public class customAdapter extends ArrayAdapter<modal> {

    Context context;
    ArrayList<modal> shapeList;

    public customAdapter(Context context,ArrayList<modal> shapeList) {
        super(context,R.layout.grid_list_item,shapeList);
        this.context = context;
        this.shapeList = shapeList;
    }
    private static class Viewholder{
        TextView textView;
        ImageView imageView;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        modal shapes = getItem(position);
        Viewholder viewholder = new Viewholder();
        if(convertView==null){
            convertView= LayoutInflater.from(context).inflate(R.layout.grid_list_item,parent,false);
            viewholder.imageView=(ImageView) convertView.findViewById(R.id.shapeimage);
            viewholder.textView=(TextView) convertView.findViewById(R.id.shapename);
            viewholder.imageView.setAlpha(0.7f);

            convertView.setTag(viewholder);
        }else{
            viewholder=(Viewholder) convertView.getTag();
        }
        if(shapes!=null) {
            viewholder.textView.setText(shapes.getShapename());
            viewholder.imageView.setImageResource(shapes.getImageid());
        }

        return convertView;

    }
}
