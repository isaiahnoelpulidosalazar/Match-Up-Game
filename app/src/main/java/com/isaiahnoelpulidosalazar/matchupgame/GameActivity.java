package com.isaiahnoelpulidosalazar.matchupgame;

import static android.view.View.VISIBLE;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import com.isaiahnoelpulidosalazar.inpsAndroid.Check;
import com.isaiahnoelpulidosalazar.inpsAndroid.FlippableImageView;
import com.isaiahnoelpulidosalazar.inpsAndroid.Fullscreen;

import java.util.Random;

public class GameActivity extends AppCompatActivity {

    int level = 0;
    FlippableImageView img1, img2, img3, img4, img5, img6, img7, img8, img9, img10, img11, img12;
    int[] images;
    int[] occurrences = new int[]{0, 0, 0, 0, 0, 0};
    int imageHolder = -1;
    FlippableImageView imageHolderImg;
    boolean matching = false;
    FlippableImageView[] imgs;
    Random random = new Random();
    ConstraintLayout win_dialog, fail_dialog;
    CountDownTimer countDown;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        Fullscreen.enable(this);

        level = getIntent().getIntExtra("level", 0);

        switch (level){
            case 1:
                images = Constants.level_1;
                break;
            case 2:
                images = Constants.level_2;
                break;
            case 3:
                images = Constants.level_3;
                break;
            case 4:
                images = Constants.level_4;
                break;
            case 5:
                images = Constants.level_5;
                break;
            case 6:
                images = Constants.level_6;
                break;
            case 7:
                images = Constants.level_7;
                break;
            case 8:
                images = Constants.level_8;
                break;
            case 9:
                images = Constants.level_9;
                break;
            default:
                finish();
                break;
        }

        img1 = findViewById(R.id.img1);
        img2 = findViewById(R.id.img2);
        img3 = findViewById(R.id.img3);
        img4 = findViewById(R.id.img4);
        img5 = findViewById(R.id.img5);
        img6 = findViewById(R.id.img6);
        img7 = findViewById(R.id.img7);
        img8 = findViewById(R.id.img8);
        img9 = findViewById(R.id.img9);
        img10 = findViewById(R.id.img10);
        img11 = findViewById(R.id.img11);
        img12 = findViewById(R.id.img12);
        win_dialog = findViewById(R.id.win_dialog);
        fail_dialog = findViewById(R.id.fail_dialog);

        ImageView back = findViewById(R.id.back);
        ImageView exit = findViewById(R.id.exit);
        ImageView fail_btn = findViewById(R.id.fail_btn);

        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        exit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        fail_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        imgs = new FlippableImageView[]{img1, img2, img3, img4, img5, img6, img7, img8, img9, img10, img11, img12};

        if (level > 6){
            TextView timer = findViewById(R.id.timer);
            timer.setVisibility(VISIBLE);
            long time = 31000;
            if (level == 8){
                time = 26000;
            }
            if (level == 9){
                time = 21000;
            }
            countDown = new CountDownTimer(time, 1){
                @Override
                public void onTick(long millisUntilFinished) {
                    timer.setText(String.valueOf(millisUntilFinished / 1000));
                }

                @Override
                public void onFinish() {
                    fail_dialog.setVisibility(VISIBLE);
                }
            };
            countDown.start();
        }

        for (int a = 0; a < imgs.length; a++){
            int randomIndex = random.nextInt(images.length);
            while (occurrences[randomIndex] == 2){
                randomIndex = random.nextInt(images.length);
            }
            if (occurrences[randomIndex] < 2){
                imgs[a].setFrontImage(R.drawable.piece);
                imgs[a].setReverseBackImage(true);
                imgs[a].setBackImage(images[randomIndex]);
                int f_a = a;
                int f_randomIndex = randomIndex;
                imgs[a].setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        flip(imgs[f_a], f_randomIndex);
                    }
                });
                occurrences[randomIndex]++;
            }
        }
    }

    void isDone(){
        if (allTilesMatched()){
            try {
                countDown.cancel();
            } catch (Exception ignored){
            }
            win_dialog.setVisibility(VISIBLE);
            SharedPreferences preferences = getSharedPreferences("match_up_game.preferences", MODE_PRIVATE);
            preferences.edit().putInt("level", level + 1).apply();
        }
    }

    boolean allTilesMatched(){
        for (FlippableImageView img : imgs){
            if (!Check.equalDrawableAndBitmap(this, R.drawable.check, img.getFrontImage())){
                return false;
            }
        }
        return true;
    }

    void flip(FlippableImageView img, int image){
        if (!matching){
            if (!Check.equalDrawableAndBitmap(this, R.drawable.check, img.getFrontImage())){
                img.flip();
                if (imageHolder == -1){
                    imageHolder = image;
                    imageHolderImg = img;
                } else {
                    matching = true;
                    new Handler().postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            if (imageHolder == image){
                                if (imageHolderImg != img){
                                    imageHolderImg.setFrontImage(R.drawable.check);
                                    img.setFrontImage(R.drawable.check);
                                    imageHolderImg.flip();
                                    img.flip();
                                    isDone();
                                }
                            } else {
                                imageHolderImg.flip();
                                img.flip();
                            }
                            imageHolder = -1;
                            matching = false;
                        }
                    }, 1000);
                }
            }
        }
    }
}