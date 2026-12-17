package com.example.projetofinal;

import android.app.DatePickerDialog;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.projetofinal.dao.EventoDao;
import com.example.projetofinal.dao.EventoIngredienteDao;
import com.example.projetofinal.dao.IngredienteDao;
import com.example.projetofinal.dao.OrcamentoDao;
import com.example.projetofinal.database.DBHelper;
import com.example.projetofinal.model.Evento;
import com.example.projetofinal.model.EventoIngrediente;
import com.example.projetofinal.model.Ingrediente;
import com.example.projetofinal.model.Orcamento;
import com.example.projetofinal.validacao.EventoValidador;
import com.example.projetofinal.validacao.ValidacaoException;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class CadastroEventoActivity extends AppCompatActivity {

    private final EventoValidador validador = new EventoValidador();

    private long idEventoEdicao = -1;
    private TextView txtTitulo;
    private EditText edtNomeEvento;
    private EditText edtLocalEvento;
    private EditText edtDataEvento;
    private EditText edtOrcamento;
    private EditText edtNomeIngrediente;
    private EditText edtQuantidade;
    private EditText edtCusto;
    private Spinner spnUnidade;
    private LinearLayout llIngredientes;
    private final List<ItemForm> itens = new ArrayList<>();

    private DBHelper dbHelper;
    private EventoDao eventoDao;
    private OrcamentoDao orcamentoDao;
    private IngredienteDao ingredienteDao;
    private EventoIngredienteDao eventoIngredienteDao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro_evento);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(barras.left, barras.top, barras.right, barras.bottom);
            return insets;
        });

        dbHelper = new DBHelper(this);
        eventoDao = new EventoDao(dbHelper);
        orcamentoDao = new OrcamentoDao(dbHelper);
        ingredienteDao = new IngredienteDao(dbHelper);
        eventoIngredienteDao = new EventoIngredienteDao(dbHelper);

        txtTitulo = findViewById(R.id.txtTitulo);
        edtNomeEvento = findViewById(R.id.edtNomeEvento);
        edtLocalEvento = findViewById(R.id.edtLocalEvento);
        edtDataEvento = findViewById(R.id.edtDataEvento);
        edtOrcamento = findViewById(R.id.edtOrcamento);
        edtNomeIngrediente = findViewById(R.id.edtNomeIngrediente);
        edtQuantidade = findViewById(R.id.edtQuantidade);
        edtCusto = findViewById(R.id.edtCusto);
        spnUnidade = findViewById(R.id.spnUnidade);
        llIngredientes = findViewById(R.id.llIngredientes);
        Button btnAdicionarIngrediente = findViewById(R.id.btnAdicionarIngrediente);
        Button btnSalvar = findViewById(R.id.btnSalvar);
        Button btnCancelar = findViewById(R.id.btnCancelar);

        edtDataEvento.setOnClickListener(v -> escolherData());
        btnAdicionarIngrediente.setOnClickListener(v -> adicionarIngrediente());
        btnSalvar.setOnClickListener(v -> salvar());
        btnCancelar.setOnClickListener(v -> finish());

        spnUnidade.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item,
                EventoValidador.UNIDADES.toArray(new String[0])));

        idEventoEdicao = getIntent().getLongExtra("id_evento", -1);
        if (idEventoEdicao != -1) {
            carregarParaEdicao();
        }
    }

    private void carregarParaEdicao() {
        Evento evento = eventoDao.buscarPorId(idEventoEdicao);
        if (evento == null) {
            avisar("Evento não encontrado");
            finish();
            return;
        }

        txtTitulo.setText("Editar evento");
        edtNomeEvento.setText(evento.getNomeEvento());
        edtLocalEvento.setText(evento.getLocalEvento());
        edtDataEvento.setText(evento.getDataEvento());

        Orcamento orcamento = orcamentoDao.buscarPorEvento(idEventoEdicao);
        if (orcamento != null) {
            edtOrcamento.setText(new DecimalFormat("0.##").format(orcamento.getValorOrcado()));
        }

        for (EventoIngrediente ligacao : eventoIngredienteDao.listarPorEvento(idEventoEdicao)) {
            Ingrediente ingrediente = ingredienteDao.buscarPorId(ligacao.getIdIngrediente());
            if (ingrediente != null) {
                itens.add(new ItemForm(ingrediente.getNome(), ligacao.getQuantidade(),
                        ingrediente.getUnidadeMedida(), ingrediente.getCustoUnitario()));
            }
        }
        atualizarListaIngredientes();
    }

    private void escolherData() {
        Calendar hoje = Calendar.getInstance();

        new DatePickerDialog(this, (view, ano, mes, dia) ->
                edtDataEvento.setText(String.format(Locale.US, "%04d-%02d-%02d", ano, mes + 1, dia)),
                hoje.get(Calendar.YEAR), hoje.get(Calendar.MONTH),
                hoje.get(Calendar.DAY_OF_MONTH)).show();
    }

    private void avisar(String mensagem) {
        Toast.makeText(this, mensagem, Toast.LENGTH_SHORT).show();
    }

    private void adicionarIngrediente() {
        String nome;
        double quantidade;
        double custo;
        String unidade = (String) spnUnidade.getSelectedItem();

        try {
            nome = validador.validarNomeIngrediente(edtNomeIngrediente.getText().toString());
            quantidade = validador.validarQuantidade(edtQuantidade.getText().toString());
            custo = validador.validarCusto(edtCusto.getText().toString());
            validador.validarUnidade(unidade);
            validador.validarNaoDuplicado(nome, nomesDosItens());
        } catch (ValidacaoException e) {
            avisar(e.getMessage());
            return;
        }

        itens.add(new ItemForm(nome, quantidade, unidade, custo));

        edtNomeIngrediente.setText("");
        edtQuantidade.setText("");
        edtCusto.setText("");
        atualizarListaIngredientes();
    }

    private List<String> nomesDosItens() {
        List<String> nomes = new ArrayList<>();
        for (ItemForm item : itens) {
            nomes.add(item.nome);
        }
        return nomes;
    }

    private void atualizarListaIngredientes() {
        llIngredientes.removeAllViews();

        float densidade = getResources().getDisplayMetrics().density;
        int espaco = (int) (14 * densidade);
        int margem = (int) (8 * densidade);
        DecimalFormat formato = new DecimalFormat("0.###");

        for (ItemForm item : new ArrayList<>(itens)) {
            TextView linha = new TextView(this);
            linha.setText(item.nome + " — " + formato.format(item.quantidade) + " " + item.unidade);
            linha.setTextColor(ContextCompat.getColor(this, R.color.gf_texto));
            linha.setBackgroundResource(R.drawable.bg_card_branco);
            linha.setPadding(espaco, espaco, espaco, espaco);

            LinearLayout.LayoutParams parametros = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            parametros.topMargin = margem;
            linha.setLayoutParams(parametros);

            linha.setOnClickListener(v -> {
                itens.remove(item);
                atualizarListaIngredientes();
            });

            llIngredientes.addView(linha);
        }
    }

    private void salvar() {
        String nome = edtNomeEvento.getText().toString().trim();
        String local = edtLocalEvento.getText().toString().trim();
        String data = edtDataEvento.getText().toString().trim();
        double orcamento;

        try {
            validador.validarDadosEvento(nome, local, data);
            orcamento = validador.validarOrcamento(edtOrcamento.getText().toString());
            validador.validarListaIngredientes(itens.size());
        } catch (ValidacaoException e) {
            avisar(e.getMessage());
            return;
        }

        String erro = salvarNoBanco(nome, local, data, orcamento, itens);
        if (erro != null) {
            avisar(erro);
            return;
        }

        avisar(idEventoEdicao != -1 ? "Evento atualizado" : "Evento cadastrado");
        finish();
    }

    private String salvarNoBanco(String nome, String local, String data,
                                 double orcamento, List<ItemForm> itens) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.beginTransaction();
        try {
            long idEvento;

            if (idEventoEdicao != -1) {
                idEvento = idEventoEdicao;

                if (eventoDao.atualizar(new Evento(idEvento, nome, local, data)) < 1) {
                    return "Não foi possível atualizar o evento";
                }

                Orcamento atual = orcamentoDao.buscarPorEvento(idEvento);
                if (atual != null) {
                    if (orcamentoDao.atualizar(
                            new Orcamento(atual.getIdOrcamento(), idEvento, orcamento)) < 1) {
                        return "Não foi possível atualizar o orçamento";
                    }
                } else if (orcamentoDao.inserir(new Orcamento(0, idEvento, orcamento)) == -1) {
                    return "Não foi possível salvar o orçamento";
                }

                for (EventoIngrediente antigo : eventoIngredienteDao.listarPorEvento(idEvento)) {
                    eventoIngredienteDao.excluir(idEvento, antigo.getIdIngrediente());
                }
            } else {
                idEvento = eventoDao.inserir(new Evento(0, nome, local, data));
                if (idEvento == -1) {
                    return "Não foi possível salvar o evento";
                }

                if (orcamentoDao.inserir(new Orcamento(0, idEvento, orcamento)) == -1) {
                    return "Não foi possível salvar o orçamento";
                }
            }

            for (ItemForm item : itens) {
                long idIngrediente;
                Ingrediente existente = ingredienteDao.buscarPorNome(item.nome);

                if (existente != null) {
                    try {
                        validador.validarUnidadeCompativel(
                                item.nome, existente.getUnidadeMedida(), item.unidade);
                    } catch (ValidacaoException e) {
                        return e.getMessage();
                    }
                    idIngrediente = existente.getIdIngrediente();
                } else {
                    idIngrediente = ingredienteDao.inserir(
                            new Ingrediente(0, item.nome, item.unidade, item.custo));
                    if (idIngrediente == -1) {
                        return "Não foi possível salvar o ingrediente \"" + item.nome + "\"";
                    }
                }

                if (eventoIngredienteDao.inserir(
                        new EventoIngrediente(idEvento, idIngrediente, item.quantidade)) == -1) {
                    return "Não foi possível salvar os ingredientes do evento";
                }
            }

            db.setTransactionSuccessful();
            return null;
        } finally {
            db.endTransaction();
        }
    }

    private static class ItemForm {
        final String nome;
        final double quantidade;
        final String unidade;
        final double custo;

        ItemForm(String nome, double quantidade, String unidade, double custo) {
            this.nome = nome;
            this.quantidade = quantidade;
            this.unidade = unidade;
            this.custo = custo;
        }
    }
}