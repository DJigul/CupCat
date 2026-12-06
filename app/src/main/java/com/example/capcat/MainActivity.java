package com.example.capcat;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private FrameLayout container;
    private Menu_Canvas menu;
    private Game_Canvas game;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        android.util.DisplayMetrics metrics = getResources().getDisplayMetrics();
        Info.scale_x = (float) metrics.widthPixels / Info.screen_wight;
        Info.scale_y = (float) metrics.heightPixels / Info.screen_height;
        //Info.scale = Math.min(scaleX, scaleY);

        container = new FrameLayout(this);
        setContentView(container);
        menu = new Menu_Canvas(this);
        new Thread(() -> {
            menu.init();
            runOnUiThread(this::setMenu);
        }).start();
        container.addView(new LoaderCanvas(this));
    }

    public void setMenu() {
        if (game != null) {
            game.stopGame();  // просто останавливаем цикл, без перезапуска
            container.removeView(game);
            game = null;
        }
        MusicPlayer.stopMusic();
        container.removeAllViews();
        container.addView(menu);
    }

    public void setGame() {
        container.removeAllViews();
        game = new Game_Canvas(this);
        container.addView(game);
        MusicPlayer.stopMusic();
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (game != null) {
            generalVar.pause=true;
        }
        MusicPlayer.stopMusic();
    }
    @Override
    protected void onResume() {
        super.onResume();
        if (game != null) {
            generalVar.pause=false;
        }
        if(menu!=null)menu.invalidate();
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (MusicPlayer.menu_music != null) MusicPlayer.menu_music.release();
        if (MusicPlayer.dead_music != null) MusicPlayer.dead_music.release();
        if (SoundPlayer.soundPool != null) SoundPlayer.soundPool.release();
    }
    public void showPromoDialog() {
        menu.blocked = true;
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Enter Your Promo Code");

        final EditText input = new EditText(this);
        input.setHint("promo code");
        builder.setView(input);


    //Кнопка ОК
        builder.setPositiveButton("OK", (dialog, which) -> {
            String code = input.getText().toString().trim();
            Runnable promo_action = null;
            for (Promo_Codes promo:Info.promo_codes){
                if(promo.promo.equals(code)){
                    promo_action=Info.activatePromo(promo.type);
                }
            }
            if (promo_action!=null) {
                promo_action.run();
                Toast.makeText(this, "Promo activated!", Toast.LENGTH_SHORT).show();
             } else {
             Toast.makeText(this, "Invalid code", Toast.LENGTH_SHORT).show();
             }
            menu.blocked = false;

        });

    //Отмена
        builder.setNegativeButton("Cancel", (dialog, which) -> {
            menu.blocked = false;
            menu.invalidate();
        });

    //Нажатие вне диалога
        builder.setOnCancelListener(dialog -> {
            menu.blocked = false;
            menu.invalidate();
        });

        AlertDialog dialog = builder.create();
        dialog.show();

        // Автоматически показываем клавиатуру
        input.requestFocus();
        android.view.inputmethod.InputMethodManager imm =
                (android.view.inputmethod.InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
        imm.showSoftInput(input, android.view.inputmethod.InputMethodManager.SHOW_IMPLICIT);
    }
}