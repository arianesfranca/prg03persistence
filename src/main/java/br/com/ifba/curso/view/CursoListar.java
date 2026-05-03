/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.curso.view;

import br.com.ifba.curso.entity.Curso;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class CursoListar extends JFrame {

    private JTextField txtProcurar;
    private JButton btnNovoCurso;
    private JButton btnHomescreen;
    private JTable tabelaCursos;
    private DefaultTableModel modeloTabela;

    private static final String[] COLUNAS = {
        "NOME", "CARGA HORÁRIA", "DESCRIÇÃO", "FORNECEDOR", "REMOVER", "EDITAR"
    };

    public CursoListar() {
        initComponents();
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

        btnNovoCurso = new JButton("+");
        btnNovoCurso.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btnNovoCurso.setBackground(new Color(60, 80, 120));
        btnNovoCurso.setForeground(Color.WHITE);
        btnNovoCurso.setFocusPainted(false);
        btnNovoCurso.setPreferredSize(new Dimension(50, 35));
        btnNovoCurso.setToolTipText("Cadastrar novo curso");

        btnHomescreen = new JButton("⌂ Homescreen");
        btnHomescreen.setBackground(new Color(50, 120, 200));
        btnHomescreen.setForeground(Color.WHITE);
        btnHomescreen.setFocusPainted(false);
        btnHomescreen.setFont(new Font("Segoe UI", Font.BOLD, 13));

        painelTopo.add(new JLabel("🔍"));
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
        tabelaCursos.getColumnModel().getColumn(5).setMaxWidth(70);

        JScrollPane scrollPane = new JScrollPane(tabelaCursos);
        scrollPane.getViewport().setBackground(new Color(45, 55, 75));

        // ---- Eventos ----
        btnNovoCurso.addActionListener((ActionEvent e) -> {
            CursoFormulario formulario = new CursoFormulario(this, null);
            formulario.setVisible(true);
        });

        btnHomescreen.addActionListener((ActionEvent e) -> {
            JOptionPane.showMessageDialog(this, "Voltando para a tela inicial...");
        });

        tabelaCursos.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int linha = tabelaCursos.getSelectedRow();
                int coluna = tabelaCursos.getSelectedColumn();

                if (linha >= 0) {
                    if (coluna == 4) { // REMOVER
                        int opcao = JOptionPane.showConfirmDialog(
                            CursoListar.this,
                            "Deseja realmente excluir este curso?",
                            "Confirmar Exclusão",
                            JOptionPane.YES_NO_OPTION,
                            JOptionPane.WARNING_MESSAGE
                        );
                        if (opcao == JOptionPane.YES_OPTION) {
                            // TODO: lógica JPA na próxima atividade
                            modeloTabela.removeRow(linha);
                        }
                    } else if (coluna == 5) { // EDITAR
                        // TODO: passar o Curso selecionado
                        CursoFormulario formulario = new CursoFormulario(CursoListar.this, null);
                        formulario.setVisible(true);
                    }
                }
            }
        });

        // ---- Dados de exemplo (remover quando JPA for implementado) ----
        modeloTabela.addRow(new Object[]{"Java Básico", 40, "Programação", "Empresa A", "🗑", "✏"});
        modeloTabela.addRow(new Object[]{"Python", 80, "Programação", "Empresa C", "🗑", "✏"});
        modeloTabela.addRow(new Object[]{"Banco de Dados", 60, "Tecnologia", "Empresa B", "🗑", "✏"});

        add(painelTopo, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    public void recarregarTabela(List<Curso> cursos) {
        modeloTabela.setRowCount(0);
        for (Curso c : cursos) {
            modeloTabela.addRow(new Object[]{
                c.getNome(), c.getCargaHoraria(), c.getDescricao(),
                c.getFornecedor(), "🗑", "✏"
            });
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CursoListar().setVisible(true));
    }
}