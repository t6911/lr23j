package com.examle.lr23;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText emailAddressEditText;
    private EditText subjectEditText;
    private EditText messageEditText;
    private Button sendButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        setupSendButton();
    }

    private void initViews() {
        emailAddressEditText = findViewById(R.id.email_address);
        subjectEditText = findViewById(R.id.subject);
        messageEditText = findViewById(R.id.message);
        sendButton = findViewById(R.id.send_button);
    }

    private void setupSendButton() {
        sendButton.setOnClickListener(v -> {
            String email = emailAddressEditText.getText().toString().trim();
            String subject = subjectEditText.getText().toString().trim();
            String message = messageEditText.getText().toString().trim();

            if (validateInput(email, subject, message)) {
                sendEmail(email, subject, message);
            }
        });
    }

    private boolean validateInput(String email, String subject, String message) {
        if (email.isEmpty()) {
            Toast.makeText(this, "Введите email адрес", Toast.LENGTH_SHORT).show();
            emailAddressEditText.requestFocus();
            return false;
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(this, "Введите корректный email адрес", Toast.LENGTH_SHORT).show();
            emailAddressEditText.requestFocus();
            return false;
        }

        if (subject.isEmpty()) {
            Toast.makeText(this, "Введите тему письма", Toast.LENGTH_SHORT).show();
            subjectEditText.requestFocus();
            return false;
        }

        if (message.isEmpty()) {
            Toast.makeText(this, "Введите сообщение", Toast.LENGTH_SHORT).show();
            messageEditText.requestFocus();
            return false;
        }

        return true;
    }

    private void sendEmail(String email, String subject, String message) {

        String emailInfo = String.format(
                "Письмо отправлено!\n" +
                        "Кому: %s\n" +
                        "Тема: %s\n" +
                        "Сообщение: %s",
                email, subject, message.length() > 50 ? message.substring(0, 50) + "..." : message
        );

        Toast.makeText(this, emailInfo, Toast.LENGTH_LONG).show();
        clearFields();
    }

    private void clearFields() {
        emailAddressEditText.setText("");
        subjectEditText.setText("");
        messageEditText.setText("");
        emailAddressEditText.requestFocus();
    }
}