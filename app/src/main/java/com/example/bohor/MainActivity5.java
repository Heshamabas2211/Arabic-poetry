package com.example.bohor;

import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MainActivity5 extends AppCompatActivity {
    private EditText poemInput;
    private EditText poemInput1;

    private TextView resultText;
    private Button analyzeButton;

    // التفعيلات لجميع البحور الشعرية
    private final String[] seas = {
            "البحر الطويل \n مثال \n طَوِيلٌ لَهُ دُونَ الْبُحُورِ فَضَائِلُ",
            "البحر المديد \n مثال \n لِمَدِيدِ الشِّعْرِ عِنْدِي صِفَاتُ",
            "البحر البسيط \n مثال \n إِنَّ الْبَسِيطَ لَدَيهِ يُبْسَطُ الْأَمَلُ",
            "البحر الوافر \n مثال \n بُحُورُ الشِّعْرِ وَافِرُهَا جَمِيلُ",
            "البحر الكامل \n مثال \n كَمُلَ الْجَمَالَ مِنَ الْبُحُورِ الْكَامِلُ",
            "بحر الهزج \n مثال \n عَلَى الأَهْزَاجِ تَسْهِيلُ",
            "بحر الرجز \n مثال \n فِي أَبْحُرِ الْأَرْجَازِ بَحْرٌ يَسْهُلُ",
            "بحر الرمل \n مثال \n رَمَلُ الْأَبْحُرِ تَرْوِيهِ الثِّقَاتُ",
            "البحر السريع \n مثال \n بَحْرٌ سَرِيعٌ مَا لَهُ سَاحِلُ",
            "البحر المنسرح \n مثال \n مُنْسَرِحٌ فِيهِ يُضْرَبُ الْمَثَلُ",
            "البحر الخفيف \n مثال \n يَا خَفِيفًا خَفَّتْ بِهِ الْحَرَكَاتُ",
            "البحر المضارع \n مثال \n تُعَدُّ الْمُضَارِعَاتُ",
            "البحر المقتضب\n مثال \n اِقْتَضِبْ كَمَا سَأَلُوا",
            "البحر المجتث \n مثال \n إِنْ جُثَّتِ الْحَرَكَاتُ",
            "البحر المتقارب \n مثال \n عَنِ الْمُتَقَارِبِ قَالَ الْخَلِيلُ",
            "البحر المتدارك \n مثال \n حَرَكَاتُ المُحْدَثِ تَنْتَقِلُ\n"
    };

    // التفعيلات لكل بحر
    private final String[] patterns = {
            "فَعُولُنْ مَفَاعِيلُنْ فَعُولُنْ مَفَاعِلُ", // البحر الطويل
            "فَاعِلَاتُنْ فَاعِلُنْ فَاعِلَاتُ", // البحر المديد
            "مُسْتَفْعِلُنْ فَاعِلُنْ مُسْتَفْعِلُنْ فَعِلُ", // البحر البسيط
            "مُفَاعَلَتُنْ مُفَاعَلَتُنْ فَعُولُ", // البحر الوافر
            "مُتَفَاعِلُنْ مُتَفَاعِلُنْ مُتَفَاعِلُ", // البحر الكامل
            "مَفَاعِيلُنْ مَفَاعِيلُ", // بحر الهزج
            "مُسْتَفْعِلُنْ مُسْتَفْعِلُنْ مُسْتَفْعِلُ", // بحر الرجز
            "فَاعِلَاتُنْ فَاعِلَاتُنْ فَاعِلَاتُ", // بحر الرمل
            "مُسْتَفْعِلُنْ مُسْتَفْعِلُنْ فَاعِلُ", // البحر السريع
            "مُسْتَفْعِلُنْ مَفْعُولَاتُ مُفْتَعِلُ", // البحر المنسرح
            "فَاعِلَاتُنْ مُسْتَفْعِلُنْ فَاعِلَاتُ", // البحر الخفيف
            "مَفَاعِيلُ فَاعِلَاتُ", // البحر المضارع
            "مَفْعُولاتُ مُفْتَعِلُ", // البحر المقتضب
            "مُسْتَفْعِلُنْ فَاعِلَاتُ", // البحر المجتث
            "فَعُولُنْ فَعُولُنْ فَعُولُنْ فَعُولُ", // البحر المتقارب
            "فَعِلُنْ فَعِلُنْ فَعِلُنْ فَعِلُ" // البحر المتدارك
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main5);

        poemInput = findViewById(R.id.poemInput);
        poemInput1 = findViewById(R.id.poemInput1);

        resultText = findViewById(R.id.resultText);
        analyzeButton = findViewById(R.id.analyzeButton);

        analyzeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String poem = poemInput.getText().toString().trim();
                String poem1 = poemInput1.getText().toString().trim();

                if (!poem.isEmpty()) {
                    String result = analyzePoem(poem);
                    resultText.setText(result);
                } else if(!poem1.isEmpty()) {
                    String bhr = poemInput1.getText().toString().trim();
                    switch (bhr) {

                        case "المديد":
                            resultText.setText(Html.fromHtml(getString(R.string.madeed)));
                            break;
                        case "البسيط":
                            resultText.setText(Html.fromHtml(getString(R.string.baseet)));
                            break;
                        case "الكامل":
                            resultText.setText(Html.fromHtml(getString(R.string.kaamel)));
                            break;
                        case "الوافر":
                            resultText.setText(Html.fromHtml(getString(R.string.waafir)));
                            break;
                        case "الهزج":
                            resultText.setText(Html.fromHtml(getString(R.string.hazaj)));
                            break;
                        case "الرجز":
                            resultText.setText(Html.fromHtml(getString(R.string.rajaz)));
                            break;
                        case "الرمل":
                            resultText.setText(Html.fromHtml(getString(R.string.raml)));
                            break;
                        case "السريع":
                            resultText.setText(Html.fromHtml(getString(R.string.saree)));
                            break;
                        case "المنسرح":
                            resultText.setText(Html.fromHtml(getString(R.string.mansarrah)));
                            break;
                        case "الخفيف":
                            resultText.setText(Html.fromHtml(getString(R.string.khafif)));
                            break;
                        case "المضارع":
                            resultText.setText(Html.fromHtml(getString(R.string.modar3)));
                            break;
                        case "المقتضب":
                            resultText.setText(Html.fromHtml(getString(R.string.muqtadab)));
                            break;
                        case "المجتث":
                            resultText.setText(Html.fromHtml(getString(R.string.majtath)));
                            break;
                        case "المتدارك":
                            resultText.setText(Html.fromHtml(getString(R.string.mutadarak)));
                            break;
                        case "المتقارب":
                            resultText.setText(Html.fromHtml(getString(R.string.mutaqareb)));
                            break;
                        case "الطويل":
                            resultText.setText(Html.fromHtml(getString(R.string.tawel)));

                            break;

                        default:
                            resultText.setText("اسم غير صحيح");
                            break;
                    }
                }
            }
        });
    }

    // دالة لتحليل الشعر
    private String analyzePoem(String poem) {
        // التحقق من كل بحر باستخدام التعبيرات المنتظمة
        for (int i = 0; i < patterns.length; i++) {
            Pattern pattern = Pattern.compile(patterns[i]);
            Matcher matcher = pattern.matcher(poem);
            if (matcher.find()) {
                return "التفعيلات تنتمي إلى " + seas[i] ;
            }
        }
        return "التفعيلات لا تنتمي إلى أي بحر معروف.";
    }
}