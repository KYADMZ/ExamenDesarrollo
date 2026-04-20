package com.example.examensito;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.ActionMenuView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {


    private MediaPlayer mediaPlayer;
    private boolean isPlaying = false;

    Toolbar toolbar;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar();

        for (int i = 0; i < toolbar.getChildCount(); i++) {
            View child = toolbar.getChildAt(i);
            if (child instanceof ActionMenuView) {
                ((ActionMenuView) child).setPadding(0, 0, 0, 0);
            }
        }

        mediaPlayer = MediaPlayer.create(this, R.raw.fate);
    }


    @Override
    public boolean onCreateOptionsMenu(android.view.Menu menu) {
        getMenuInflater().inflate(R.menu.toolbar_menu, menu);
        return true;
    }


    @Override
    public boolean onOptionsItemSelected(android.view.MenuItem item) {

        int items = item.getItemId();
        if (items == R.id.camara) {
            Toast.makeText(this, "iniciando camara",Toast.LENGTH_SHORT).show();
            Intent camaras = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            startActivity(camaras);
        }
        else if(items == R.id.busqueda){
            Toast.makeText(this, "Ingrese elemento a buscar",Toast.LENGTH_SHORT).show();
        }
        else if (items == R.id.music) {
            if (isPlaying) {
                mediaPlayer.pause();
                Toast.makeText(this, "Música pausada", Toast.LENGTH_SHORT).show();
                isPlaying = false;
            } else {
                mediaPlayer.start();
                Toast.makeText(this, "Reproduciendo música", Toast.LENGTH_SHORT).show();
                isPlaying = true;
            }

        }
        else if (items == R.id.info) {
            Toast.makeText(this, "Redirigiendo a la hoguera",Toast.LENGTH_SHORT).show();
            Intent actividad = new Intent(this, informacion.class);
            startActivity(actividad);
        }


        return true;
    }


    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}