package ph.me.galeriazkotem;

import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ImageView obrazek;
    Button next,prev;
    Switch kolorTla;
    EditText editText;
    int currentImage;
    LinearLayout main;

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

        obrazek = findViewById(R.id.imageView);
        next = findViewById(R.id.button2);
        prev = findViewById(R.id.button);
        kolorTla = findViewById(R.id.switch1);
        editText = findViewById(R.id.editTextNumber);
        main = findViewById(R.id.main);

        int[] zdjecia = new int[4];
        zdjecia[0] = R.drawable.kot1;
        zdjecia[1] = R.drawable.kot2;
        zdjecia[2] = R.drawable.kot3;
        zdjecia[3] = R.drawable.kot4;

        currentImage = 0;

        next.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        if (currentImage!=3){
                            currentImage++;
                            obrazek.setImageResource(zdjecia[currentImage]);
                        }
                        else{
                            currentImage=0;
                            obrazek.setImageResource(zdjecia[currentImage]);
                        }
                    }
                }
        );
        prev.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        if (currentImage!=0){
                            currentImage--;
                            obrazek.setImageResource(zdjecia[currentImage]);
                        }
                        else{
                            currentImage=3;
                            obrazek.setImageResource(zdjecia[currentImage]);
                        }
                    }
                }
        );
        kolorTla.setOnCheckedChangeListener(
                new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(@NonNull CompoundButton compoundButton, boolean b) {
                        if (b){
                            main.setBackgroundColor(Color.parseColor("#1565c0"));
                        }
                        else {
                            main.setBackgroundColor(Color.parseColor("#00796B"));
                        }
                    }
                }
        );
        editText.addTextChangedListener(
                new TextWatcher() {
                    @Override
                    public void afterTextChanged(Editable editable) {

                    }

                    @Override
                    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                    }

                    @Override
                    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                        if (!charSequence.toString().isEmpty()) {
                            if (Integer.parseInt(charSequence.toString())<5) {
                                currentImage = Integer.parseInt(charSequence.toString())-1;
                                obrazek.setImageResource(zdjecia[currentImage]);
                            }
                        }
                    }
                }
        );
    }
}