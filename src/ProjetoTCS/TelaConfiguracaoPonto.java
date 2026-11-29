/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ProjetoTCS;

import AcessoDados.AcessoDados;
import AcessoDados.SessaoUsuario;
import java.sql.*;
import javax.swing.JOptionPane;
import java.io.*;
import java.util.*;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;

public class TelaConfiguracaoPonto extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TelaConfiguracaoPonto.class.getName());
    private final java.util.List<File> fotosSelecionadas = new ArrayList<>();
    private static final int MAX_FOTOS = 5;
    
    Connection conexao = null; //variável da conexão
    PreparedStatement pst = null; //variável que pega os comandos e executa
    ResultSet rs = null; //variável que pega o resultado do comando
    
    private void escolherFotos() {
        JFileChooser fc = new JFileChooser();
        fc.setMultiSelectionEnabled(true);
        fc.setFileFilter(new FileNameExtensionFilter("Imagens (jpg, png)", "jpg", "jpeg", "png"));
        if (fc.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) return;

        for (File f : fc.getSelectedFiles()) {
            if (fotosSelecionadas.size() >= MAX_FOTOS) {
                JOptionPane.showMessageDialog(this, "Máximo de " + MAX_FOTOS + " fotos.");
                break;
            }
            fotosSelecionadas.add(f);
        }
        atualizaPreview();
    }
    
    private void atualizaPreview() {
        if (fotosSelecionadas.isEmpty()) {
            lblFotos.setIcon(null);
            lblFotos.setText("Clique para inserir fotos");
            return;
        }
        try {
            BufferedImage img = ImageIO.read(fotosSelecionadas.get(0));
            lblFotos.setIcon(new ImageIcon(escala(img, lblFotos.getWidth() - 4, lblFotos.getHeight() - 4)));
            lblFotos.setText("");
            lblFotos.setToolTipText(fotosSelecionadas.size() + " foto(s) selecionada(s)");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Não foi possível ler a imagem.");
        }
    }
    
    // mantém a proporção dentro de largura x altura
    private java.awt.Image escala(BufferedImage img, int maxW, int maxH) {
        double f = Math.min((double) maxW / img.getWidth(), (double) maxH / img.getHeight());
        f = Math.min(f, 1.0);
        return img.getScaledInstance((int) (img.getWidth() * f), (int) (img.getHeight() * f),
                java.awt.Image.SCALE_SMOOTH);
    }

    // lê o arquivo, reduz para no máximo 1280x960 e devolve JPEG em bytes
    private byte[] arquivoParaBytes(File arquivo) throws IOException {
        BufferedImage original = ImageIO.read(arquivo);
        if (original == null) throw new IOException("Arquivo não é uma imagem válida: " + arquivo.getName());
        java.awt.Image reduzida = escala(original, 1280, 960);
        BufferedImage saida = new BufferedImage(reduzida.getWidth(null), reduzida.getHeight(null),
                BufferedImage.TYPE_INT_RGB); // RGB, porque JPEG não aceita transparência
        saida.getGraphics().drawImage(reduzida, 0, 0, null);
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(saida, "jpg", baos);
        return baos.toByteArray();
    }

    public boolean validaCNPJ(String strCNPJ) {
        // mantém só letras e números e deixa em maiúsculo
        strCNPJ = strCNPJ.replaceAll("[^0-9A-Za-z]", "").toUpperCase();

        // 12 primeiros caracteres (números ou letras) + 2 dígitos verificadores numéricos
        if (!strCNPJ.matches("[0-9A-Z]{12}[0-9]{2}")) {
            return false;
        }
        // rejeita sequências repetidas, como 00000000000000
        if (strCNPJ.matches("(.)\\1{13}")) {
            return false;
        }

        int[] peso1 = {5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};
        int[] peso2 = {6, 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};

        int dig1 = calculaDigitoCNPJ(strCNPJ.substring(0, 12), peso1);
        int dig2 = calculaDigitoCNPJ(strCNPJ.substring(0, 12) + dig1, peso2);

        return dig1 == (strCNPJ.charAt(12) - '0') && dig2 == (strCNPJ.charAt(13) - '0');
    }

    private int calculaDigitoCNPJ(String base, int[] pesos) {
        int soma = 0;
        for (int i = 0; i < base.length(); i++) {
            // valor do caractere = código ASCII - 48 (para números dá 0 a 9, para letras A=17, B=18...)
            soma += (base.charAt(i) - '0') * pesos[i];
        }
        int resto = soma % 11;
        return (resto < 2) ? 0 : 11 - resto;
    }
    
    public void fazAlteracao() {
        String sql = "INSERT INTO `dbaustra`.`t_pontos` (`t_usuarios_cdUsuarioPK`, `cdCNPJ`, `dsNome`, `dsEndereco`, `dsCaracteristicas`, `dsDescricao`, `dbNota`, `nmContato`, `bnAgendamento`, 'dbLatidude', 'dbLongitude') "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        String strCNPJ = txtCNPJ.getText();
        String strNome = txtNome.getText();
        String strLocalizacao = txtLocalizacao.getText();
        java.util.List<String> strCaracSelecionadas = lstCaracteristicas.getSelectedValuesList();
        String strCaracteristicas = String.join(";", strCaracSelecionadas);
        String strDescricao = txaDescricao.getText();
        String strContato = txtContato.getText();
        String strLatitude = txtLatidude.getText();
        String strLongitude = txtLongitude.getText();
        boolean boolAgendamento = ckbAgendamento.isSelected();
        
        if (strCNPJ.isEmpty() || strNome.isEmpty() || strLocalizacao.isEmpty() || strDescricao.isEmpty() || 
            strContato.isEmpty() || strCaracSelecionadas.isEmpty() || strLatitude.isEmpty() || strLongitude.isEmpty()){
            //Validação
            JOptionPane.showMessageDialog(null, "Campos OBRIGATÓRIOS NÃO informados!");   
        }
        
        if (fotosSelecionadas.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Insira ao menos uma foto!");
        }
        
        if (!validaCNPJ(strCNPJ)) {
            JOptionPane.showMessageDialog(this, "CNPJ inválido!");
            txtCNPJ.setText("");
            txtCNPJ.requestFocus();
        }
    
        else {
            try {
                conexao.setAutoCommit(false);
                
                pst = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
                //Preparação do comando para definir os valores
                pst.setInt(1,SessaoUsuario.cdUsuarioLogado); //1 = t_usuarios_cdUsuarioPK
                pst.setString(2,strCNPJ.replaceAll("\\D", "")); //2 = cdCNPJ
                pst.setString(3,strNome); //3 = dsNome
                pst.setString(4,strLocalizacao); //4 dsEndereco
                pst.setString(5,strCaracteristicas); //5 = dsCaracteristicas
                pst.setString(6,strDescricao); //6 = dsDescricao
                pst.setDouble(7, 5.0); //7 = dbNota
                pst.setString(8, strContato); //8 = nmContato
                pst.setBoolean(9, boolAgendamento); //9 = bnAgendamento
                double dbLatitude = Double.parseDouble(strLatitude);
                pst.setDouble(10, dbLatitude);
                double dbLongitude = Double.parseDouble(strLongitude);
                pst.setDouble(11, dbLongitude);
                //Determinação se a inclusão funcionou
                int flagCadastro = pst.executeUpdate();
                int cdPonto;
                
                try (ResultSet chaves = pst.getGeneratedKeys()) {
                    if (!chaves.next()) throw new SQLException("Não foi possível obter o id do ponto.");
                    cdPonto = chaves.getInt(1);
                }
                
                String sqlFoto = "INSERT INTO dbaustra.t_fotos (t_pontos_cdPontoPK, imgFoto) VALUES (?, ?)";
                try (PreparedStatement pstFoto = conexao.prepareStatement(sqlFoto)) {
                    for (File f : fotosSelecionadas) {
                        pstFoto.setInt(1, cdPonto);
                        pstFoto.setBytes(2, arquivoParaBytes(f));
                        pstFoto.executeUpdate();
                    }
                }
                
                if (flagCadastro > 0){
                    JOptionPane.showMessageDialog(this, "Seu cadastro foi realizado com sucesso! Seu ponto está disponível para consulta");
                    conexao.commit();
                    this.dispose();
                }else {
                    JOptionPane.showMessageDialog(this, "Houve um erro na inclusão dos dados no banco.");
                }
                
            }catch(Exception varERRO) {
                try {conexao.rollback();} catch (SQLException ignorado) {
                JOptionPane.showMessageDialog(this, "Erro no banco de dados nessa tela: " +varERRO.toString());
                System.out.println("Erro no banco de dados nessa tela: " +varERRO.toString());
            }   finally {
                    try{ conexao.setAutoCommit(true); } catch (SQLException ignorado){}
            }
        }
    }
}
    
    public TelaConfiguracaoPonto() {
        initComponents();
        conexao = AcessoDados.conector();
        scpCadastroPonto.getVerticalScrollBar().setUnitIncrement(16);
        lblFotos.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblFotos.setHorizontalAlignment(SwingConstants.CENTER);
        lblFotos.setText("Clique para inserir fotos");
        lblFotos.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                escolherFotos();
            }
        });
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        scpCadastroPonto = new javax.swing.JScrollPane();
        pnCadastroPonto = new javax.swing.JPanel();
        txtLocalizacao = new javax.swing.JTextField();
        txtNome = new javax.swing.JTextField();
        txtCNPJ = new javax.swing.JTextField();
        txtContato = new javax.swing.JTextField();
        txtLatidude = new javax.swing.JTextField();
        txtLongitude = new javax.swing.JTextField();
        btnRetornar = new javax.swing.JButton();
        btnConfirmar = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();
        scpDescricao = new javax.swing.JScrollPane();
        txaDescricao = new javax.swing.JTextArea();
        lblExclusao = new javax.swing.JLabel();
        scpCaracteristicas = new javax.swing.JScrollPane();
        lstCaracteristicas = new javax.swing.JList<>();
        ckbAgendamento = new javax.swing.JCheckBox();
        lblCoordenadas = new javax.swing.JLabel();
        lblDicaCarac = new javax.swing.JLabel();
        lblCaracteristicas = new javax.swing.JLabel();
        lblContato = new javax.swing.JLabel();
        lblLongitude = new javax.swing.JLabel();
        lblTFotos = new javax.swing.JLabel();
        lblDescricao = new javax.swing.JLabel();
        lblNome = new javax.swing.JLabel();
        lblLocalizacao = new javax.swing.JLabel();
        lblCNPJ = new javax.swing.JLabel();
        lblFotos = new javax.swing.JLabel();
        lblTitulo = new javax.swing.JLabel();
        lblFundo = new javax.swing.JLabel();
        barraMenu = new javax.swing.JMenuBar();
        mnMyCamping = new javax.swing.JMenu();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Configuracao do ponto");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        scpCadastroPonto.setPreferredSize(new java.awt.Dimension(900, 690));
        scpCadastroPonto.setViewportView(pnCadastroPonto);

        pnCadastroPonto.setBackground(new java.awt.Color(252, 247, 232));
        pnCadastroPonto.setMinimumSize(new java.awt.Dimension(900, 650));
        pnCadastroPonto.setPreferredSize(new java.awt.Dimension(900, 1290));
        pnCadastroPonto.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txtLocalizacao.setBackground(new java.awt.Color(252, 247, 232));
        txtLocalizacao.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtLocalizacao.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        txtLocalizacao.addActionListener(this::txtLocalizacaoActionPerformed);
        pnCadastroPonto.add(txtLocalizacao, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 90, 380, 50));

        txtNome.setBackground(new java.awt.Color(252, 247, 232));
        txtNome.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtNome.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        txtNome.addActionListener(this::txtNomeActionPerformed);
        pnCadastroPonto.add(txtNome, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 90, 380, 50));

        txtCNPJ.setBackground(new java.awt.Color(252, 247, 232));
        txtCNPJ.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtCNPJ.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        txtCNPJ.addActionListener(this::txtCNPJActionPerformed);
        pnCadastroPonto.add(txtCNPJ, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 190, 380, 50));

        txtContato.setBackground(new java.awt.Color(252, 247, 232));
        txtContato.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtContato.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        txtContato.addActionListener(this::txtContatoActionPerformed);
        pnCadastroPonto.add(txtContato, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 280, 380, 50));

        txtLatidude.setBackground(new java.awt.Color(252, 247, 232));
        txtLatidude.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtLatidude.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        txtLatidude.addActionListener(this::txtLatidudeActionPerformed);
        pnCadastroPonto.add(txtLatidude, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 190, 380, 50));

        txtLongitude.setBackground(new java.awt.Color(252, 247, 232));
        txtLongitude.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtLongitude.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        txtLongitude.addActionListener(this::txtLongitudeActionPerformed);
        pnCadastroPonto.add(txtLongitude, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 280, 380, 50));

        btnRetornar.setBackground(new java.awt.Color(252, 247, 232));
        btnRetornar.setText("Retornar");
        btnRetornar.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        btnRetornar.addActionListener(this::btnRetornarActionPerformed);
        pnCadastroPonto.add(btnRetornar, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 18, 90, 30));

        btnConfirmar.setBackground(new java.awt.Color(245, 122, 0));
        btnConfirmar.setText("Confirmar");
        btnConfirmar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        btnConfirmar.addActionListener(this::btnConfirmarActionPerformed);
        pnCadastroPonto.add(btnConfirmar, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 1010, 260, 60));

        btnExcluir.setBackground(new java.awt.Color(255, 51, 51));
        btnExcluir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/lixeira.png"))); // NOI18N
        btnExcluir.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        btnExcluir.setOpaque(true);
        pnCadastroPonto.add(btnExcluir, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 1070, 70, 70));

        scpDescricao.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));

        txaDescricao.setBackground(new java.awt.Color(252, 247, 232));
        txaDescricao.setColumns(20);
        txaDescricao.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txaDescricao.setLineWrap(true);
        txaDescricao.setRows(5);
        txaDescricao.setBorder(null);
        scpDescricao.setViewportView(txaDescricao);

        pnCadastroPonto.add(scpDescricao, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 370, 380, 330));

        lblExclusao.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblExclusao.setForeground(new java.awt.Color(255, 255, 255));
        lblExclusao.setText("Aperte neste botão para excluir seu ponto");
        pnCadastroPonto.add(lblExclusao, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 1090, 290, -1));

        scpCaracteristicas.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));

        lstCaracteristicas.setBackground(new java.awt.Color(252, 247, 232));
        lstCaracteristicas.setFont(new java.awt.Font("Segoe UI", 1, 21)); // NOI18N
        lstCaracteristicas.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Permite barracas", "Energia elétrica", "Churrasqueira", "Banheiros", "Estacionamento", "Permite animais", "Proximidade a rios/cachoeiras", "Alimentação", "Passeios/trilhas", "Possui Wifi", "Possui sinal de rede", "Pesca" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        scpCaracteristicas.setViewportView(lstCaracteristicas);

        pnCadastroPonto.add(scpCaracteristicas, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 370, 380, 330));

        ckbAgendamento.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        ckbAgendamento.setForeground(new java.awt.Color(255, 255, 255));
        ckbAgendamento.setText("O seu ponto vai ter agendamento?");
        ckbAgendamento.addActionListener(this::ckbAgendamentoActionPerformed);
        pnCadastroPonto.add(ckbAgendamento, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 810, 320, 40));

        lblCoordenadas.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblCoordenadas.setForeground(new java.awt.Color(255, 255, 255));
        lblCoordenadas.setText("Latitude:");
        pnCadastroPonto.add(lblCoordenadas, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 170, -1, -1));

        lblDicaCarac.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblDicaCarac.setForeground(new java.awt.Color(255, 255, 255));
        lblDicaCarac.setText("Dica: Segure Ctrl e aperte nas características para selecionar várias!");
        pnCadastroPonto.add(lblDicaCarac, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 710, 460, -1));

        lblCaracteristicas.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblCaracteristicas.setForeground(new java.awt.Color(255, 255, 255));
        lblCaracteristicas.setText("Características do seu ponto:");
        pnCadastroPonto.add(lblCaracteristicas, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 350, -1, -1));

        lblContato.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblContato.setForeground(new java.awt.Color(255, 255, 255));
        lblContato.setText("Contato:");
        pnCadastroPonto.add(lblContato, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 260, -1, -1));

        lblLongitude.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblLongitude.setForeground(new java.awt.Color(255, 255, 255));
        lblLongitude.setText("Longitude:");
        pnCadastroPonto.add(lblLongitude, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 260, -1, -1));

        lblTFotos.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblTFotos.setForeground(new java.awt.Color(255, 255, 255));
        lblTFotos.setText("Fotos:");
        pnCadastroPonto.add(lblTFotos, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 720, -1, -1));

        lblDescricao.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblDescricao.setForeground(new java.awt.Color(255, 255, 255));
        lblDescricao.setText("Descrição do seu ponto:");
        pnCadastroPonto.add(lblDescricao, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 350, -1, -1));

        lblNome.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblNome.setForeground(new java.awt.Color(255, 255, 255));
        lblNome.setText("Nome do local:");
        pnCadastroPonto.add(lblNome, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 70, -1, -1));

        lblLocalizacao.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblLocalizacao.setForeground(new java.awt.Color(255, 255, 255));
        lblLocalizacao.setText("Localização:");
        pnCadastroPonto.add(lblLocalizacao, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 70, -1, -1));

        lblCNPJ.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblCNPJ.setForeground(new java.awt.Color(255, 255, 255));
        lblCNPJ.setText("CNPJ:");
        pnCadastroPonto.add(lblCNPJ, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 170, -1, -1));

        lblFotos.setText("INSERÇÃO DAS FOTOS");
        lblFotos.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        pnCadastroPonto.add(lblFotos, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 750, 380, 270));

        lblTitulo.setBackground(new java.awt.Color(245, 122, 0));
        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("CONFIGURAÇÃO DO PONTO");
        lblTitulo.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lblTitulo.setOpaque(true);
        pnCadastroPonto.add(lblTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(45, 12, 810, 40));

        lblFundo.setBackground(new java.awt.Color(46, 108, 57));
        lblFundo.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lblFundo.setOpaque(true);
        pnCadastroPonto.add(lblFundo, new org.netbeans.lib.awtextra.AbsoluteConstraints(45, 12, 810, 1150));

        scpCadastroPonto.setViewportView(pnCadastroPonto);

        getContentPane().add(scpCadastroPonto, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 900, 690));

        barraMenu.setBackground(new java.awt.Color(46, 108, 57));
        barraMenu.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        barraMenu.setMargin(new java.awt.Insets(0, 250, 0, 0));
        barraMenu.setOpaque(true);
        barraMenu.setPreferredSize(new java.awt.Dimension(578, 47));

        mnMyCamping.setBackground(new java.awt.Color(46, 108, 57));
        mnMyCamping.setForeground(new java.awt.Color(245, 122, 0));
        mnMyCamping.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/logolaranjamenu.jpeg"))); // NOI18N
        mnMyCamping.setText("MyCamping");
        mnMyCamping.setFocusable(false);
        mnMyCamping.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        mnMyCamping.setMargin(new java.awt.Insets(3, 6, 3, 1000));
        mnMyCamping.setMinimumSize(new java.awt.Dimension(25, 27));
        mnMyCamping.setOpaque(true);
        mnMyCamping.setRequestFocusEnabled(false);
        mnMyCamping.setRolloverEnabled(false);
        barraMenu.add(mnMyCamping);

        setJMenuBar(barraMenu);

        setSize(new java.awt.Dimension(916, 704));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void txtLocalizacaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtLocalizacaoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtLocalizacaoActionPerformed

    private void txtNomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNomeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNomeActionPerformed

    private void btnRetornarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRetornarActionPerformed
        // TODO add your handling code here:
        this.dispose();
    }//GEN-LAST:event_btnRetornarActionPerformed

    private void txtCNPJActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCNPJActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCNPJActionPerformed

    private void txtContatoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtContatoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtContatoActionPerformed

    private void ckbAgendamentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ckbAgendamentoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ckbAgendamentoActionPerformed

    private void btnConfirmarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmarActionPerformed
        // TODO add your handling code here:
        fazAlteracao();
    }//GEN-LAST:event_btnConfirmarActionPerformed

    private void txtLatidudeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtLatidudeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtLatidudeActionPerformed

    private void txtLongitudeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtLongitudeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtLongitudeActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new TelaConfiguracaoPonto().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuBar barraMenu;
    private javax.swing.JButton btnConfirmar;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnRetornar;
    private javax.swing.JCheckBox ckbAgendamento;
    private javax.swing.JLabel lblCNPJ;
    private javax.swing.JLabel lblCaracteristicas;
    private javax.swing.JLabel lblContato;
    private javax.swing.JLabel lblCoordenadas;
    private javax.swing.JLabel lblDescricao;
    private javax.swing.JLabel lblDicaCarac;
    private javax.swing.JLabel lblExclusao;
    private javax.swing.JLabel lblFotos;
    private javax.swing.JLabel lblFundo;
    private javax.swing.JLabel lblLocalizacao;
    private javax.swing.JLabel lblLongitude;
    private javax.swing.JLabel lblNome;
    private javax.swing.JLabel lblTFotos;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JList<String> lstCaracteristicas;
    private javax.swing.JMenu mnMyCamping;
    private javax.swing.JPanel pnCadastroPonto;
    private javax.swing.JScrollPane scpCadastroPonto;
    private javax.swing.JScrollPane scpCaracteristicas;
    private javax.swing.JScrollPane scpDescricao;
    private javax.swing.JTextArea txaDescricao;
    private javax.swing.JTextField txtCNPJ;
    private javax.swing.JTextField txtContato;
    private javax.swing.JTextField txtLatidude;
    private javax.swing.JTextField txtLocalizacao;
    private javax.swing.JTextField txtLongitude;
    private javax.swing.JTextField txtNome;
    // End of variables declaration//GEN-END:variables
}
