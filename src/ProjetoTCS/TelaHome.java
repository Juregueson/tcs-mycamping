/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ProjetoTCS;

import AcessoDados.*;
import AcessoDados.SessaoUsuario;
import java.awt.Color;
import javax.swing.JOptionPane;
import java.sql.*;

public class TelaHome extends javax.swing.JFrame {

    public static int buscaPontoDoUsuario() {
        if (!SessaoUsuario.estaLogado()) return 0;

        String sql = "SELECT cdPontoPK FROM dbaustra.t_pontos "
                   + "WHERE t_usuarios_cdUsuarioPK = ? LIMIT 1";
        try (Connection con = AcessoDados.conector();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, SessaoUsuario.cdUsuarioLogado);
            try (ResultSet rs = pst.executeQuery()) {
                return rs.next() ? rs.getInt("cdPontoPK") : 0;
            }
        } catch (Exception e) {
            System.out.println("Erro ao buscar ponto do usuário: " + e);
            return 0;
        }
    }

    // habilita ou desabilita o item de menu
    public static void atualizaMenuConfig() {
        mniConfigPonto.setEnabled(buscaPontoDoUsuario() > 0);
    }
    
    public TelaHome() {
        initComponents();
        btnHomeCadastro.setEnabled(false);
        atualizaMenuConfig();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnPainelHome = new javax.swing.JPanel();
        lblPainelHome = new javax.swing.JLabel();
        lblThumbHome = new javax.swing.JLabel();
        lblBemVindo = new javax.swing.JLabel();
        lblQuestao = new javax.swing.JLabel();
        lblMyCamping = new javax.swing.JLabel();
        btnHomeConsulta = new javax.swing.JButton();
        btnHomeCadastro = new javax.swing.JButton();
        barraMenu = new javax.swing.JMenuBar();
        mnMyCamping = new javax.swing.JMenu();
        mnHome = new javax.swing.JMenu();
        mnPontos = new javax.swing.JMenu();
        mnMarketplace = new javax.swing.JMenu();
        mnBreve = new javax.swing.JMenuItem();
        mnDicas = new javax.swing.JMenu();
        mnBreveDicas = new javax.swing.JMenuItem();
        mnSobre = new javax.swing.JMenu();
        mnPerfil = new javax.swing.JMenu();
        mniLogin = new javax.swing.JMenuItem();
        mniConfigPonto = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Home");
        setBackground(new java.awt.Color(240, 189, 0));
        setBounds(new java.awt.Rectangle(0, 0, 0, 0));
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        setForeground(java.awt.Color.white);
        setResizable(false);

        pnPainelHome.setBackground(new java.awt.Color(252, 247, 232));
        pnPainelHome.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblPainelHome.setBackground(new java.awt.Color(46, 108, 57));
        lblPainelHome.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        lblPainelHome.setForeground(new java.awt.Color(255, 255, 255));
        lblPainelHome.setText("          Home");
        lblPainelHome.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        lblPainelHome.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        lblPainelHome.setOpaque(true);
        pnPainelHome.add(lblPainelHome, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 50, 300, 260));

        lblThumbHome.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/floresta.jpg"))); // NOI18N
        lblThumbHome.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        pnPainelHome.add(lblThumbHome, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 50, 640, 260));

        lblBemVindo.setFont(new java.awt.Font("Tahoma", 0, 48)); // NOI18N
        lblBemVindo.setText("Bem vindo ao");
        pnPainelHome.add(lblBemVindo, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 320, 292, -1));

        lblQuestao.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        lblQuestao.setText("O que deseja fazer?");
        pnPainelHome.add(lblQuestao, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 390, -1, -1));

        lblMyCamping.setFont(new java.awt.Font("Tahoma", 1, 48)); // NOI18N
        lblMyCamping.setForeground(new java.awt.Color(245, 122, 0));
        lblMyCamping.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/logolaranjalblhome.jpeg"))); // NOI18N
        lblMyCamping.setText("MyCamping!");
        pnPainelHome.add(lblMyCamping, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 320, -1, -1));

        btnHomeConsulta.setBackground(new java.awt.Color(252, 247, 232));
        btnHomeConsulta.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        btnHomeConsulta.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/lupa.png"))); // NOI18N
        btnHomeConsulta.setText("Consultar ponto");
        btnHomeConsulta.setAlignmentX(200.0F);
        btnHomeConsulta.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnHomeConsulta.setIconTextGap(0);
        btnHomeConsulta.setOpaque(true);
        btnHomeConsulta.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnHomeConsulta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHomeConsultaActionPerformed(evt);
            }
        });
        pnPainelHome.add(btnHomeConsulta, new org.netbeans.lib.awtextra.AbsoluteConstraints(165, 488, 210, 233));

        btnHomeCadastro.setBackground(new java.awt.Color(252, 247, 232));
        btnHomeCadastro.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        btnHomeCadastro.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/cadernocomlapis.png"))); // NOI18N
        btnHomeCadastro.setText("Cadastrar ponto");
        btnHomeCadastro.setAlignmentX(200.0F);
        btnHomeCadastro.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnHomeCadastro.setIconTextGap(0);
        btnHomeCadastro.setOpaque(true);
        btnHomeCadastro.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnHomeCadastro.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnHomeCadastroMouseClicked(evt);
            }
        });
        btnHomeCadastro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHomeCadastroActionPerformed(evt);
            }
        });
        pnPainelHome.add(btnHomeCadastro, new org.netbeans.lib.awtextra.AbsoluteConstraints(655, 488, 210, 233));

        getContentPane().add(pnPainelHome, java.awt.BorderLayout.CENTER);

        barraMenu.setBackground(new java.awt.Color(46, 108, 57));
        barraMenu.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        barraMenu.setMargin(new java.awt.Insets(0, 250, 0, 0));
        barraMenu.setOpaque(true);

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
        mnHome.setForeground(new java.awt.Color(245, 122, 0));
        mnHome.setText("Home");
        mnHome.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        mnHome.setMargin(new java.awt.Insets(3, 118, 3, 6));
        mnHome.setOpaque(true);
        barraMenu.add(mnHome);

        mnPontos.setBackground(new java.awt.Color(46, 108, 57));
        mnPontos.setForeground(new java.awt.Color(255, 255, 255));
        mnPontos.setText("Pontos");
        mnPontos.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        mnPontos.setOpaque(true);
        mnPontos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                mnPontosMouseClicked(evt);
            }
        });
        mnPontos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnPontosActionPerformed(evt);
            }
        });
        barraMenu.add(mnPontos);

        mnMarketplace.setBackground(new java.awt.Color(46, 108, 57));
        mnMarketplace.setForeground(new java.awt.Color(255, 255, 255));
        mnMarketplace.setText("Marketplace");
        mnMarketplace.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        mnMarketplace.setOpaque(true);

        mnBreve.setText("Em Breve!");
        mnBreve.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnBreveActionPerformed(evt);
            }
        });
        mnMarketplace.add(mnBreve);

        barraMenu.add(mnMarketplace);

        mnDicas.setBackground(new java.awt.Color(46, 108, 57));
        mnDicas.setForeground(new java.awt.Color(255, 255, 255));
        mnDicas.setText("Dicas");
        mnDicas.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        mnDicas.setOpaque(true);

        mnBreveDicas.setText("Em Breve!");
        mnBreveDicas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnBreveDicasActionPerformed(evt);
            }
        });
        mnDicas.add(mnBreveDicas);

        barraMenu.add(mnDicas);

        mnSobre.setBackground(new java.awt.Color(46, 108, 57));
        mnSobre.setForeground(new java.awt.Color(255, 255, 255));
        mnSobre.setText("Sobre");
        mnSobre.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        mnSobre.setHideActionText(true);
        mnSobre.setOpaque(true);
        barraMenu.add(mnSobre);

        mnPerfil.setBackground(new java.awt.Color(46, 108, 57));
        mnPerfil.setForeground(new java.awt.Color(255, 255, 255));
        mnPerfil.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/usuário.png"))); // NOI18N
        mnPerfil.setToolTipText("");
        mnPerfil.setMargin(new java.awt.Insets(3, 280, 3, 6));
        mnPerfil.setOpaque(true);
        mnPerfil.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                mnPerfilMouseClicked(evt);
            }
        });
        mnPerfil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnPerfilActionPerformed(evt);
            }
        });

        mniLogin.setText("Login");
        mniLogin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniLoginActionPerformed(evt);
            }
        });
        mnPerfil.add(mniLogin);

        mniConfigPonto.setText("Configuração do ponto");
        mniConfigPonto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniConfigPontoActionPerformed(evt);
            }
        });
        mnPerfil.add(mniConfigPonto);

        barraMenu.add(mnPerfil);

        setJMenuBar(barraMenu);

        setSize(new java.awt.Dimension(1040, 865));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnHomeConsultaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHomeConsultaActionPerformed
        // TODO add your handling code here:
        TelaPontos tlpontos = new TelaPontos();
        tlpontos.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnHomeConsultaActionPerformed

    private void btnHomeCadastroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHomeCadastroActionPerformed
        // TODO add your handling code here:
        TelaCadastroPonto tlcadponto = new TelaCadastroPonto();
        tlcadponto.setVisible(true);
    }//GEN-LAST:event_btnHomeCadastroActionPerformed

    private void mnBreveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnBreveActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_mnBreveActionPerformed

    private void mnBreveDicasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnBreveDicasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_mnBreveDicasActionPerformed

    private void mnPontosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnPontosActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_mnPontosActionPerformed

    private void mnPontosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_mnPontosMouseClicked
        // TODO add your handling code here:
        TelaPontos tlpontos = new TelaPontos();
        tlpontos.setVisible(true);
    }//GEN-LAST:event_mnPontosMouseClicked

    private void mnPerfilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnPerfilActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_mnPerfilActionPerformed

    private void mnPerfilMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_mnPerfilMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_mnPerfilMouseClicked

    private void btnHomeCadastroMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnHomeCadastroMouseClicked
        // TODO add your handling code here:
        if (!btnHomeCadastro.isEnabled()){
            JOptionPane.showMessageDialog(this, "Faça login primeiro para poder cadastrar!");
        }
    }//GEN-LAST:event_btnHomeCadastroMouseClicked

    private void mniConfigPontoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniConfigPontoActionPerformed
        // TODO add your handling code here:
        int cdPonto = buscaPontoDoUsuario();
        if (cdPonto == 0) {
            JOptionPane.showMessageDialog(this, "Você ainda não possui um ponto cadastrado!");
            return;
        }
        TelaConfiguracaoPonto tlConfigPonto = new TelaConfiguracaoPonto();
        tlConfigPonto.carregaPonto(cdPonto);
        tlConfigPonto.setVisible(true);
    }//GEN-LAST:event_mniConfigPontoActionPerformed

    private void mniLoginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniLoginActionPerformed
        // TODO add your handling code here:
        TelaLoginPerfil tlLoginPerfil = new TelaLoginPerfil();
        tlLoginPerfil.setVisible(true);
    }//GEN-LAST:event_mniLoginActionPerformed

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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(TelaHome.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(TelaHome.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(TelaHome.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(TelaHome.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new TelaHome().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuBar barraMenu;
    public static javax.swing.JButton btnHomeCadastro;
    private javax.swing.JButton btnHomeConsulta;
    private javax.swing.JLabel lblBemVindo;
    private javax.swing.JLabel lblMyCamping;
    private javax.swing.JLabel lblPainelHome;
    private javax.swing.JLabel lblQuestao;
    private javax.swing.JLabel lblThumbHome;
    private javax.swing.JMenuItem mnBreve;
    private javax.swing.JMenuItem mnBreveDicas;
    private javax.swing.JMenu mnDicas;
    private javax.swing.JMenu mnHome;
    private javax.swing.JMenu mnMarketplace;
    private javax.swing.JMenu mnMyCamping;
    public static javax.swing.JMenu mnPerfil;
    private javax.swing.JMenu mnPontos;
    private javax.swing.JMenu mnSobre;
    public static javax.swing.JMenuItem mniConfigPonto;
    private javax.swing.JMenuItem mniLogin;
    private javax.swing.JPanel pnPainelHome;
    // End of variables declaration//GEN-END:variables
}