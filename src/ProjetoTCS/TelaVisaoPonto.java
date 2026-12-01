/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ProjetoTCS;

import AcessoDados.AcessoDados;
import java.sql.*;
import javax.swing.JOptionPane;
import AcessoDados.SessaoUsuario;
import javax.swing.ImageIcon;

public class TelaVisaoPonto extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TelaVisaoPonto.class.getName());
    private final java.util.List<byte[]> fotos = new java.util.ArrayList<>();
    private int fotoAtual = 0;
    
    Connection conexao = null; //variável da conexão
    PreparedStatement pst = null; //variável que pega os comandos e executa
    ResultSet rs = null; //variável que pega o resultado do comando
    
    public void carregaFotos(int cdPonto) {
        fotos.clear();
        String sql = "SELECT blFotos FROM dbaustra.t_fotos WHERE t_pontos_cdPontoPK = ? ORDER BY cdFotosPK";
        try {
            pst = conexao.prepareStatement(sql);
            pst.setInt(1, cdPonto);
            rs = pst.executeQuery();
            while (rs.next()) {
                fotos.add(rs.getBytes("blFotos"));
            }
            //ATENÇÃO:QUALQUER ERRO NAS IMAGENS OLHE AQUI PRIMEIRO!!!
            }catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar fotos: " + e);
            }
        fotoAtual = 0;
        mostraMiniaturas();
        mostraFoto();
    }

    public ImageIcon bytesParaIcone(byte[] dados, int w, int h) {
        try {
            java.awt.image.BufferedImage img = javax.imageio.ImageIO.read(new java.io.ByteArrayInputStream(dados));
            double f = Math.min((double) w / img.getWidth(), (double) h / img.getHeight());
            return new ImageIcon(img.getScaledInstance((int) (img.getWidth() * f),
                    (int) (img.getHeight() * f), java.awt.Image.SCALE_SMOOTH));
        } catch (Exception e) {
            return null;
        }
    }

    private void mostraFoto() {
        if (fotos.isEmpty()) {
            lblImg1.setIcon(null);
            lblImg1.setText("Sem fotos");
            return;
        }
        lblImg1.setText("");
        lblImg1.setIcon(bytesParaIcone(fotos.get(fotoAtual), 496, 266)); // tamanho da lblImg1 (500x270)
    }
    
    private void mostraMiniaturas() {
    javax.swing.JLabel[] minis = {lblImg2, lblImg3, lblImg4};
    for (int i = 0; i < minis.length; i++) {
        if (i < fotos.size()) {
            minis[i].setIcon(bytesParaIcone(fotos.get(i), 156, 116)); // label é 160x120, descontando a borda
            minis[i].setText("");
            minis[i].setVisible(true);
            minis[i].setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        } else {
            minis[i].setIcon(null);   // remove a imagem de exemplo do initComponents
            minis[i].setVisible(false); // sem foto nessa posição, esconde a miniatura
        }
    }
}
    private void selecionaFoto(int indice) {
    if (indice < fotos.size()) {
        fotoAtual = indice;
        mostraFoto();
    }
}
    
    public TelaVisaoPonto() {
        initComponents();
        conexao = AcessoDados.conector();
        spVisaoPonto.getVerticalScrollBar().setUnitIncrement(16);
        lblThumbPonto.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        lblImg.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0,0,0), 2));
        lblImg1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0,0,0), 2));
        txaCaracteristicas.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0,0,0), 2));
        txaDescricao.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0,0,0), 2));
        String txtContato = lblContato.toString();
        if (txtContato.isEmpty()){
            lblContato.isVisible(false);
        }
        mnPerfil.setText(SessaoUsuario.strUsuarioLogado);
        lblImg2.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mouseClicked(java.awt.event.MouseEvent e) { selecionaFoto(0); }
        });
        lblImg3.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mouseClicked(java.awt.event.MouseEvent e) { selecionaFoto(1); }
        });
        lblImg4.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mouseClicked(java.awt.event.MouseEvent e) { selecionaFoto(2); }
        });
    }

    public void carregaPonto(int cdPonto) {
        String sql = "SELECT dsNome, dsEndereco, dsCaracteristicas, dsDescricao, dbNota, nmContato, dbLatitude, dbLongitude, bnAgendamento FROM dbaustra.t_pontos WHERE cdPontoPK = ?"; //COLOCAR O RESTANTE DAS COISAS DEPOIS
        try {
            pst = conexao.prepareStatement(sql);
            pst.setInt(1, cdPonto);
            rs = pst.executeQuery();
            if (rs.next()) {
                    //coloca o nome
                    lblThumbPonto.setText(rs.getString("dsNome"));
                    lblEndereco.setText(rs.getString("dsEndereco"));
                    lblNota.setText(String.valueOf(rs.getDouble("dbNota")));
                    txaDescricao.setText(rs.getString("dsDescricao"));
                    lblContato.setText(rs.getString("nmContato"));
                    lblLatitude.setText("Latitude: " + rs.getDouble("dbLatitude"));
                    lblLongitude.setText("Longitude: " + rs.getDouble("dbLongitude"));
                    //define se pode agendar
                    boolean boolAgendamento = rs.getBoolean("bnAgendamento");
                    btnAgendar.setEnabled(boolAgendamento);
                    //define as fotos se não possuir
                    if (!fotos.isEmpty()) {
                        lblImg.setIcon(bytesParaIcone(fotos.get(0), 590, 360));
                    }
                    //define as caracteristicas
                    String[] itens = rs.getString("dsCaracteristicas").split(";");
                    StringBuilder sb = new StringBuilder();
                    for (String item : itens) {
                        sb.append("• ").append(item).append("\n");
                    }
                    txaCaracteristicas.setText(sb.toString());
                }else {
                JOptionPane.showMessageDialog(this, "Ponto não existe!");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar o ponto: " + e);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        spVisaoPonto = new javax.swing.JScrollPane();
        pnVisaoPonto = new javax.swing.JPanel();
        lblThumbPonto = new javax.swing.JLabel();
        btnImgProximo = new javax.swing.JButton();
        btnImgAnterior = new javax.swing.JButton();
        lblImg = new javax.swing.JLabel();
        lblImg1 = new javax.swing.JLabel();
        lblImg2 = new javax.swing.JLabel();
        lblImg3 = new javax.swing.JLabel();
        lblImg4 = new javax.swing.JLabel();
        lblContato = new javax.swing.JLabel();
        lblNota = new javax.swing.JLabel();
        btnAgendar = new javax.swing.JButton();
        lblCaracteristicas = new javax.swing.JLabel();
        scpCaracteristicas = new javax.swing.JScrollPane();
        txaCaracteristicas = new javax.swing.JTextArea();
        lblEndereco = new javax.swing.JLabel();
        lblDescricao = new javax.swing.JLabel();
        scpDescricao = new javax.swing.JScrollPane();
        txaDescricao = new javax.swing.JTextArea();
        lblLocalizacao = new javax.swing.JLabel();
        lblLongitude = new javax.swing.JLabel();
        lblLatitude = new javax.swing.JLabel();
        lblDicaLocal = new javax.swing.JLabel();
        btnRetornar = new javax.swing.JButton();
        barraMenu = new javax.swing.JMenuBar();
        mnMyCamping = new javax.swing.JMenu();
        mnHome = new javax.swing.JMenu();
        mnPontos = new javax.swing.JMenu();
        mnMarketplace = new javax.swing.JMenu();
        jMenuItem1 = new javax.swing.JMenuItem();
        mnDicas = new javax.swing.JMenu();
        jMenuItem2 = new javax.swing.JMenuItem();
        mnSobre = new javax.swing.JMenu();
        mnPerfil = new javax.swing.JMenu();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Consulta do ponto");
        setMinimumSize(new java.awt.Dimension(1020, 900));
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        spVisaoPonto.setPreferredSize(new java.awt.Dimension(810, 1832));
        spVisaoPonto.setViewportView(pnVisaoPonto);

        pnVisaoPonto.setBackground(new java.awt.Color(252, 247, 232));
        pnVisaoPonto.setMinimumSize(new java.awt.Dimension(900, 1830));
        pnVisaoPonto.setPreferredSize(new java.awt.Dimension(900, 1830));
        pnVisaoPonto.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblThumbPonto.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblThumbPonto.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblThumbPonto.setText("Nome do ponto");
        lblThumbPonto.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        lblThumbPonto.setOpaque(true);
        pnVisaoPonto.add(lblThumbPonto, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 50, 330, 360));

        btnImgProximo.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        btnImgProximo.setText(">");
        btnImgProximo.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        btnImgProximo.setContentAreaFilled(false);
        btnImgProximo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnImgProximo.setMargin(null);
        btnImgProximo.setOpaque(true);
        btnImgProximo.addActionListener(this::btnImgProximoActionPerformed);
        pnVisaoPonto.add(btnImgProximo, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 570, 60, 64));

        btnImgAnterior.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        btnImgAnterior.setText("<");
        btnImgAnterior.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        btnImgAnterior.setContentAreaFilled(false);
        btnImgAnterior.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnImgAnterior.setMargin(null);
        btnImgAnterior.setOpaque(true);
        btnImgAnterior.addActionListener(this::btnImgAnteriorActionPerformed);
        pnVisaoPonto.add(btnImgAnterior, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 570, 60, 64));

        lblImg.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblImg.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/araucarias (1).jpg"))); // NOI18N
        lblImg.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        lblImg.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        pnVisaoPonto.add(lblImg, new org.netbeans.lib.awtextra.AbsoluteConstraints(376, 50, 590, 360));

        lblImg1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblImg1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/windows-xp-g.png"))); // NOI18N
        lblImg1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        pnVisaoPonto.add(lblImg1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 470, 500, 270));

        lblImg2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/windows-xpcorrigido.png"))); // NOI18N
        lblImg2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        pnVisaoPonto.add(lblImg2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 750, 160, 120));

        lblImg3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/windows-xp.png"))); // NOI18N
        lblImg3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        pnVisaoPonto.add(lblImg3, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 750, 160, 120));

        lblImg4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/windows-xpcorrigido.png"))); // NOI18N
        lblImg4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        pnVisaoPonto.add(lblImg4, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 750, 160, 120));

        lblContato.setFont(new java.awt.Font("Segoe UI", 0, 32)); // NOI18N
        lblContato.setText("(xx)xxxxxxxxx");
        pnVisaoPonto.add(lblContato, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 570, -1, -1));

        lblNota.setFont(new java.awt.Font("Segoe UI", 0, 32)); // NOI18N
        lblNota.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/estrela.png"))); // NOI18N
        lblNota.setText("0.0");
        lblNota.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
        pnVisaoPonto.add(lblNota, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 520, -1, -1));

        btnAgendar.setBackground(new java.awt.Color(46, 108, 57));
        btnAgendar.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        btnAgendar.setForeground(new java.awt.Color(255, 255, 255));
        btnAgendar.setText("Agende agora");
        btnAgendar.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        btnAgendar.setOpaque(true);
        btnAgendar.addActionListener(this::btnAgendarActionPerformed);
        pnVisaoPonto.add(btnAgendar, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 710, 270, 110));

        lblCaracteristicas.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblCaracteristicas.setText("Características:");
        pnVisaoPonto.add(lblCaracteristicas, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 920, -1, -1));

        txaCaracteristicas.setEditable(false);
        txaCaracteristicas.setBackground(new java.awt.Color(240, 228, 202));
        txaCaracteristicas.setColumns(20);
        txaCaracteristicas.setRows(5);
        txaCaracteristicas.setAutoscrolls(false);
        txaCaracteristicas.setBorder(null);
        txaCaracteristicas.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        txaCaracteristicas.setFocusable(false);
        scpCaracteristicas.setViewportView(txaCaracteristicas);

        pnVisaoPonto.add(scpCaracteristicas, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 950, 460, 450));

        lblEndereco.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        lblEndereco.setText("Cidade, UF");
        pnVisaoPonto.add(lblEndereco, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 470, -1, -1));

        lblDescricao.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblDescricao.setText("Descrição:");
        pnVisaoPonto.add(lblDescricao, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 920, -1, -1));

        txaDescricao.setEditable(false);
        txaDescricao.setBackground(new java.awt.Color(240, 228, 202));
        txaDescricao.setColumns(20);
        txaDescricao.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txaDescricao.setLineWrap(true);
        txaDescricao.setRows(5);
        txaDescricao.setBorder(null);
        scpDescricao.setViewportView(txaDescricao);

        pnVisaoPonto.add(scpDescricao, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 950, 460, 450));

        lblLocalizacao.setFont(new java.awt.Font("Segoe UI", 1, 32)); // NOI18N
        lblLocalizacao.setText("Localização");
        pnVisaoPonto.add(lblLocalizacao, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 1440, -1, -1));

        lblLongitude.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblLongitude.setText("Longitude:");
        pnVisaoPonto.add(lblLongitude, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 1550, 870, 50));

        lblLatitude.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblLatitude.setText("Latitude:");
        pnVisaoPonto.add(lblLatitude, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 1490, 870, 50));

        lblDicaLocal.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblDicaLocal.setText("Dica: Para conseguir a localização exata do ponto, insira essas informações no Google Maps!");
        pnVisaoPonto.add(lblDicaLocal, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 1620, -1, -1));

        btnRetornar.setBackground(new java.awt.Color(245, 122, 0));
        btnRetornar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnRetornar.setForeground(new java.awt.Color(255, 255, 255));
        btnRetornar.setText("Retornar");
        btnRetornar.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        btnRetornar.addActionListener(this::btnRetornarActionPerformed);
        pnVisaoPonto.add(btnRetornar, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 10, 90, 30));

        spVisaoPonto.setViewportView(pnVisaoPonto);

        getContentPane().add(spVisaoPonto, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1020, 900));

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
        mnMyCamping.setMargin(new java.awt.Insets(3, 6, 3, 200));
        mnMyCamping.setMinimumSize(new java.awt.Dimension(25, 27));
        mnMyCamping.setOpaque(true);
        mnMyCamping.setRequestFocusEnabled(false);
        mnMyCamping.setRolloverEnabled(false);
        barraMenu.add(mnMyCamping);

        mnHome.setBackground(new java.awt.Color(46, 108, 57));
        mnHome.setForeground(new java.awt.Color(255, 255, 255));
        mnHome.setText("Home");
        mnHome.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        mnHome.setOpaque(true);
        mnHome.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                mnHomeMouseClicked(evt);
            }
        });
        barraMenu.add(mnHome);

        mnPontos.setBackground(new java.awt.Color(46, 108, 57));
        mnPontos.setForeground(new java.awt.Color(245, 122, 0));
        mnPontos.setText("Pontos");
        mnPontos.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        mnPontos.setHideActionText(true);
        mnPontos.setOpaque(true);
        barraMenu.add(mnPontos);

        mnMarketplace.setBackground(new java.awt.Color(46, 108, 57));
        mnMarketplace.setForeground(new java.awt.Color(255, 255, 255));
        mnMarketplace.setText("Marketplace");
        mnMarketplace.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        mnMarketplace.setOpaque(true);

        jMenuItem1.setText("Em Breve!");
        jMenuItem1.addActionListener(this::jMenuItem1ActionPerformed);
        mnMarketplace.add(jMenuItem1);

        barraMenu.add(mnMarketplace);

        mnDicas.setBackground(new java.awt.Color(46, 108, 57));
        mnDicas.setForeground(new java.awt.Color(255, 255, 255));
        mnDicas.setText("Dicas");
        mnDicas.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        mnDicas.setOpaque(true);

        jMenuItem2.setText("Em Breve!");
        jMenuItem2.addActionListener(this::jMenuItem2ActionPerformed);
        mnDicas.add(jMenuItem2);

        barraMenu.add(mnDicas);

        mnSobre.setBackground(new java.awt.Color(46, 108, 57));
        mnSobre.setForeground(new java.awt.Color(255, 255, 255));
        mnSobre.setText("Sobre");
        mnSobre.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        mnSobre.setOpaque(true);
        barraMenu.add(mnSobre);

        mnPerfil.setBackground(new java.awt.Color(46, 108, 57));
        mnPerfil.setForeground(new java.awt.Color(255, 255, 255));
        mnPerfil.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/usuário.png"))); // NOI18N
        mnPerfil.setToolTipText("");
        mnPerfil.setMargin(new java.awt.Insets(3, 280, 3, 20));
        mnPerfil.setOpaque(true);
        barraMenu.add(mnPerfil);

        setJMenuBar(barraMenu);

        setSize(new java.awt.Dimension(1034, 866));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void mnHomeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_mnHomeMouseClicked
        // TODO add your handling code here:
        TelaHome tlhome = new TelaHome();
        tlhome.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_mnHomeMouseClicked

    private void jMenuItem1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jMenuItem1ActionPerformed

    private void jMenuItem2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jMenuItem2ActionPerformed

    private void btnImgAnteriorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnImgAnteriorActionPerformed
        // TODO add your handling code here:
        if (fotos.isEmpty()) return;
        fotoAtual = (fotoAtual - 1 + fotos.size()) % fotos.size();
        mostraFoto();
    }//GEN-LAST:event_btnImgAnteriorActionPerformed

    private void btnImgProximoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnImgProximoActionPerformed
        // TODO add your handling code here:
        if (fotos.isEmpty()) return;
        fotoAtual = (fotoAtual + 1) % fotos.size();
        mostraFoto();
    }//GEN-LAST:event_btnImgProximoActionPerformed

    private void btnAgendarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgendarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnAgendarActionPerformed

    private void btnRetornarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRetornarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnRetornarActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new TelaVisaoPonto().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuBar barraMenu;
    private javax.swing.JButton btnAgendar;
    private javax.swing.JButton btnImgAnterior;
    private javax.swing.JButton btnImgProximo;
    private javax.swing.JButton btnRetornar;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JMenuItem jMenuItem2;
    private javax.swing.JLabel lblCaracteristicas;
    private javax.swing.JLabel lblContato;
    private javax.swing.JLabel lblDescricao;
    private javax.swing.JLabel lblDicaLocal;
    private javax.swing.JLabel lblEndereco;
    private javax.swing.JLabel lblImg;
    private javax.swing.JLabel lblImg1;
    private javax.swing.JLabel lblImg2;
    private javax.swing.JLabel lblImg3;
    private javax.swing.JLabel lblImg4;
    private javax.swing.JLabel lblLatitude;
    private javax.swing.JLabel lblLocalizacao;
    private javax.swing.JLabel lblLongitude;
    private javax.swing.JLabel lblNota;
    private javax.swing.JLabel lblThumbPonto;
    private javax.swing.JMenu mnDicas;
    private javax.swing.JMenu mnHome;
    private javax.swing.JMenu mnMarketplace;
    private javax.swing.JMenu mnMyCamping;
    public static javax.swing.JMenu mnPerfil;
    private javax.swing.JMenu mnPontos;
    private javax.swing.JMenu mnSobre;
    private javax.swing.JPanel pnVisaoPonto;
    private javax.swing.JScrollPane scpCaracteristicas;
    private javax.swing.JScrollPane scpDescricao;
    private javax.swing.JScrollPane spVisaoPonto;
    private javax.swing.JTextArea txaCaracteristicas;
    private javax.swing.JTextArea txaDescricao;
    // End of variables declaration//GEN-END:variables
}
