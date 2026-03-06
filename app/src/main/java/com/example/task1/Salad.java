package com.example.task1;

import android.graphics.Color;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.ImageButton;
import android.widget.MediaController;
import android.widget.TextView;
import android.widget.VideoView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.DecimalFormat;
import java.text.NumberFormat;

public class Salad extends AppCompatActivity {

    private ImageButton btnBack, btnStart3, btnPause3, btnReset3;
    VideoView videoPlayer;
    private TextView timerTextView3;
    MediaPlayer timer3Over;
    CountDownTimer timer3;

    private boolean isTimer3Running = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_salad);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnBack = findViewById(R.id.btn_back);
        videoPlayer = findViewById(R.id.videoPlayer);
        timerTextView3 = findViewById(R.id.timer3);
        btnStart3 = findViewById(R.id.btn_start3);
        btnPause3 = findViewById(R.id.btn_pause3);
        btnReset3 = findViewById(R.id.btn_reset3);
        timer3Over = MediaPlayer.create(Salad.this,R.raw.udarpometalu);
        Uri myVideoUri= Uri.parse( "android.resource://" + getPackageName() + "/" + R.raw.salad);
        videoPlayer.setVideoURI(myVideoUri);
        MediaController mediaController = new MediaController(this);
        videoPlayer.setMediaController(mediaController);
        mediaController.setMediaPlayer(videoPlayer);
        videoPlayer.start();

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        btnStart3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!isTimer3Running) {
                    startTimer3();
                }
            }
        });

        btnPause3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isTimer3Running && timer3 != null) {
                    timer3.cancel();
                    isTimer3Running = false;
                }
            }
        });

        btnReset3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (timer3 != null) {
                    timer3.cancel();
                    isTimer3Running = false;
                }
                timerTextView3.setText("08:00");
                timerTextView3.setTextColor(Color.BLACK);
            }
        });
    }

    private void startTimer3() {
        if (timer3 != null) {
            timer3.cancel();
        }

        String currentTime = timerTextView3.getText().toString();
        String[] parts = currentTime.split(":");
        long remainingMillis = 300000;

        if (parts.length == 2) {
            try {
                long minutes = Long.parseLong(parts[0]);
                long seconds = Long.parseLong(parts[1]);
                remainingMillis = (minutes * 60 + seconds) * 1000;
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }

        timer3 = new CountDownTimer(remainingMillis, 1000) {
            @Override
            public void onFinish() {
                timerTextView3.setText("00:00");
                timerTextView3.setTextColor(Color.RED);
                isTimer3Running = false;
                timer3Over.start();
            }

            @Override
            public void onTick(long millisUntilFinished) {
                NumberFormat f = new DecimalFormat("00");
                long min = millisUntilFinished / 60000;
                long sec = (millisUntilFinished / 1000) % 60;
                timerTextView3.setText(f.format(min) + ":" + f.format(sec));

                if (millisUntilFinished < 60000) {
                    timerTextView3.setTextColor(Color.RED);
                } else {
                    timerTextView3.setTextColor(Color.BLACK);
                }
            }
        };
        timer3.start();
        isTimer3Running = true;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (timer3 != null)
            timer3.cancel();
    }
}