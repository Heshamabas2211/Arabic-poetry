package com.example.bohor;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class MainActivity6 extends AppCompatActivity {
    private EditText inputText;
    private EditText outputText;
    private Button submitButton;

    private final String API_URL = "https://api-inference.huggingface.co/models/basharalrfooh/Fine-Tashkeel"; // استبدل بالرابط الصحيح لنموذج التشكيل
    private final String a = ""; // ضع مفتاح API هنا
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main6);

        inputText = findViewById(R.id.inputText);
        outputText = findViewById(R.id.outputText);
        submitButton = findViewById(R.id.submitButton);

        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String text = inputText.getText().toString().trim();
                if (text.isEmpty()) {
                    Toast.makeText(MainActivity6.this, "الرجاء إدخال نص", Toast.LENGTH_SHORT).show();
                } else {
                    addTashkeel(text);
                }
            }
        });
    }

    private void addTashkeel(String text) {
        OkHttpClient client = new OkHttpClient();
        MediaType JSON = MediaType.parse("application/json; charset=utf-8");

        JSONObject jsonObject = new JSONObject();
        try {
            jsonObject.put("inputs", text);
        } catch (JSONException e) {
            e.printStackTrace();
        }

        RequestBody body = RequestBody.create(JSON, jsonObject.toString());
        Request request = new Request.Builder()
                .url(API_URL)
                .addHeader("Authorization", "Bearer " + API_KEY)
                .post(body)
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                e.printStackTrace();
                runOnUiThread(() -> Toast.makeText(MainActivity6.this, "فشل الاتصال بالخادم", Toast.LENGTH_SHORT).show());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                if (response.isSuccessful()) {
                    try {
                        String responseBody = response.body().string();
                        Log.d("res",responseBody);
                        // تحويل الاستجابة إلى JSONArray بدلاً من JSONObject
                        JSONArray jsonResponse = new JSONArray(responseBody);
                        // الوصول إلى العنصر الأول من المصفوفة (هنا نستخدم getJSONObject(0) للحصول على العنصر الأول)
                        JSONObject firstItem = jsonResponse.getJSONObject(0);
                        // الحصول على النص المُشكل
                        final String result = firstItem.getString("generated_text");
                        Log.d("tsh",result);
                        // تحديث واجهة المستخدم مع النص المُشكل
                        runOnUiThread(() -> outputText.setText(result));
                    } catch (JSONException e) {
                        e.printStackTrace();
                        runOnUiThread(() -> Toast.makeText(MainActivity6.this, "حدث خطأ في معالجة البيانات", Toast.LENGTH_SHORT).show());
                    }
                } else {
                    runOnUiThread(() -> new android.os.Handler().postDelayed(() -> addTashkeel(text), 1000));
                }
            }

        });
    }
}