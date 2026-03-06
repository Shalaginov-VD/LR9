package com.example.task1;

import android.content.res.Configuration;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.DecimalFormat;
import java.text.NumberFormat;

public class Spaghetti extends AppCompatActivity {

    private TextView timerTextView1, timerTextView2;
    private EditText hoursEditText, minutesEditText, secondsEditText;
    private ImageButton btnBack, btnVoice, btnStart1, btnPause1, btnReset1, btnStart2, btnPause2, btnReset2;
    MediaPlayer enVoice, ruVoice, itVoice, srVoice, timer1Over, timer2Over;
    CountDownTimer timer1, timer2;

    private long totalTimeMillis2 = 0;
    private boolean isTimer1Running = false;
    private boolean isTimer2Running = false;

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

        timerTextView1 = findViewById(R.id.timer1);
        timerTextView2 = findViewById(R.id.timer2);
        hoursEditText = findViewById(R.id.edit_hrs);
        minutesEditText = findViewById(R.id.edit_min);
        secondsEditText = findViewById(R.id.edit_sec);
        btnBack = findViewById(R.id.btn_back);
        btnVoice = findViewById(R.id.btn_voice);
        btnStart1 = findViewById(R.id.btn_start1);
        btnPause1 = findViewById(R.id.btn_pause1);
        btnReset1 = findViewById(R.id.btn_reset1);
        btnStart2 = findViewById(R.id.btn_start2);
        btnPause2 = findViewById(R.id.btn_pause2);
        btnReset2 = findViewById(R.id.btn_reset2);
        enVoice = MediaPlayer.create(Spaghetti.this,R.raw.spaghetti_en);
        ruVoice = MediaPlayer.create(Spaghetti.this,R.raw.spaghetti_ru);
        itVoice = MediaPlayer.create(Spaghetti.this,R.raw.spaghetti_it);
        srVoice = MediaPlayer.create(Spaghetti.this,R.raw.spaghetti_sr);
        timer1Over = MediaPlayer.create(Spaghetti.this,R.raw.nastolnyizvonok);
        timer2Over = MediaPlayer.create(Spaghetti.this,R.raw.zvonok);

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
                itVoice.stop();
                ruVoice.stop();
                srVoice.stop();
                enVoice.stop();
                timer1Over.stop();
                timer2Over.stop();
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

        btnStart1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!isTimer1Running) {
                    startTimer1();
                }
            }
        });

        btnPause1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isTimer1Running && timer1 != null) {
                    timer1.cancel();
                    isTimer1Running = false;
                }
            }
        });

        btnReset1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (timer1 != null) {
                    timer1.cancel();
                    isTimer1Running = false;
                }
                timerTextView1.setText("05:00");
                timerTextView1.setTextColor(Color.BLACK);
            }
        });

        TextWatcher timeTextWatcher = new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                updateTimer2();
            }
        };

        hoursEditText.addTextChangedListener(timeTextWatcher);

        minutesEditText.addTextChangedListener(timeTextWatcher);

        secondsEditText.addTextChangedListener(timeTextWatcher);

        btnStart2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!isTimer2Running) {
                    startTimer2();
                }
            }
        });

        btnPause2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isTimer2Running && timer2 != null) {
                    timer2.cancel();
                    isTimer2Running = false;
                    setEditTextsEnabled(true);
                }
            }
        });

        btnReset2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (timer2 != null) {
                    timer2.cancel();
                    isTimer2Running = false;
                }
                setEditTextsEnabled(true);
                updateTimer2();
                timerTextView2.setTextColor(Color.BLACK);
            }
        });
    }

    private void startTimer1() {
        if (timer1 != null) {
            timer1.cancel();
        }

        String currentTime = timerTextView1.getText().toString();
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

        timer1 = new CountDownTimer(remainingMillis, 1000) {
            @Override
            public void onFinish() {
                timerTextView1.setText("00:00");
                timerTextView1.setTextColor(Color.RED);
                isTimer1Running = false;
                timer1Over.start();
            }

            @Override
            public void onTick(long millisUntilFinished) {
                NumberFormat f = new DecimalFormat("00");
                long min = millisUntilFinished / 60000;
                long sec = (millisUntilFinished / 1000) % 60;
                timerTextView1.setText(f.format(min) + ":" + f.format(sec));

                if (millisUntilFinished < 60000) {
                    timerTextView1.setTextColor(Color.RED);
                } else {
                    timerTextView1.setTextColor(Color.BLACK);
                }
            }
        };
        timer1.start();
        isTimer1Running = true;
    }

    private void setEditTextsEnabled(boolean enabled) {
        hoursEditText.setEnabled(enabled);
        minutesEditText.setEnabled(enabled);
        secondsEditText.setEnabled(enabled);
    }

    private void updateTimer2() {
        String hoursStr = hoursEditText.getText().toString();
        String minutesStr = minutesEditText.getText().toString();
        String secondsStr = secondsEditText.getText().toString();

        int hours = 0;
        int minutes = 0;
        int seconds = 0;

        try {
            hours = hoursStr.isEmpty() ? 0 : Integer.parseInt(hoursStr);
        } catch (NumberFormatException e) {
            hours = 0;
        }

        try {
            minutes = minutesStr.isEmpty() ? 0 : Integer.parseInt(minutesStr);
        } catch (NumberFormatException e) {
            minutes = 0;
        }

        try {
            seconds = secondsStr.isEmpty() ? 0 : Integer.parseInt(secondsStr);
        } catch (NumberFormatException e) {
            seconds = 0;
        }

        minutes = Math.min(Math.max(minutes, 0), 59);
        seconds = Math.min(Math.max(seconds, 0), 59);

        totalTimeMillis2 = (hours * 3600L + minutes * 60L + seconds) * 1000L;
        String formattedTime = String.format("%02d:%02d:%02d", hours, minutes, seconds);
        timerTextView2.setText(formattedTime);
        timerTextView2.setTextColor(Color.BLACK);
    }

    private void startTimer2() {
        if (totalTimeMillis2 <= 0) {
            return;
        }

        if (timer2 != null) {
            timer2.cancel();
        }

        setEditTextsEnabled(false);

        timer2 = new CountDownTimer(totalTimeMillis2, 1000) {
            @Override
            public void onFinish() {
                timerTextView2.setText("00:00:00");
                isTimer2Running = false;
                setEditTextsEnabled(true);
                timer2Over.start();
            }

            @Override
            public void onTick(long millisUntilFinished) {
                totalTimeMillis2 = millisUntilFinished;
                long hrs = millisUntilFinished / 3600000;
                long min = (millisUntilFinished % 3600000) / 60000;;
                long sec = (millisUntilFinished % 60000) / 1000;
                String formattedTime = String.format("%02d:%02d:%02d", hrs, min, sec);
                timerTextView2.setText(formattedTime);

                if (millisUntilFinished < 60000) {
                    timerTextView2.setTextColor(Color.RED);
                } else {
                    timerTextView2.setTextColor(Color.BLACK);
                }
            }
        };
        timer2.start();
        isTimer2Running = true;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (timer1 != null)
            timer1.cancel();
        if (timer2 != null)
            timer2.cancel();
    }
}