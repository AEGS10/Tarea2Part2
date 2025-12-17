package ec.edu.ug.tarea2;

import android.os.Bundle;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    TextView tvSaludo;
    static final String KEY_SALUDO = "saludo";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        tvSaludo = findViewById(R.id.tvSaludo);

        if (savedInstanceState != null) {
            tvSaludo.setText(savedInstanceState.getString(KEY_SALUDO));
        } else {
            String nombre = getIntent().getStringExtra("nombre");
            tvSaludo.setText("Hola, " + nombre);
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString(KEY_SALUDO, tvSaludo.getText().toString());
    }
}

