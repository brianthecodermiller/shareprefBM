package com.example.myapplication;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
 final String spfilename = "com.example.myapplication.BM";

 SharedPreferences mySP;

 SharedPreferences.Editor myEditor;
    LinearLayout mainScreen;

    int  initialColor;
    Button redBTN, greenBTN, blueBTN;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
          mainScreen = (LinearLayout) findViewById(R.id.mainScreen);
          redBTN = (Button) findViewById(R.id.redBtn);
          greenBTN = ( Button) findViewById(R.id.greenBTN);
          blueBTN = (Button) findViewById(R.id.blueBTN) ;
        //initalize my shared prefrences object.


        mySP = getSharedPreferences(spfilename, MODE_PRIVATE);
        myEditor = mySP.edit();
        initialColor = mySP. getInt("COLOR",0);
        //set background based on intital color

        if (initialColor == R.id.redBtn) {
          mainScreen.setBackgroundColor(getColor(R.color.red));
        }else if (initialColor == R.id.greenBTN ) {
            mainScreen.setBackgroundColor(getColor(R.color.lime));
        }else if (initialColor ==R.id.blueBTN) {
            mainScreen.setBackgroundColor(getColor(R.color.blue));
        }else {
            mainScreen.setBackgroundColor(getColor(R.color.white));
        }

        redBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mainScreen.setBackgroundColor(getColor(R.color.red));
                myEditor. putInt("COLOR",redBTN.getId());
                myEditor.apply();

            }
        });
        greenBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mainScreen.setBackgroundColor(getColor(R.color.lime));
                myEditor. putInt("COLOR",greenBTN.getId());
                myEditor.apply();

            }
        });
        blueBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mainScreen.setBackgroundColor(getColor(R.color.blue));
                myEditor. putInt("COLOR",blueBTN.getId());
                myEditor.apply();

            }
        });
    }


}