package com.isaiahnoelpulidosalazar.matchupgame;

import android.os.Bundle;
import android.os.Handler;
import android.view.Gravity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.transition.Slide;

import com.isaiahnoelpulidosalazar.inpsAndroid.Fullscreen;
import com.isaiahnoelpulidosalazar.matchupgame.fragments.LevelsFragment;
import com.isaiahnoelpulidosalazar.matchupgame.fragments.LogoFragment;
import com.isaiahnoelpulidosalazar.matchupgame.fragments.StartFragment;

public class MainActivity extends AppCompatActivity {

    public static StartFragment startFragment = new StartFragment();
    public static LevelsFragment levelsFragment = new LevelsFragment();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Fullscreen.enable(this);

        LogoFragment logoFragment = new LogoFragment();
        logoFragment.setExitTransition(new Slide(Gravity.START));
        startFragment.setEnterTransition(new Slide(Gravity.END).setStartDelay(250));
        startFragment.setExitTransition(new Slide(Gravity.START));
        levelsFragment.setEnterTransition(new Slide(Gravity.END).setStartDelay(250));
        levelsFragment.setExitTransition(new Slide(Gravity.END));

        getSupportFragmentManager().beginTransaction().replace(R.id.main, logoFragment).commit();

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                getSupportFragmentManager().beginTransaction().replace(R.id.main, startFragment).commit();
            }
        }, 1500);
    }
}