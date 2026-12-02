
package br.com.ifba.produto.view;

import br.com.ifba.produto.controller.ProdutoIController;
import br.com.ifba.usuario.entity.Produto;
import java.awt.Component;
import javax.swing.AbstractCellEditor;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.TableCellEditor;

public class BotaoEditor extends AbstractCellEditor
        implements TableCellEditor {

    private final JButton botaoAcao;
    private final JTable tabela;
    private final String tipoOperacao;
    private int linhaSelecionada;
    private final ProdutoIController produtoController;

    public BotaoEditor(
            JTable tabela,
            String acao,
            ProdutoIController produtoController) {

        this.tabela = tabela;
        this.tipoOperacao = acao;
        this.produtoController = produtoController;

        this.botaoAcao = new JButton(acao);

        botaoAcao.addActionListener(e -> {

            int linhaModelo = tabela.convertRowIndexToModel(linhaSelecionada);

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

                            ((TelaProduto) tabela.getTopLevelAncestor()).buscarProdutos();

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

                        CadastroProduto cadastro =
                                new CadastroProduto(1, produto, produtoController);

                        cadastro.addWindowListener(
                                new java.awt.event.WindowAdapter() {
                            @Override
                            public void windowClosed(
                                    java.awt.event.WindowEvent e) {

                                ((TelaProduto) tabela.getTopLevelAncestor())
                                        .buscarProdutos();
                            }
                        });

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
    }

    @Override
    public Component getTableCellEditorComponent(
            JTable tabela,
            Object valor,
            boolean selecionado,
            int linha,
            int coluna) {

        this.linhaSelecionada = linha;
        botaoAcao.setText(tipoOperacao);
        return botaoAcao;
    }

    @Override
    public Object getCellEditorValue() {
        return tipoOperacao;
    }
}
