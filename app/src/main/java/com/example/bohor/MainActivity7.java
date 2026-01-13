package com.example.bohor;

import android.os.Bundle;
import android.text.Html;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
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

public class MainActivity7 extends AppCompatActivity {
    private EditText inputText;
    private EditText outputText;
    private Button submitButton;

    private final String API_URL = "https://api-inference.huggingface.co/models/Yah216/Arabic_poem_meter_3"; // استبدل بالرابط الصحيح لنموذج التشكيل
    private final String a = ""; // ضع مفتاح API هنا
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main7);

        inputText = findViewById(R.id.inputText);
        outputText = findViewById(R.id.outputText);
        submitButton = findViewById(R.id.submitButton);

        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String text = inputText.getText().toString().trim();
                if (text.isEmpty()) {
                    Toast.makeText(MainActivity7.this, "الرجاء إدخال نص", Toast.LENGTH_SHORT).show();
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
                runOnUiThread(() -> Toast.makeText(MainActivity7.this, "فشل الاتصال بالخادم", Toast.LENGTH_SHORT).show());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                if (response.isSuccessful()) {
                    try {
                        String responseBody = response.body().string();
                        Log.d("tshoooooo", responseBody);

                        // تحويل الاستجابة إلى JSONObject
                        JSONArray jsonResponse = new JSONArray(responseBody);
                        Log.d("tshoooooo2", jsonResponse.toString());


                        // استخراج المصفوفة الثانية من العنصر الأول في المصفوفة الأولى
                        JSONArray secondArray = jsonResponse.getJSONArray(0);  // الحصول على أول عنصر (الذي يحتوي على المصفوفة الثانية)
                        Log.d("tshoooooo4", secondArray.toString());

                        // استخراج العنصر الأول من المصفوفة الثانية
                        JSONObject firstItem = secondArray.getJSONObject(0);
                        Log.d("tshoooooo5", firstItem.toString());

                        // استخراج قيمة الـ "label" من العنصر الأول في المصفوفة الثانية
                        String label = firstItem.getString("label");

                        // عرض النتيجة في الـ outputText
                        final String result = "هذه الابيات تنتمى الي بحر: " + label;
                        Log.d("tshoooooo", result);

                        // تحديث واجهة المستخدم
                        runOnUiThread(() -> {
                            String resultText = result;  // النص الأساسي مع بحر الشعر

                            // إضافة النص المناسب بناءً على قيمة "label"
                            switch (label) {
                                case "المديد":
                                    resultText += " " + Html.fromHtml(getString(R.string.madeed));
                                    break;
                                case "البسيط":
                                    resultText += " " + String.valueOf(Html.fromHtml(getString(R.string.baseet)));
                                    break;
                                case "الكامل":
                                    resultText += " " + String.valueOf(Html.fromHtml(getString(R.string.kaamel)));
                                    break;
                                case "الوافر":
                                    resultText += " " + String.valueOf(Html.fromHtml(getString(R.string.waafir)));
                                    break;
                                case "الهزج":
                                    resultText += " " + String.valueOf(Html.fromHtml(getString(R.string.hazaj)));
                                    break;
                                case "الرجز":
                                    resultText += " " + String.valueOf(Html.fromHtml(getString(R.string.rajaz)));
                                    break;
                                case "الرمل":
                                    resultText += " " + String.valueOf(Html.fromHtml(getString(R.string.raml)));
                                    break;
                                case "السريع":
                                    resultText += " " + String.valueOf(Html.fromHtml(getString(R.string.saree)));
                                    break;
                                case "المنسرح":
                                    resultText += " " + String.valueOf(Html.fromHtml(getString(R.string.mansarrah)));
                                    break;
                                case "الخفيف":
                                    resultText += " " + String.valueOf(Html.fromHtml(getString(R.string.khafif)));
                                    break;
                                case "المضارع":
                                    resultText += " " + String.valueOf(Html.fromHtml(getString(R.string.modar3)));
                                    break;
                                case "المقتضب":
                                    resultText += " " + String.valueOf(Html.fromHtml(getString(R.string.muqtadab)));
                                    break;
                                case "المجتث":
                                    resultText += " " + String.valueOf(Html.fromHtml(getString(R.string.majtath)));
                                    break;
                                case "المتدارك":
                                    resultText += " " + String.valueOf(Html.fromHtml(getString(R.string.mutadarak)));
                                    break;
                                case "المتقارب":
                                    resultText += " " + String.valueOf(Html.fromHtml(getString(R.string.mutaqareb)));
                                    break;
                                case "الطويل":
                                    resultText += " " + String.valueOf(Html.fromHtml(getString(R.string.tawel)));
                                    break;
                                default:
                                    resultText = "اسم غير صحيح";
                                    break;
                            }

                            // تحديث واجهة المستخدم
                            outputText.setText(resultText);
                        });

                    } catch (JSONException e) {
                        e.printStackTrace();
                        runOnUiThread(() -> Toast.makeText(MainActivity7.this, "حدث خطأ في معالجة البيانات", Toast.LENGTH_SHORT).show());
                    }
                } else {
                    runOnUiThread(() -> new android.os.Handler().postDelayed(() -> addTashkeel(text), 1000));
                }
            }




        });
    }
}