/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.curso.view;

import br.com.ifba.curso.dao.ICursoDAO;
import br.com.ifba.curso.dao.impl.CursoDAOImpl;
import br.com.ifba.curso.entity.Curso;


import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

/**
 * Tela principal que lista todos os cursos cadastrados.
 * Permite buscar, adicionar, editar e remover cursos.
 */
public class CursoListar extends JFrame {

    private JTextField txtProcurar;
    private JButton btnNovoCurso;
    private JButton btnHomescreen;
    private JTable tabelaCursos;
    private DefaultTableModel modeloTabela;

    // DAO responsável pelas operações com o banco
    private ICursoDAO cursoDAO = new CursoDAOImpl();

    // Guarda a lista atual para pegar o ID pelo índice da linha
    private List<Curso> listaCursos;

    private static final String[] COLUNAS = {
        "NOME", "QUANTIDADE", "DESCRIÇÃO", "FORNECEDOR", "REMOVER", "EDITAR"
    };

    public CursoListar() {
        initComponents();
        // Carrega os cursos do banco ao abrir a tela
        carregarCursos();
    }

    private void initComponents() {
        setTitle("Gerenciar Cursos");
        setSize(850, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(30, 40, 60));

        // ---- Painel do topo ----
        JPanel painelTopo = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        painelTopo.setBackground(new Color(30, 40, 60));

        txtProcurar = new JTextField(20);
        txtProcurar.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtProcurar.setToolTipText("Procurar...");
        txtProcurar.setBackground(new Color(60, 72, 100));
        txtProcurar.setForeground(Color.WHITE);
        txtProcurar.setCaretColor(Color.WHITE);

        // Botão "+" para novo curso
        btnNovoCurso = new JButton("+");
        btnNovoCurso.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btnNovoCurso.setBackground(new Color(60, 80, 120));
        btnNovoCurso.setForeground(Color.WHITE);
        btnNovoCurso.setFocusPainted(false);
        btnNovoCurso.setPreferredSize(new Dimension(50, 35));
        btnNovoCurso.setToolTipText("Cadastrar novo curso");
        // Impede que o Windows sobrescreva as cores
        btnNovoCurso.setOpaque(true);
        btnNovoCurso.setBorderPainted(false);

        // Botão Homescreen
        btnHomescreen = new JButton("Homescreen");
        btnHomescreen.setBackground(new Color(50, 120, 200));
        btnHomescreen.setForeground(Color.WHITE);
        btnHomescreen.setFocusPainted(false);
        btnHomescreen.setFont(new Font("Segoe UI", Font.BOLD, 13));
        // Impede que o Windows sobrescreva as cores
        btnHomescreen.setOpaque(true);
        btnHomescreen.setBorderPainted(false);

        painelTopo.add(new JLabel("Buscar:"));
        painelTopo.add(txtProcurar);
        painelTopo.add(btnNovoCurso);
        painelTopo.add(Box.createHorizontalStrut(200));
        painelTopo.add(btnHomescreen);

        // ---- Tabela ----
        modeloTabela = new DefaultTableModel(COLUNAS, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                // Nenhuma célula é editável diretamente na tabela
                return false;
            }
        };

        tabelaCursos = new JTable(modeloTabela);
        tabelaCursos.setRowHeight(32);
        tabelaCursos.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabelaCursos.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabelaCursos.getTableHeader().setBackground(new Color(30, 40, 60));
        tabelaCursos.getTableHeader().setForeground(Color.WHITE);
        tabelaCursos.setBackground(new Color(45, 55, 75));
        tabelaCursos.setForeground(Color.WHITE);
        tabelaCursos.setGridColor(new Color(60, 70, 90));
        tabelaCursos.setSelectionBackground(new Color(80, 110, 160));
        tabelaCursos.getColumnModel().getColumn(4).setMaxWidth(80);
        tabelaCursos.getColumnModel().getColumn(5).setMaxWidth(80);

        JScrollPane scrollPane = new JScrollPane(tabelaCursos);
        scrollPane.getViewport().setBackground(new Color(45, 55, 75));
        // Garante que o cabeçalho apareça corretamente
        scrollPane.setColumnHeaderView(tabelaCursos.getTableHeader());

        // ---- Eventos ----

        // Abre o formulário de cadastro de novo curso
        btnNovoCurso.addActionListener((ActionEvent e) -> {
            CursoFormulario formulario = new CursoFormulario(this, null);
            formulario.setVisible(true);
            carregarCursos(); // atualiza a tabela após fechar o formulário
        });

        btnHomescreen.addActionListener((ActionEvent e) -> {
            JOptionPane.showMessageDialog(this, "Voltando para a tela inicial...");
        });

        // Clique nas colunas REMOVER e EDITAR da tabela
        tabelaCursos.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int linha = tabelaCursos.getSelectedRow();
                int coluna = tabelaCursos.getSelectedColumn();

                if (linha >= 0 && listaCursos != null) {
                    // Pega o curso correspondente à linha clicada
                    Curso cursoSelecionado = listaCursos.get(linha);

                    if (coluna == 4) { // Coluna REMOVER
                        int opcao = JOptionPane.showConfirmDialog(
                            CursoListar.this,
                            "Deseja realmente excluir o curso \"" + cursoSelecionado.getNome() + "\"?",
                            "Confirmar Exclusão",
                            JOptionPane.YES_NO_OPTION,
                            JOptionPane.WARNING_MESSAGE
                        );
                        if (opcao == JOptionPane.YES_OPTION) {
                            try {
                                cursoDAO.remover(cursoSelecionado.getId());
                                JOptionPane.showMessageDialog(CursoListar.this,
                                    "Curso removido com sucesso!");
                                carregarCursos(); // atualiza a tabela
                            } catch (Exception ex) {
                                // Tratamento de exceção: mostra o erro para o usuário
                                JOptionPane.showMessageDialog(CursoListar.this,
                                    "Erro ao remover curso: " + ex.getMessage(),
                                    "Erro", JOptionPane.ERROR_MESSAGE);
                            }
                        }

                    } else if (coluna == 5) { // Coluna EDITAR
                        // Abre o formulário passando o curso selecionado para edição
                        CursoFormulario formulario = new CursoFormulario(CursoListar.this, cursoSelecionado);
                        formulario.setVisible(true);
                        carregarCursos(); // atualiza a tabela após edição
                    }
                }
            }
        });

        // Busca em tempo real conforme o usuário digita
        txtProcurar.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent evt) {
                filtrarTabela(txtProcurar.getText().trim());
            }
        });

        add(painelTopo, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    /**
     * Carrega todos os cursos do banco e preenche a tabela.
     */
    public void carregarCursos() {
        try {
            listaCursos = cursoDAO.listarTodos();
            modeloTabela.setRowCount(0); // limpa a tabela antes de recarregar
            for (Curso c : listaCursos) {
                modeloTabela.addRow(new Object[]{
                    c.getNome(),
                    c.getQuantidade(),
                    c.getDescricao(),
                    c.getFornecedor(),
                    "X",      // botão remover
                    "Editar"  // botão editar
                });
            }
        } catch (Exception e) {
            // Tratamento de exceção: informa o usuário se falhar ao carregar
            JOptionPane.showMessageDialog(this,
                "Erro ao carregar cursos: " + e.getMessage(),
                "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Filtra a tabela conforme o texto digitado na busca.
     * @param texto Texto para filtrar por nome do curso
     */
    private void filtrarTabela(String texto) {
        modeloTabela.setRowCount(0);
        for (Curso c : listaCursos) {
            // Verifica se o nome contém o texto digitado (sem diferenciar maiúsculas)
            if (c.getNome().toLowerCase().contains(texto.toLowerCase())) {
                modeloTabela.addRow(new Object[]{
                    c.getNome(),
                    c.getQuantidade(),
                    c.getDescricao(),
                    c.getFornecedor(),
                    "X",
                    "Editar"
                });
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CursoListar().setVisible(true));
    }
}