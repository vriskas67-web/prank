package com.example.prank;

import android.app.Activity;
import android.graphics.Color;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.TextView;

public class MainActivity extends Activity {
    private MediaPlayer player;
    private AudioManager audio;
    private int oldVolume;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        TextView text = new TextView(this);
        text.setText("ВАС\nРАЗЫГРАЛИ");
        text.setTextSize(44);
        text.setTextColor(Color.WHITE);
        text.setBackgroundColor(Color.RED);
        text.setGravity(Gravity.CENTER);
        setContentView(text);
        audio = (AudioManager) getSystemService(AUDIO_SERVICE);
    }

    @Override
    protected void onStart() {
        super.onStart();
        oldVolume = audio.getStreamVolume(AudioManager.STREAM_MUSIC);
        audio.setStreamVolume(AudioManager.STREAM_MUSIC,
                audio.getStreamMaxVolume(AudioManager.STREAM_MUSIC), 0);
        player = MediaPlayer.create(this, R.raw.sound);
        player.setLooping(true);
        player.start();
    }

    @Override
    protected void onStop() {
        player.release();
        audio.setStreamVolume(AudioManager.STREAM_MUSIC, oldVolume, 0);
        super.onStop();
    }
}
