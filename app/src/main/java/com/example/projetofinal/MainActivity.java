package com.example.projetofinal;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import com.example.projetofinal.dao.EventoAdapter;
import com.example.projetofinal.dao.EventoDao;
import com.example.projetofinal.database.DBHelper;
import com.example.projetofinal.model.Evento;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class MainActivity extends AppCompatActivity {

    private EventoDao eventoDao;
    private EventoAdapter adapter;
    private TextView txtVazio;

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
                    if (eventoDao.excluir(evento.getIdEvento()) > 0) {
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
        List<Evento> eventos = eventoDao.listar();
        adapter.atualizar(eventos);
        txtVazio.setVisibility(eventos.isEmpty() ? View.VISIBLE : View.GONE);
    }
}