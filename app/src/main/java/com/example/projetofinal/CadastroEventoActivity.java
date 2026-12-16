package com.example.projetofinal;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.projetofinal.R;

import com.example.projetofinal.dao.EventoDao;
import com.example.projetofinal.database.DBHelper;
import com.example.projetofinal.model.Evento;

import java.util.Calendar;
import java.util.Locale;

public class CadastroEventoActivity extends AppCompatActivity {

    private EditText edtNomeEvento;
    private EditText edtLocalEvento;
    private EditText edtDataEvento;
    private EventoDao eventoDao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro_evento);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(barras.left, barras.top, barras.right, barras.bottom);
            return insets;
        });

        eventoDao = new EventoDao(new DBHelper(this));

        edtNomeEvento = findViewById(R.id.edtNomeEvento);
        edtLocalEvento = findViewById(R.id.edtLocalEvento);
        edtDataEvento = findViewById(R.id.edtDataEvento);
        Button btnSalvar = findViewById(R.id.btnSalvar);
        Button btnCancelar = findViewById(R.id.btnCancelar);

        edtDataEvento.setOnClickListener(v -> escolherData());
        btnSalvar.setOnClickListener(v -> salvar());
        btnCancelar.setOnClickListener(v -> finish());
    }

    private void escolherData() {
        Calendar hoje = Calendar.getInstance();

        new DatePickerDialog(this, (view, ano, mes, dia) ->
                edtDataEvento.setText(String.format(Locale.US, "%04d-%02d-%02d", ano, mes + 1, dia)),
                hoje.get(Calendar.YEAR), hoje.get(Calendar.MONTH),
                hoje.get(Calendar.DAY_OF_MONTH)).show();
    }

    private void salvar() {
        String nome = edtNomeEvento.getText().toString().trim();
        String local = edtLocalEvento.getText().toString().trim();
        String data = edtDataEvento.getText().toString().trim();

        if (nome.isEmpty() || local.isEmpty() || data.isEmpty()) {
            Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show();
            return;
        }

        long id = eventoDao.inserir(new Evento(0, nome, local, data));

        if (id == -1) {
            Toast.makeText(this, "Não foi possível salvar o evento", Toast.LENGTH_SHORT).show();
            return;
        }

        Toast.makeText(this, "Evento cadastrado", Toast.LENGTH_SHORT).show();
        finish();
    }
}