/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.curso.view;

import br.com.ifba.curso.controller.CursoController;
import br.com.ifba.curso.entity.Curso;
import org.springframework.context.ApplicationContext;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

/**
 * Tela de formulário para cadastrar um novo curso ou editar um existente.
 */
public class CursoFormulario extends JDialog {

    private JTextField txtNome;
    private JTextField txtDescricao;
    private JTextField txtQuantidade;
    private JTextField txtFornecedor;
    private JButton btnSalvar;
    private JButton btnCancelar;

    // Curso recebido para edição (null = novo cadastro)
    private Curso cursoEditando;

    // Controller gerenciado pelo Spring
    private CursoController cursoController;

    // Contexto do Spring
    private ApplicationContext context;

    /**
     * Construtor recebe o contexto do Spring para buscar o Controller.
     */
    public CursoFormulario(JFrame parent, Curso cursoEditar, ApplicationContext context) {
        super(parent, true);
        this.cursoEditando = cursoEditar;
        this.context = context;
        // Pega o Controller como Bean gerenciado pelo Spring
        this.cursoController = context.getBean(CursoController.class);
        initComponents();
        preencherCamposSeEdicao();
    }

    private void initComponents() {
        setTitle(cursoEditando == null ? "Cadastrar Novo Curso" : "Editar Curso");
        setSize(420, 340);
        setLocationRelativeTo(getParent());
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(30, 40, 60));

        // ---- Título ----
        JLabel lblTitulo = new JLabel(
            cursoEditando == null ? "  Novo Curso" : "  Editar Curso", SwingConstants.LEFT
        );
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 17));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setBackground(new Color(50, 120, 200));
        lblTitulo.setOpaque(true);
        lblTitulo.setPreferredSize(new Dimension(0, 45));

        // ---- Painel de campos ----
        JPanel painelCampos = new JPanel(new GridBagLayout());
        painelCampos.setBackground(new Color(40, 52, 75));
        painelCampos.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 5, 8, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font labelFont = new Font("Segoe UI", Font.BOLD, 13);

        // Campo Nome
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        painelCampos.add(criarLabel("Nome:", labelFont), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        txtNome = criarCampo();
        painelCampos.add(txtNome, gbc);

        // Campo Descrição
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        painelCampos.add(criarLabel("Descrição:", labelFont), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        txtDescricao = criarCampo();
        painelCampos.add(txtDescricao, gbc);

        // Campo Quantidade
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        painelCampos.add(criarLabel("Quantidade:", labelFont), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        txtQuantidade = criarCampo();
        painelCampos.add(txtQuantidade, gbc);

        // Campo Fornecedor
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0;
        painelCampos.add(criarLabel("Fornecedor:", labelFont), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        txtFornecedor = criarCampo();
        painelCampos.add(txtFornecedor, gbc);

        // ---- Botões ----
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        painelBotoes.setBackground(new Color(30, 40, 60));

        btnCancelar = new JButton("Cancelar");
        btnCancelar.setBackground(new Color(100, 60, 60));
        btnCancelar.setForeground(Color.WHITE);
        btnCancelar.setFocusPainted(false);
        btnCancelar.setOpaque(true);
        btnCancelar.setBorderPainted(false);

        btnSalvar = new JButton(cursoEditando == null ? "Salvar" : "Atualizar");
        btnSalvar.setBackground(new Color(50, 130, 80));
        btnSalvar.setForeground(Color.WHITE);
        btnSalvar.setFocusPainted(false);
        btnSalvar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnSalvar.setOpaque(true);
        btnSalvar.setBorderPainted(false);

        painelBotoes.add(btnCancelar);
        painelBotoes.add(btnSalvar);

        // ---- Eventos ----
        btnCancelar.addActionListener((ActionEvent e) -> dispose());

        btnSalvar.addActionListener((ActionEvent e) -> {
            if (validarCampos()) {
                try {
                    Curso curso = getCursoDoFormulario();
                    String resultado;
                    if (cursoEditando == null) {
                        // Novo cadastro via Controller do Spring
                        resultado = cursoController.salvar(curso);
                    } else {
                        // Edição via Controller do Spring
                        resultado = cursoController.atualizar(curso);
                    }
                    JOptionPane.showMessageDialog(this, resultado);
                    // Fecha só se não tiver erro
                    if (!resultado.startsWith("ERRO")) {
                        dispose();
                    }
                } catch (Exception ex) {
                    // Tratamento de exceção: mostra o erro sem travar o programa
                    JOptionPane.showMessageDialog(this,
                        "Erro ao salvar curso: " + ex.getMessage(),
                        "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        add(lblTitulo, BorderLayout.NORTH);
        add(painelCampos, BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.SOUTH);
    }

    /**
     * Preenche os campos com os dados do curso se for edição.
     */
    private void preencherCamposSeEdicao() {
        if (cursoEditando != null) {
            txtNome.setText(cursoEditando.getNome());
            txtDescricao.setText(cursoEditando.getDescricao());
            txtFornecedor.setText(cursoEditando.getFornecedor());
            if (cursoEditando.getQuantidade() != null)
                txtQuantidade.setText(String.valueOf(cursoEditando.getQuantidade()));
        }
    }

    /**
     * Valida os campos obrigatórios antes de salvar.
     */
    private boolean validarCampos() {
        if (txtNome.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "O campo Nome é obrigatório!", "Atenção", JOptionPane.WARNING_MESSAGE);
            txtNome.requestFocus();
            return false;
        }
        if (!txtQuantidade.getText().trim().isEmpty()) {
            try {
                Integer.parseInt(txtQuantidade.getText().trim());
            } catch (NumberFormatException ex) {
                // Tratamento de exceção: quantidade deve ser número inteiro
                JOptionPane.showMessageDialog(this, "Quantidade deve ser um número!", "Atenção", JOptionPane.WARNING_MESSAGE);
                txtQuantidade.requestFocus();
                return false;
            }
        }
        return true;
    }

    /**
     * Monta o objeto Curso com os dados do formulário.
     */
    private Curso getCursoDoFormulario() {
        // Se for edição, reutiliza o objeto para manter o ID
        Curso c = cursoEditando != null ? cursoEditando : new Curso();
        c.setNome(txtNome.getText().trim());
        c.setDescricao(txtDescricao.getText().trim());
        c.setFornecedor(txtFornecedor.getText().trim());
        if (!txtQuantidade.getText().trim().isEmpty())
            c.setQuantidade(Integer.parseInt(txtQuantidade.getText().trim()));
        return c;
    }

    private JLabel criarLabel(String texto, Font font) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(font);
        lbl.setForeground(Color.WHITE);
        return lbl;
    }

    private JTextField criarCampo() {
        JTextField campo = new JTextField();
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        campo.setBackground(new Color(60, 72, 100));
        campo.setForeground(Color.WHITE);
        campo.setCaretColor(Color.WHITE);
        campo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(80, 100, 140)),
            BorderFactory.createEmptyBorder(4, 8, 4, 8)
        ));
        campo.setPreferredSize(new Dimension(220, 30));
        return campo;
    }
}