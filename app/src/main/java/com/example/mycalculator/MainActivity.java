package com.example.mycalculator;
import android.widget.EditText;
import android.widget.TextView;
import android.view.View;
import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText inputFirstNumber ;

    private EditText inputSecondNumber;

    private TextView textResult;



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

        inputFirstNumber = findViewById(R.id.InputTextField);
        inputSecondNumber = findViewById(R.id.InputTextField2);
        textResult = findViewById(R.id.answer);
    }

    public void addNumbers(View view){
        double number1 = Double.parseDouble(inputFirstNumber.getText().toString());
        double number2 = Double.parseDouble(inputSecondNumber.getText().toString());
        textResult.setText(String.valueOf(number1 + number2));
    }

    public void multiplyNumbers(View view){
        double number1 = Double.parseDouble(inputFirstNumber.getText().toString());
        double number2 = Double.parseDouble(inputSecondNumber.getText().toString());
        textResult.setText(String.valueOf(number1 * number2));
        }

    public void substractNumbers(View view) {
        double number1 = Double.parseDouble(inputFirstNumber.getText().toString());
        double number2 = Double.parseDouble(inputSecondNumber.getText().toString());
        textResult.setText(String.valueOf(number1 - number2));
    }

    public void divideNumbers(View view) {
        double number1 = Double.parseDouble(inputFirstNumber.getText().toString());
        double number2 = Double.parseDouble(inputSecondNumber.getText().toString());
        if(number2 != 0){
            textResult.setText(String.valueOf(number1 / number2));
        }
        else{
            textResult.setText("Error: Division by 0");
        }
    }
}