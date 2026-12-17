Anotador de eventos

RF01 = O app deve abrir
RF02 = O app deve dar adicionar eventos
RF03 = O app deve registrar: nome, local, data, orçamento, os ingredientes para o evento e sua quantidade, peso e valor unitario.
RF04 = A lista dos eventos registrados devem estar no inicio dos apps numerados
RF05 = O evento deve poder ser editado e excluido
RF06 = O app deve mostrar os eventos pesquisados corretamente
RF07 = O app não pode fechar em nenhum desses feitos

Bruno de Almeida Pedreira
<img width="351" height="548" alt="{E0578486-D60D-406D-BC52-7E1F7E7AD97D}" src="https://github.com/user-attachments/assets/b10d38e7-0912-4d37-bb80-a9dfd004c054" />

## Matriz de rastreabilidade

| Requisito | Classe(s) | Teste |
|---|---|---|
| RF01 – Cadastrar evento (nome, local e data) | `CadastroEventoActivity`, `EventoDao.inserir`, `Evento` | CT01, CT11 |
| RF02 – Registrar o orçamento do evento | `CadastroEventoActivity`, `OrcamentoDao`, `Orcamento` | CT02 |
| RF03 – Registrar os ingredientes do evento (nome, quantidade e unidade de medida) | `CadastroEventoActivity`, `IngredienteDao`, `EventoIngredienteDao`, `Ingrediente`, `EventoIngrediente` | CT03, CT12, CT13, CT14 |
| RF04 – Listar eventos com RecyclerView e Adapter | `MainActivity`, `EventoAdapter` (`EventoViewHolder`), `EventoDao.listar` | CT04 |
| RF05 – Buscar evento por id | `EventoDao.buscarPorId`, `MainActivity` (filtro da barra de pesquisa) | CT05 |
| RF06 – Pesquisar evento pelo nome enquanto digita | `MainActivity` (barra de pesquisa com lupa) | CT06 |
| RF07 – Editar evento, orçamento e ingredientes | `EventoAdapter` (menu ⋮), `CadastroEventoActivity` (modo edição), `EventoDao.atualizar`, `OrcamentoDao.atualizar` | CT07 |
| RF08 – Excluir evento com confirmação | `EventoAdapter` (menu ⋮), `MainActivity.confirmarExclusao`, `EventoDao.excluir` | CT08, CT09 |
| RF09 – Manter os dados após fechar o app | `DbHelper` (SQLiteOpenHelper), `EventoDao`, `OrcamentoDao`, `IngredienteDao`, `EventoIngredienteDao` | CT10 |
| RNF01 – Validar campos obrigatórios e limites (nome até 100 e local até 150 caracteres) | `CadastroEventoActivity`, `DbHelper` (restrições `CHECK`) | CT11, CT15 |

### Casos de teste (manuais)

| Código | Descrição | Resultado esperado |
|---|---|---|
| CT01 | Tocar no botão +, preencher nome, local, data, orçamento e um ingrediente, e salvar | O evento aparece na lista da tela inicial |
| CT02 | Cadastrar um evento com orçamento de 3200,50 e abri-lo para edição | O valor do orçamento aparece preenchido |
| CT03 | Adicionar dois ingredientes à lista e salvar | Ao editar o evento, os dois ingredientes aparecem com quantidade e unidade |
| CT04 | Abrir o app com eventos cadastrados | O RecyclerView mostra um item para cada evento |
| CT05 | Digitar o id de um evento (ex.: 3) na barra de pesquisa | Aparece o evento de id 3 |
| CT06 | Digitar parte do nome, sem acento ou em maiúsculas | Aparecem os eventos com nome parecido |
| CT07 | Menu ⋮ > Editar, alterar o local e salvar | O local novo aparece na lista |
| CT08 | Menu ⋮ > Excluir e confirmar | O evento sai da lista |
| CT09 | Menu ⋮ > Excluir e cancelar | O evento continua na lista |
| CT10 | Cadastrar um evento, fechar o app por completo e abrir de novo | O evento continua na lista |
| CT11 | Tentar salvar com nome, local, data ou orçamento vazios | O app avisa que há campos vazios e não salva |
| CT12 | Adicionar ingrediente com quantidade 0 | O app recusa e avisa |
| CT13 | Adicionar o mesmo ingrediente duas vezes no mesmo evento | O app avisa que ele já está na lista |
| CT14 | Usar um ingrediente já cadastrado em kg, escolhendo g | O app recusa e pede a mesma unidade |
| CT15 | Digitar mais de 100 caracteres no nome do evento | O campo não aceita além do limite 
