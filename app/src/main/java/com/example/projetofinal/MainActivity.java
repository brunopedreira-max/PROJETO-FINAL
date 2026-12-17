package com.example.projetofinal;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;

import com.example.projetofinal.CadastroEventoActivity;
import com.example.projetofinal.R;
import com.example.projetofinal.dao.EventoAdapter;
import com.example.projetofinal.dao.EventoDao;
import com.example.projetofinal.database.DBHelper;
import com.example.projetofinal.model.Evento;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class MainActivity extends AppCompatActivity {

    private EventoDao eventoDao;
    private EventoAdapter adapter;
    private TextView txtVazio;
    private EditText edtBuscar;
    private final List<Evento> todosEventos = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(barras.left, barras.top, barras.right, barras.bottom);
            return insets;
        });

        eventoDao = new EventoDao(new DBHelper(this));

        txtVazio = findViewById(R.id.txtVazio);
        edtBuscar = findViewById(R.id.edtBuscar);
        edtBuscar.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                aplicarFiltro();
            }
        });
        RecyclerView recyclerEventos = findViewById(R.id.recyclerEventos);
        adapter = new EventoAdapter(new ArrayList<>(), new EventoAdapter.OpcoesListener() {
            @Override
            public void aoEditar(Evento evento) {
                editarEvento(evento);
            }

            @Override
            public void aoExcluir(Evento evento) {
                confirmarExclusao(evento);
            }
        });
        recyclerEventos.setAdapter(adapter);

        FloatingActionButton fabAdicionar = findViewById(R.id.fabAdicionar);
        fabAdicionar.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, CadastroEventoActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        carregarEventos();
    }

    private void editarEvento(Evento evento) {
        Intent intent = new Intent(this, CadastroEventoActivity.class);
        intent.putExtra("id_evento", evento.getIdEvento());
        startActivity(intent);
    }

    private void confirmarExclusao(Evento evento) {
        new AlertDialog.Builder(this)
                .setTitle("Excluir evento")
                .setMessage("Excluir \"" + evento.getNomeEvento()
                        + "\"? O orçamento e a lista de ingredientes dele também serão apagados.")
                .setPositiveButton("Excluir", (dialog, which) -> {
                    if (eventoDao.excluir(evento.getIdEvento()) > 0){
                        Toast.makeText(this, "Evento excluído", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(this, "Não foi possível excluir", Toast.LENGTH_SHORT).show();
                    }
                    carregarEventos();
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }

    private void carregarEventos() {
        todosEventos.clear();
        todosEventos.addAll(eventoDao.listar());
        aplicarFiltro();
    }

    private String normalizar(String texto) {
        return Normalizer.normalize(texto, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .toLowerCase()
                .trim();
    }

    private void aplicarFiltro() {
        String busca = normalizar(edtBuscar.getText().toString());
        if (busca.startsWith("#")) {
            busca = busca.substring(1);
        }

        List<Evento> filtrados = new ArrayList<>();
        for (Evento evento : todosEventos) {
            boolean achouId = !busca.isEmpty()
                    && String.valueOf(evento.getIdEvento()).startsWith(busca);
            boolean achouNome = normalizar(evento.getNomeEvento()).contains(busca);

            if (busca.isEmpty() || achouId || achouNome) {
                filtrados.add(evento);
            }
        }

        adapter.atualizar(filtrados);
        txtVazio.setText(todosEventos.isEmpty()
                ? "Nenhum evento cadastrado.\nToque no + para adicionar."
                : "Nenhum evento encontrado.");
        txtVazio.setVisibility(filtrados.isEmpty() ? View.VISIBLE : View.GONE);
    }
}