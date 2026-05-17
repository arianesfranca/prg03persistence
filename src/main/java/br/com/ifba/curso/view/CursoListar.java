/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.curso.view;

import br.com.ifba.curso.controller.CursoController;
import br.com.ifba.curso.entity.Curso;
import org.springframework.context.ApplicationContext;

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

    // Controller gerenciado pelo Spring
    private CursoController cursoController;

    // Contexto do Spring para passar ao formulário
    private ApplicationContext context;

    // Lista atual de cursos para pegar o ID pelo índice da linha
    private List<Curso> listaCursos;

    private static final String[] COLUNAS = {
        "NOME", "QUANTIDADE", "DESCRIÇÃO", "FORNECEDOR", "REMOVER", "EDITAR"
    };

    /**
     * Construtor recebe o contexto do Spring para buscar os Beans.
     */
    public CursoListar(ApplicationContext context) {
        this.context = context;
        // Pega o Controller como Bean gerenciado pelo Spring
        this.cursoController = context.getBean(CursoController.class);
        initComponents();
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

        btnNovoCurso = new JButton("+");
        btnNovoCurso.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btnNovoCurso.setBackground(new Color(60, 80, 120));
        btnNovoCurso.setForeground(Color.WHITE);
        btnNovoCurso.setFocusPainted(false);
        btnNovoCurso.setPreferredSize(new Dimension(50, 35));
        btnNovoCurso.setOpaque(true);
        btnNovoCurso.setBorderPainted(false);

        btnHomescreen = new JButton("Homescreen");
        btnHomescreen.setBackground(new Color(50, 120, 200));
        btnHomescreen.setForeground(Color.WHITE);
        btnHomescreen.setFocusPainted(false);
        btnHomescreen.setFont(new Font("Segoe UI", Font.BOLD, 13));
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
        scrollPane.setColumnHeaderView(tabelaCursos.getTableHeader());

        // ---- Eventos ----

        // Abre formulário de novo curso passando o context do Spring
        btnNovoCurso.addActionListener((ActionEvent e) -> {
            CursoFormulario formulario = new CursoFormulario(this, null, context);
            formulario.setVisible(true);
            carregarCursos();
        });

        btnHomescreen.addActionListener((ActionEvent e) -> {
            JOptionPane.showMessageDialog(this, "Voltando para a tela inicial...");
        });

        // Clique nas colunas REMOVER e EDITAR
        tabelaCursos.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int linha = tabelaCursos.getSelectedRow();
                int coluna = tabelaCursos.getSelectedColumn();

                if (linha >= 0 && listaCursos != null) {
                    Curso cursoSelecionado = listaCursos.get(linha);

                    if (coluna == 4) { // REMOVER
                        int opcao = JOptionPane.showConfirmDialog(
                            CursoListar.this,
                            "Deseja realmente excluir o curso \"" + cursoSelecionado.getNome() + "\"?",
                            "Confirmar Exclusão",
                            JOptionPane.YES_NO_OPTION,
                            JOptionPane.WARNING_MESSAGE
                        );
                        if (opcao == JOptionPane.YES_OPTION) {
                            // Chama o controller para remover
                            String resultado = cursoController.remover(cursoSelecionado.getId());
                            JOptionPane.showMessageDialog(CursoListar.this, resultado);
                            carregarCursos();
                        }

                    } else if (coluna == 5) { // EDITAR
                        // Passa o context do Spring ao formulário de edição
                        CursoFormulario formulario = new CursoFormulario(
                            CursoListar.this, cursoSelecionado, context
                        );
                        formulario.setVisible(true);
                        carregarCursos();
                    }
                }
            }
        });

        // Busca em tempo real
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
            listaCursos = cursoController.listarTodos();
            modeloTabela.setRowCount(0);
            for (Curso c : listaCursos) {
                modeloTabela.addRow(new Object[]{
                    c.getNome(),
                    c.getQuantidade(),
                    c.getDescricao(),
                    c.getFornecedor(),
                    "X",
                    "Editar"
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Erro ao carregar cursos: " + e.getMessage(),
                "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Filtra a tabela pelo texto digitado na busca.
     */
    private void filtrarTabela(String texto) {
        modeloTabela.setRowCount(0);
        for (Curso c : listaCursos) {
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
}