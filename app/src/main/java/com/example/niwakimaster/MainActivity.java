package com.example.niwakimaster;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText editName, editRow, editNumber;
    private Button bTakePhoto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editName = findViewById(R.id.edit_pine_name);
        editRow = findViewById(R.id.edit_pine_row);
        editNumber = findViewById(R.id.edit_pine_number);
        bTakePhoto = findViewById(R.id.button_take_photo);

        bTakePhoto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = editName.getText().toString();
                String row = editRow.getText().toString();
                String num = editNumber.getText().toString();

                if (name.isEmpty() || row.isEmpty() || num.isEmpty()){
                    Toast.makeText(MainActivity.this, "Поля заполни", Toast.LENGTH_SHORT).show();
                } else {
                    String message = "Сосна" + name + "(ряд " + row + ", №" + num + ") анализ!";
                    Toast.makeText(MainActivity.this, message, Toast.LENGTH_LONG).show();

                    //здесь камера и иишка
                }
            }
        });
    }
}
