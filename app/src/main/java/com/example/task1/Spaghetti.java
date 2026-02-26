package com.example.task1;

import android.content.res.Configuration;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Spaghetti extends AppCompatActivity {

    private ImageButton btnBack, btnVoice;
    MediaPlayer enVoice, ruVoice, itVoice, srVoice;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_spaghetti);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnBack = findViewById(R.id.btn_back);
        btnVoice = findViewById(R.id.btn_voice);
        enVoice = MediaPlayer.create(Spaghetti.this,R.raw.spaghetti_en);
        ruVoice = MediaPlayer.create(Spaghetti.this,R.raw.spaghetti_ru);
        itVoice = MediaPlayer.create(Spaghetti.this,R.raw.spaghetti_it);
        srVoice = MediaPlayer.create(Spaghetti.this,R.raw.spaghetti_sr);

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
                itVoice.stop();
                ruVoice.stop();
                srVoice.stop();
                enVoice.stop();
            }
        });

        btnVoice.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Configuration config = getResources().getConfiguration();
                String currentLocale = config.getLocales().get(0).getLanguage();
                switch (currentLocale) {
                    case "it":
                        itVoice.start();
                        break;
                    case "ru":
                        ruVoice.start();
                        break;
                    case "sr":
                        srVoice.start();
                        break;
                    default:
                        enVoice.start();
                        break;
                }
            }
        });
    }
}