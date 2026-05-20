package com.example.k234112eapp;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class CalculatorActivity extends AppCompatActivity {
    private static final String PREFS_NAME = ;
    EditText edtFormula;
    Button btnDel, btnEqual;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_calculator);
        addViews();
        addEvent();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void addEvent() {
        btnDel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String current_data=edtFormula.getText().toString();
                //remove last character
                String new_value = "";
                if(current_data.length()>1)
                {
                    new_value=current_data.substring(0,current_data.length()-1);
                }
                //set new value
                edtFormula.setText(new_value);
            }
        });

        btnEqual.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //step 1: add data
                String formula=edtFormula.getText().toString();
                //step 2: invoke library for formula
                String result="";
                edtFormula.setText(result);
            }
        }));
    }
    @Override
    protected void onPause() {
        super.onPause();
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString(KEY_FORMULA, edtFormula.getText().toString());
        editor.apply();
    };

    @Override
    protected void onResume() {
        super.onResume();
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        String savedFormula = prefs.getString(KEY_FORMULA, "");
        edtFormula.setText(savedFormula);
    }

    private void addViews() {
        edtFormula=findViewById(R.id.edtFormula);
        btnDel=findViewById(R.id.btnDel);
        btnEqual=findViewById(R.id.btnEqual);
    }

    public void processInputData(View view) {
        Button btn_clicked= (Button) view;
        //old value
        String old_value=btn_clicked.getText().toString();
        //input value
        String input_value=btn_clicked.getText().toString();
        String new_value=old_value+input_value;
        edtFormula.setText(new_value);
    }
}