package com.example.bohor;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);

        Button myButton = findViewById(R.id.button);
        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) LinearLayout thlel = findViewById(R.id.thlel);

        thlel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MainActivity2.this, MainActivity7.class);
                startActivity(i); // invoke the SecondActivity.
            }
        });


        LinearLayout serch = findViewById(R.id.sech);

        serch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MainActivity2.this, MainActivity5.class);
                startActivity(i); // invoke the SecondActivity.
            }
        });


        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) LinearLayout tsh = findViewById(R.id.tsh);

        tsh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MainActivity2.this, MainActivity6.class);
                startActivity(i); // invoke the SecondActivity.
            }
        });

        LinearLayout ai = findViewById(R.id.ai);

        ai.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MainActivity2.this, MainActivity3.class);
                startActivity(i); // invoke the SecondActivity.
            }
        });

        LinearLayout grm = findViewById(R.id.grammer);

        grm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MainActivity2.this, MainActivity4.class);
                startActivity(i); // invoke the SecondActivity.
            }
        });

        LinearLayout hlp = findViewById(R.id.help);

        hlp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MainActivity2.this, MainActivity8.class);
                startActivity(i); // invoke the SecondActivity.
            }
        });
        // Set an OnClickListener
    /*    myButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MainActivity2.this, MainActivity7.class);
                startActivity(i); // invoke the SecondActivity.
                          }
        });*/


     /*   Button myButton2 = findViewById(R.id.button2);

        // Set an OnClickListener
        myButton2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MainActivity2.this, MainActivity5.class);
                startActivity(i); // invoke the SecondActivity.
                           }
        });*/

     /*   Button myButton3 = findViewById(R.id.button3);

        // Set an OnClickListener
        myButton3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MainActivity2.this, MainActivity6.class);
                startActivity(i); // invoke the SecondActivity.
            }
        });


*/

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}