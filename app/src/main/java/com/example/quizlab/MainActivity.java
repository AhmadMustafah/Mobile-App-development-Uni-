package com.example.quizlab;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    RadioGroup rg1, rg2, rg3, rg4, rg5;
    Button btnSubmit;
    TextView txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rg1 = findViewById(R.id.radioGroup1);
        rg2 = findViewById(R.id.radioGroup2);
        rg3 = findViewById(R.id.radioGroup3);
        rg4 = findViewById(R.id.radioGroup4);
        rg5 = findViewById(R.id.radioGroup5);
        btnSubmit = findViewById(R.id.btn);
        txtResult = findViewById(R.id.result);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                int marks = 0;

                int selectedQ1 = rg1.getCheckedRadioButtonId();
                if (selectedQ1 == R.id.delhiq1)
                    marks++;

                int selectedQ2 = rg2.getCheckedRadioButtonId();
                if (selectedQ2 == R.id.aliJq2)
                    marks++;

                int selectedQ3 = rg3.getCheckedRadioButtonId();
                if (selectedQ3 == R.id.noq3)
                    marks++;

                int selectedQ4 = rg4.getCheckedRadioButtonId();
                if (selectedQ4 == R.id.volatileq4)
                    marks++;

                int selectedQ5 = rg5.getCheckedRadioButtonId();
                if (selectedQ5 == R.id.brainq5)
                    marks++;

                txtResult.setText("Result: " + marks + " Marks");
                Toast.makeText(MainActivity.this, "You got " + marks + " Marks!", Toast.LENGTH_LONG).show();
            }
        });
    }
}
