package com.example.pruebanicestart;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;

public class Singup extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_singup);
        ImageView mfondo=findViewById(R.id.ImgFondo);

        Glide.with(this)
                .load(R.drawable.fondo_atardecer)
                .centerCrop()
                //.diskCacheStrategy(DiskCacheStrategy.ALL)
                //.placeholder(new ColorDrawable(this.getResources().getColor(R.color.rojo)))
                //.circleCrop()
                .into(mfondo);


    }
    public void cancel(View v){
        Intent intent= new Intent(Singup.this,Login.class);
        startActivity(intent);
    }
}