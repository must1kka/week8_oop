package com.example.week8;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {


    private EditText inputFirstNumber;
    private EditText inputSecondNumber;
    private TextView resultOutput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        inputFirstNumber = findViewById(R.id.inputFirstNumber);
        inputSecondNumber = findViewById(R.id.inputSecondNumber);

        resultOutput = findViewById(R.id.textResult);
    }


    public void addNumbers(View view){
        int number1= Integer.valueOf(inputFirstNumber.getText().toString());
        int number2= Integer.valueOf(inputSecondNumber.getText().toString());

        int result=number1+number2;

        resultOutput.setText(String.valueOf(result));
    }
    public void subtractNumbers(View view){
        int number1= Integer.valueOf(inputFirstNumber.getText().toString());
        int number2= Integer.valueOf(inputSecondNumber.getText().toString());

        int result=number1-number2;

        resultOutput.setText(String.valueOf(result));
    }
    public void multiplyNumbers(View view){
        int number1= Integer.valueOf(inputFirstNumber.getText().toString());
        int number2= Integer.valueOf(inputSecondNumber.getText().toString());

        int result=number1*number2;

        resultOutput.setText(String.valueOf(result));
    }
    public void divideNumbers(View view){
        int number1= Integer.valueOf(inputFirstNumber.getText().toString());
        int number2= Integer.valueOf(inputSecondNumber.getText().toString());

        if(number2!=0) {
            int result = number1 / number2;
            resultOutput.setText(String.valueOf(result));
        } else {
            resultOutput.setText("Undefined");
        }


    }
}