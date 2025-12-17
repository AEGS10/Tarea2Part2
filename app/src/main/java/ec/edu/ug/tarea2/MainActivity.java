package ec.edu.ug.tarea2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etNombre;
    static final String KEY_NOMBRE = "nombre";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNombre = findViewById(R.id.etNombre);
        Button btnEnviar = findViewById(R.id.btnEnviar);

        // Restaurar texto al rotar
        if (savedInstanceState != null) {
            etNombre.setText(savedInstanceState.getString(KEY_NOMBRE));
        }

        btnEnviar.setOnClickListener(v -> {
            String nombre = etNombre.getText().toString();

            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra("nombre", nombre);
            startActivity(intent);
        });
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString(KEY_NOMBRE, etNombre.getText().toString());
    }
}
