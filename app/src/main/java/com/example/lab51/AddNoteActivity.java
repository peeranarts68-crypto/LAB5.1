package com.example.lab51;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddNoteActivity extends AppCompatActivity {


    private EditText etUsername, etNoteTitle, etNoteContent;
    private RadioGroup rgNoteType;
    private RadioButton rbTextNote;
    private Button btnSaveNote;
    private TextView tvDisplayNote;
    public Button clickBackButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_note);

        etUsername = findViewById(R.id.etUsername);
        etNoteTitle = findViewById(R.id.etNoteTitle);
        etNoteContent = findViewById(R.id.etNoteContent);
        rgNoteType = findViewById(R.id.rgNoteType);
        rbTextNote = findViewById(R.id.rbTextNote);
        btnSaveNote = findViewById(R.id.btnSaveNote);
        tvDisplayNote = findViewById(R.id.tvDisplayNote);
        clickBackButton = findViewById(R.id.button4);

        clickBackButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                System.out.println("Back Main");
                Intent clickBack = new Intent(getApplicationContext(), MainActivity.class);
                startActivity(clickBack);
            }
        });

        btnSaveNote.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveNote();
            }
        });
    }




    private void saveNote() {
        String username = etUsername.getText().toString().trim();
        String title = etNoteTitle.getText().toString().trim();
        String content = etNoteContent.getText().toString().trim();

        if (username.isEmpty() || title.isEmpty() || content.isEmpty()) {
            Toast.makeText(this, "กรุณากรอกข้อมูลให้ครบถ้วน", Toast.LENGTH_SHORT).show();
            return;
        }

        User user = new User(username);
        Note note;

        if (rbTextNote.isChecked()) {
            note = new TextNote(title, content, user);
        } else {
            note = new CheckListNote(title, content, user);
        }

        tvDisplayNote.setText(note.getDetails());
        Toast.makeText(this, "บันทึกข้อมูลเรียบร้อยแล้ว", Toast.LENGTH_SHORT).show();
    }
}