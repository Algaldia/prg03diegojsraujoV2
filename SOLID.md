
# Task 01 - Apontar principios SOLID no codigo

Arquivo: ProdutoService
Linhas: 10 a 14
Princípio D — Inversão de Dependência

```java
private final ProdutoIDao produtoDao;

    public ProdutoService(ProdutoIDao produtoDao) {
        this.produtoDao = produtoDao;
    }
```

Arquivo: ProdutoController
Linhas: 15 a 18
Principio S - Single Responsibility Principle (Responsabilidade Única)

```java
private final ProdutoIDao produtoDao;

    public ProdutoService(ProdutoIDao produtoDao) {
        this.produtoDao = produtoDao;
    }
```

Arquivo: ProdutoDao
Linhas: 15 a 16
Principio O — Open/Closed Principle (Aberto/Fechado)

```java
public class ProdutoDao extends GenericDao<Produto>
        implements ProdutoIDao {
```

Arquivo: Produto
Linhas: 19
Principio L — Substituição de Liskov

```java
public class Produto extends PersistenceEntity {
```

Arquivo: GenericIDao
Linhas: 14 a 25
Principio I — Interface Segregation Principle (Segregação de Interfaces).

```java
public interface GenericIDao<Entity extends PersistenceEntity> {

    Entity save(Entity objeto);

    Entity update(Entity objeto);

    void delete(Entity objeto);

    Entity findById(Long id);

    List<Entity> findAll();
}
```

# Task 02

Arquivo - CadastroProduto
Linhas: 217 a 295
Princípio envolvido: S — Single Responsibility Principle.

Problema identificado: O método concentra diversas tarefas, incluindo criação e edição de produtos, leitura dos campos da interface, conversão de valores, comunicação com o Controller e tratamento de exceções.

```java
    private void btnCadastrarActionPerformed(java.awt.event.ActionEvent evt) {                                             


        try {
            // Cria o Service

            Produto produto;

            // Verifica se é cadastro ou edição
            if (tipo == 0) {
                produto = new Produto();
            } else {
                produto = modificarProduto;

                if (produto == null) {
                    JOptionPane.showMessageDialog(
                            this,
                            "Produto não encontrado."
                    );
                    return;
                }
            }

            // Preenche os dados
            produto.setNome(txtNome.getText().trim());
            produto.setLote(txtLote.getText().trim());
            produto.setDataValidade(txtValidade.getText().trim());
            produto.setMarca(txtMarca.getText().trim());

            // Converte os valores
            produto.setPreco(
                    Float.parseFloat(txtPreco.getText().trim())
            );

            produto.setQuantidadeEstoque(
                    Integer.parseInt(txtQuantidade.getText().trim())
            );

            // Salva ou atualiza utilizando o Service
            if (tipo == 0) {
                produtoController.save(produto);
            } else {
                produtoController.update(produto);
            }

            JOptionPane.showMessageDialog(
                    this,
                    tipo == 0
                            ? "Produto cadastrado com sucesso!"
                            : "Produto alterado com sucesso!"
            );

            dispose();

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Informe um preço e uma quantidade válidos.",
                    "Dados inválidos",
                    JOptionPane.WARNING_MESSAGE
            );

        } catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Dados inválidos",
                    JOptionPane.WARNING_MESSAGE
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao salvar o produto: " + ex.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE
            );
        }

    }               
```

Arquivo - TelaProduto
Linhas: 251 a 362
Princípio envolvido: S — Single Responsibility Principle.

Problema identificado: O método concentra diversas tarefas.

```java
class BotaoEditor extends AbstractCellEditor
        implements TableCellEditor {

    private final JButton botao;
    private final JTable tabela;
    private final String acao;
    private int linha;
    private final ProdutoIController produtoController;

    public BotaoEditor(JTable tabela, String acao, ProdutoIController produtoController) {
        this.tabela = tabela;
        this.acao = acao;
        this.produtoController = produtoController;

        this.botao = new JButton(acao);

        botao.addActionListener(e -> {

            int linhaModelo = tabela.convertRowIndexToModel(linha);

            Object valorCodigo = tabela.getModel().getValueAt(linhaModelo, 0);
            Long codigo = Long.valueOf(valorCodigo.toString());

            if (acao.equals("Remover")) {

                int resposta = JOptionPane.showConfirmDialog(
                    tabela,
                    "Deseja remover este produto?",
                    "Confirmar remoção",
                    JOptionPane.YES_NO_OPTION
                );

                if (resposta == JOptionPane.YES_OPTION) {
                    try {
                        Produto produto = produtoController.findById(codigo);

                        if (produto != null) {
                            produtoController.delete(produto);
                            ((DefaultTableModel) tabela.getModel()).removeRow(linhaModelo);

                            JOptionPane.showMessageDialog(
                                tabela,
                                "Produto removido com sucesso!"
                            );
                        }

                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(
                            tabela,
                            "Erro ao remover produto: " + ex.getMessage()
                        );
                    }
                }

            } else if (acao.equals("Editar")) {

                try {
                    Produto produto = produtoController.findById(codigo);

                    if (produto != null) {

                        CadastroProduto cadastro = new CadastroProduto(1, produto, produtoController);

                        cadastro.addWindowListener(
                            new java.awt.event.WindowAdapter() {
                                @Override
                                public void windowClosed(
                                        java.awt.event.WindowEvent e) {

                                    // Atualiza a tabela após a edição.
                                    ((TelaProduto) tabela.getTopLevelAncestor())
                                            .buscarProdutos();
                                }
                            }
                        );

                        cadastro.setLocationRelativeTo(null);
                        cadastro.setVisible(true);

                    } else {
                        JOptionPane.showMessageDialog(
                                tabela,
                                "Produto não encontrado."
                        );
                    }

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(
                            tabela,
                            "Erro ao buscar produto: " + ex.getMessage()
                    );
                }
            }

            fireEditingStopped();
        });        
```

Arquivo - TelaCadastro
Linhas: 267 a 368
Princípio envolvido: S — Single Responsibility Principle.

Problema identificado: A classe concentra responsabilidades de interface gráfica, validação dos dados, criação do objeto Usuario e solicitação de cadastro diretamente ao repositório. Isso faz com que a tela tenha diferentes motivos para mudar.


```java
private void btnCriarContaActionPerformed(java.awt.event.ActionEvent evt) {                                              

        boolean erroPreenchidos = false;
        boolean erroPalavraProibidas = false;
        boolean erroCompara = false;
        boolean erroValidacao = false;
        
        if(ValidadorUsuario.nomePreenchido(txtNome.getText())){
            Border border = BorderFactory.createLineBorder(Color.red, 2);
            txtNome.setBorder(border);
            txtNomeErro.setText("Nome não pode estar vazio!");
            erroPreenchidos = true;
        }
        
        if(ValidadorUsuario.cpfPreenchido(txtCpf.getText())){
            Border border = BorderFactory.createLineBorder(Color.red, 2);
            txtCpf.setBorder(border);
            txtCpfErro.setText("CPF não pode estar vazio!");
            erroPreenchidos = true;
        }
        
        if(ValidadorUsuario.nascimentoPreenchido(txtNascimento.getText())){
            Border border = BorderFactory.createLineBorder(Color.red, 2);
            txtNascimento.setBorder(border);
            txtNascimentoErro.setText("<html>Data de Nascimento<br> não     pode estar vazio!</html>");
            erroPreenchidos = true;
        }
        
        if(ValidadorUsuario.telefonePreenchido(txtTelefone.getText())){
            Border border = BorderFactory.createLineBorder(Color.red, 2);
            txtTelefone.setBorder(border);
            txtTelefoneErro.setText("Telefone não pode estar vazio!");
            erroPreenchidos = true;
        }
        
        if(ValidadorUsuario.loginPreenchido(txtLogin.getText())){
            Border border = BorderFactory.createLineBorder(Color.red, 2);
            txtLogin.setBorder(border);
            txtLoginErro.setText("Login não pode estar vazio!");
            erroPreenchidos = true;
        }
        
        if(ValidadorUsuario.senhaPreenchido(String.valueOf(txtSenha.getPassword()))){
            Border border = BorderFactory.createLineBorder(Color.red, 2);
            txtSenha.setBorder(border);
            txtSenhaErro.setText("Senha não pode estar vazio!");
            erroPreenchidos = true;
        }
        
        if(ValidadorUsuario.confirmaSenhaPreenchido(String.valueOf(txtConfirmarSenha.getPassword()))){
            Border border = BorderFactory.createLineBorder(Color.red, 2);
            txtConfirmarSenha.setBorder(border);
            txtConfirmaSenhaErro.setText("Nome não pode estar vazio!");
            erroPreenchidos = true;
        }
        
        if(ValidadorUsuario.contemPalavraProibida(txtLogin.getText())){
            JOptionPane.showMessageDialog(null, "Login contém palavra não permitida.", "ERRO!", 0);
            Border border = BorderFactory.createLineBorder(Color.red, 2);
            txtLogin.setBorder(border);
            txtLoginErro.setText("<html>Login contém palavra<br> não permitida.</html>");
            erroPalavraProibidas = true;
        }
        
        if(ValidadorUsuario.validarTelefone(txtTelefone.getText())){
            Border border = BorderFactory.createLineBorder(Color.red, 2);
            txtTelefone.setBorder(border);
            txtTelefoneErro.setText("Formato invalido");
            erroValidacao = true;
        }
        
        if(ValidadorUsuario.validarCpf(txtCpf.getText())){
            Border border = BorderFactory.createLineBorder(Color.red, 2);
            txtCpf.setBorder(border);
            txtCpfErro.setText("Formato invalido");
            erroValidacao = true;
        }
        
        
        erroCompara = ValidadorUsuario.compararSenhaConfirmaSenha(String.valueOf(txtSenha.getPassword()), String.valueOf(txtConfirmarSenha.getPassword()), txtConfirmaSenhaErro);
        
        if(erroCompara || erroPalavraProibidas || erroPreenchidos || erroValidacao){
            return;
        }
        
        //Armazenando no objeto Usuario.
        Usuario novoUsuario = new Usuario();
        novoUsuario.setNome(txtNome.getText());
        novoUsuario.setCpf(txtCpf.getText());
        novoUsuario.setGenero(String.valueOf(boxGenero.getSelectedItem()));
        novoUsuario.setDataNascimento(txtNascimento.getText());
        novoUsuario.setTelefone(txtTelefone.getText());
        novoUsuario.setCargo(String.valueOf(boxCargo.getSelectedItem()));
        novoUsuario.setLogin(txtLogin.getText());
        novoUsuario.setSenha(String.valueOf(txtSenha.getPassword()));
        
        RepositorioUsuarioEmMemoria listaUsuarios = new RepositorioUsuarioEmMemoria();
        listaUsuarios.cadastrar(novoUsuario);
        
        //manda a mensagem que deu certo e fecha a janela.
        JOptionPane.showMessageDialog(null, "Usuario " + txtNome.getText()+ " cadastrado com sucesso!");
        TelaCadastro.this.dispose();
    } 
```

Task 05 — Comentário desnecessário
- Arquivo: TelaProduto.java
- Método: buscarProdutos()
- Alteração: removido o comentário // Adiciona os resultados na tabela.
- Justificativa: o comentário apenas repetia o que o método modelo.addRow() já expressava claramente. A remoção melhora a legibilidade e evita documentação redundante.