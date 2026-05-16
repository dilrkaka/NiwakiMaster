package com.example.niwakimaster;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.EditText;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    private static final int CAMERA_PERMISSION_CODE = 100;
    private static final int CAMERA_REQUEST_CODE = 101;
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
                //вылезают кнопочки
                if (name.isEmpty() || row.isEmpty() || num.isEmpty()){
                    Toast.makeText(MainActivity.this, "Поля заполни", Toast.LENGTH_SHORT).show();
                } else {
                    String message = "Сосна " + name + " (ряд " + row + ", №" + num + ") анализ!";
                    Toast.makeText(MainActivity.this, message, Toast.LENGTH_LONG).show();

                    //проверяем и запускаем дальшейние действия прилож
                    checkCameraPermission();
                }
            }
        });
    }

    private void checkCameraPermission() {
        int permissionCheck = ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA);
        //запросила камеру
        if (permissionCheck == PackageManager.PERMISSION_GRANTED) {
            openCamera();
        } else {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CAMERA},
                    CAMERA_PERMISSION_CODE
            );
        }
    }

    private void openCamera() {
        Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        // Простая проверка, что на телефоне вообще есть камера
        if (cameraIntent.resolveActivity(getPackageManager()) != null) {
            startActivityForResult(cameraIntent, CAMERA_REQUEST_CODE);
        } else {
            Toast.makeText(this, "Приложение камеры не найдено", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == CAMERA_PERMISSION_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                openCamera();
            } else {
                Toast.makeText(this, "Разрешение на камеру отклонено", Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == CAMERA_REQUEST_CODE && resultCode == RESULT_OK) {
            Toast.makeText(this, "Есть фото ", Toast.LENGTH_SHORT).show();

            // TODO: Сюда мы добавим отправку фото в ИИ
        }
    }
}