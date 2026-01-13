package com.example.bohor;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class MainActivity8 extends AppCompatActivity {
    private EditText inputText;
    private EditText outputText;
    private Button submitButton;
    public static final MediaType JSON
            = MediaType.get("application/json; charset=utf-8");
    OkHttpClient client = new OkHttpClient.Builder()
            .connectTimeout(60, TimeUnit.SECONDS) // Set connect timeout to 30 seconds
            .readTimeout(60, TimeUnit.SECONDS)    // Set read timeout to 30 seconds
            .build();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main8);

        inputText = findViewById(R.id.inputText);
        outputText = findViewById(R.id.outputText);
        submitButton = findViewById(R.id.submitButton);

        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String question = inputText.getText().toString().trim();
                callAPI(question);



            }
        });



    }

    void callAPI(String question){
        //okhttp
        JSONObject jsonBody = new JSONObject();
        try {
            jsonBody.put("model", "gpt-3.5-turbo");

            // Create an array for messages
            JSONArray messagesArray = new JSONArray();

            // Assuming question is a string, add it as a user message
            JSONObject userMessage = new JSONObject();
            userMessage.put("role", "user");
            userMessage.put("content", "أختبر هذه الابيات من ناحية القافية والوزن و الاخطاء النحوية واللغوية والاملائية وارسلها بعد التعديل مع اضافة التشكيل مع توضيع البحر الشعري الذي تنتمي اليه الابيات والتفعيلات الخاصة بها مع شرح التعديلات التي تمت وارسلها ايضا بالتفصيل "+question);
            messagesArray.put(userMessage);




            jsonBody.put("messages", messagesArray);

            jsonBody.put("max_tokens", 4000);
            jsonBody.put("temperature", 0);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        RequestBody body = RequestBody.create(jsonBody.toString(),JSON);
        Request request = new Request.Builder()
                .url("https://api.openai.com/v1/chat/completions")

                .post(body)
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {
                outputText.setText("Failed to load response due to "+e.getMessage());
            }




            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                try {
                    if (response.isSuccessful()) {
                        handleSuccessfulResponse(response);
                    } else {
                        handleErrorResponse(response);
                    }
                } finally {
                    if (response.body() != null) {
                        response.body().close();
                    }
                }
            }

            private void handleSuccessfulResponse(Response response) {
                try {
                    JSONObject jsonObject = new JSONObject(response.body().string());
                    JSONArray choicesArray = jsonObject.getJSONArray("choices");

                    if (choicesArray.length() > 0) {
                        JSONObject firstChoice = choicesArray.getJSONObject(0);
                        JSONObject messageObject = firstChoice.getJSONObject("message");
                        String result = messageObject.optString("content", "");

                        runOnUiThread(() -> outputText.setText(result.trim())); // UI update
                    }
                } catch (JSONException | IOException e) {
                    e.printStackTrace();
                }
            }

            private void handleErrorResponse(Response response) {
                try {
                    String errorMessage = response.body().string();
                    runOnUiThread(() -> outputText.setText("Failed to load response. Error: " + errorMessage)); // UI update
                } catch (IOException e) {
                    e.printStackTrace();
                    runOnUiThread(() -> outputText.setText("Failed to parse error response.")); // UI update
                }
            }


        });





    }


}