/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ProjetoTCS;

import AcessoDados.AcessoDados;
import AcessoDados.SessaoUsuario;
import java.sql.*;
import javax.swing.JLabel;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.SwingConstants; 

public class TelaPontos extends javax.swing.JFrame {
    
    private final int[] cdPontos = new int[9];
    
    private ImageIcon bytesParaIcone(byte[] dados, int largura, int altura) {
        try {
            BufferedImage img = ImageIO.read(new ByteArrayInputStream(dados));
            if (img == null) return null;
            double f = Math.min((double) largura / img.getWidth(), (double) altura / img.getHeight());
            return new ImageIcon(img.getScaledInstance((int) (img.getWidth() * f),
                    (int) (img.getHeight() * f), java.awt.Image.SCALE_SMOOTH));
        } catch (Exception e) {
            return null;
        }
    }
    
    public void fazAbrirPonto(int numeroPonto){
        int cdPonto = cdPontos[numeroPonto - 1];
        if (cdPonto == 0) return;   // não tem ponto nessa posição

        TelaVisaoPonto tlVisaoPonto = new TelaVisaoPonto();
        tlVisaoPonto.carregaFotos(cdPonto); 
        tlVisaoPonto.carregaPonto(cdPonto);
        tlVisaoPonto.setVisible(true);
    }
    
    private void carregarPontos() {
        JLabel[] imgs   = {lblImgPonto1, lblImgPonto2, lblImgPonto3, lblImgPonto4, lblImgPonto5,
                           lblImgPonto6, lblImgPonto7, lblImgPonto8, lblImgPonto9};
        JLabel[] nomes  = {lblNomePonto1, lblNomePonto2, lblNomePonto3, lblNomePonto4, lblNomePonto5,
                           lblNomePonto6, lblNomePonto7, lblNomePonto8, lblNomePonto9};
        JLabel[] caracs = {lblDescPonto1, lblDescPonto2, lblDescPonto3, lblDescPonto4, lblDescPonto5,
                           lblDescPonto6, lblDescPonto7, lblDescPonto8, lblDescPonto9};
        JLabel[] locais = {lblLocalPonto1, lblLocalPonto2, lblLocalPonto3, lblLocalPonto4, lblLocalPonto5,
                           lblLocalPonto6, lblLocalPonto7, lblLocalPonto8, lblLocalPonto9};

        // começa com tudo escondido e sem código
        for (int i = 0; i < 9; i++) {
            cdPontos[i] = 0;
            imgs[i].setVisible(false);
            nomes[i].setVisible(false);
            caracs[i].setVisible(false);
            locais[i].setVisible(false);
        }

        String sql = "SELECT p.cdPontoPK, p.dsNome, p.dsCaracteristicas, p.dsEndereco, "
                   + "(SELECT f.blFotos FROM dbaustra.t_fotos f "
                   + "  WHERE f.t_pontos_cdPontoPK = p.cdPontoPK "
                   + "  ORDER BY f.cdFotosPK LIMIT 1) AS foto "
                   + "FROM dbaustra.t_pontos p ORDER BY p.cdPontoPK LIMIT 9";

        try (Connection conexao = AcessoDados.conector();
             PreparedStatement pst = conexao.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            int i = 0;
            while (rs.next() && i < 9) {
                cdPontos[i] = rs.getInt("cdPontoPK");   // <- guarda o código do ponto i+1

                nomes[i].setText(rs.getString("dsNome"));
                caracs[i].setText(rs.getString("dsCaracteristicas"));
                locais[i].setText(rs.getString("dsEndereco"));

                nomes[i].setToolTipText(rs.getString("dsNome"));
                caracs[i].setToolTipText(rs.getString("dsCaracteristicas"));
                locais[i].setToolTipText(rs.getString("dsEndereco"));

                byte[] foto = rs.getBytes("foto");
                ImageIcon icone = (foto != null) ? bytesParaIcone(foto, 236, 176) : null; // 240x180 menos a borda
                imgs[i].setHorizontalAlignment(SwingConstants.CENTER);
                if (icone != null) {
                    imgs[i].setIcon(icone);
                    imgs[i].setText("");
                } else {
                    imgs[i].setIcon(null);
                    imgs[i].setText("Sem foto");
                }
            
                imgs[i].setVisible(true);
                nomes[i].setVisible(true);
                caracs[i].setVisible(true);
                locais[i].setVisible(true);
                i++;
            }
        } catch (SQLException e) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Erro ao carregar os pontos: " + e.getMessage(),
                    "Erro de banco", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TelaPontos.class.getName());


    public TelaPontos() {
        initComponents();
        Connection conexao = AcessoDados.conector();
        carregarPontos();
        spPontos.getVerticalScrollBar().setUnitIncrement(16);
        mnPerfil.setText(SessaoUsuario.strUsuarioLogado);
        if (SessaoUsuario.cdUsuarioLogado == 0){
            mniCadastro.isEnabled();
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        spPontos = new javax.swing.JScrollPane();
        pnPontos = new javax.swing.JPanel();
        lblThumbPontos = new javax.swing.JLabel();
        lblPainelPontos = new javax.swing.JLabel();
        lblImgPonto1 = new javax.swing.JLabel();
        lblImgPonto3 = new javax.swing.JLabel();
        lblImgPonto2 = new javax.swing.JLabel();
        lblLocalPonto1 = new javax.swing.JLabel();
        lblNomePonto1 = new javax.swing.JLabel();
        lblDescPonto1 = new javax.swing.JLabel();
        lblLocalPonto2 = new javax.swing.JLabel();
        lblNomePonto2 = new javax.swing.JLabel();
        lblDescPonto2 = new javax.swing.JLabel();
        lblLocalPonto3 = new javax.swing.JLabel();
        lblNomePonto3 = new javax.swing.JLabel();
        lblDescPonto3 = new javax.swing.JLabel();
        lblImgPonto4 = new javax.swing.JLabel();
        lblLocalPonto4 = new javax.swing.JLabel();
        lblNomePonto4 = new javax.swing.JLabel();
        lblDescPonto4 = new javax.swing.JLabel();
        lblImgPonto5 = new javax.swing.JLabel();
        lblLocalPonto5 = new javax.swing.JLabel();
        lblNomePonto5 = new javax.swing.JLabel();
        lblDescPonto5 = new javax.swing.JLabel();
        lblImgPonto6 = new javax.swing.JLabel();
        lblLocalPonto6 = new javax.swing.JLabel();
        lblNomePonto6 = new javax.swing.JLabel();
        lblDescPonto6 = new javax.swing.JLabel();
        lblImgPonto7 = new javax.swing.JLabel();
        lblLocalPonto7 = new javax.swing.JLabel();
        lblNomePonto7 = new javax.swing.JLabel();
        lblDescPonto7 = new javax.swing.JLabel();
        lblImgPonto8 = new javax.swing.JLabel();
        lblLocalPonto8 = new javax.swing.JLabel();
        lblNomePonto8 = new javax.swing.JLabel();
        lblDescPonto8 = new javax.swing.JLabel();
        lblImgPonto9 = new javax.swing.JLabel();
        lblLocalPonto9 = new javax.swing.JLabel();
        lblNomePonto9 = new javax.swing.JLabel();
        lblDescPonto9 = new javax.swing.JLabel();
        btnProximo = new javax.swing.JButton();
        btnUltimo = new javax.swing.JButton();
        btnAnterior = new javax.swing.JButton();
        btnPrimeiro = new javax.swing.JButton();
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
        mniCadastro = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Pontos");
        setBackground(new java.awt.Color(252, 247, 232));
        setResizable(false);
        addMouseWheelListener(this::formMouseWheelMoved);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        spPontos.setViewportView(pnPontos);

        pnPontos.setBackground(new java.awt.Color(252, 247, 232));
        pnPontos.setPreferredSize(new java.awt.Dimension(900, 1600));
        pnPontos.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblThumbPontos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/acampamentonoturno (1).png"))); // NOI18N
        lblThumbPontos.setToolTipText("");
        lblThumbPontos.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        pnPontos.add(lblThumbPontos, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 40, 450, 300));

        lblPainelPontos.setBackground(new java.awt.Color(255, 153, 51));
        lblPainelPontos.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        lblPainelPontos.setText("          Pontos");
        lblPainelPontos.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        lblPainelPontos.setOpaque(true);
        pnPontos.add(lblPainelPontos, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 40, 330, 300));

        lblImgPonto1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/windows-xpcorrigido.png"))); // NOI18N
        lblImgPonto1.setText("imagem do ponto");
        lblImgPonto1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        lblImgPonto1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblImgPonto1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblImgPonto1MouseClicked(evt);
            }
        });
        pnPontos.add(lblImgPonto1, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 380, 240, 180));

        lblImgPonto3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/windows-xpcorrigido.png"))); // NOI18N
        lblImgPonto3.setText("imagem do ponto");
        lblImgPonto3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        lblImgPonto3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblImgPonto3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblImgPonto3MouseClicked(evt);
            }
        });
        pnPontos.add(lblImgPonto3, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 380, 240, 180));

        lblImgPonto2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/windows-xpcorrigido.png"))); // NOI18N
        lblImgPonto2.setText("imagem do ponto");
        lblImgPonto2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        lblImgPonto2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblImgPonto2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblImgPonto2MouseClicked(evt);
            }
        });
        pnPontos.add(lblImgPonto2, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 380, 240, 180));

        lblLocalPonto1.setBackground(new java.awt.Color(46, 108, 57));
        lblLocalPonto1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblLocalPonto1.setForeground(new java.awt.Color(255, 255, 255));
        lblLocalPonto1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/localização.png"))); // NOI18N
        lblLocalPonto1.setText("Rua Pindamonhangaba, Timbó, SC");
        lblLocalPonto1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lblLocalPonto1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblLocalPonto1.setOpaque(true);
        lblLocalPonto1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblLocalPonto1MouseClicked(evt);
            }
        });
        pnPontos.add(lblLocalPonto1, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 640, 240, 40));

        lblNomePonto1.setBackground(new java.awt.Color(46, 108, 57));
        lblNomePonto1.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblNomePonto1.setForeground(new java.awt.Color(255, 255, 255));
        lblNomePonto1.setText("Nome grande do acampamento");
        lblNomePonto1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lblNomePonto1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblNomePonto1.setOpaque(true);
        lblNomePonto1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblNomePonto1MouseClicked(evt);
            }
        });
        pnPontos.add(lblNomePonto1, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 560, 240, 40));

        lblDescPonto1.setBackground(new java.awt.Color(46, 108, 57));
        lblDescPonto1.setForeground(new java.awt.Color(255, 255, 255));
        lblDescPonto1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/descpeq.png"))); // NOI18N
        lblDescPonto1.setText("20 vagas, churrasqueira, estacionamento");
        lblDescPonto1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lblDescPonto1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblDescPonto1.setOpaque(true);
        lblDescPonto1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblDescPonto1MouseClicked(evt);
            }
        });
        pnPontos.add(lblDescPonto1, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 600, 240, 40));

        lblLocalPonto2.setBackground(new java.awt.Color(255, 153, 51));
        lblLocalPonto2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblLocalPonto2.setForeground(new java.awt.Color(255, 255, 255));
        lblLocalPonto2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/localização.png"))); // NOI18N
        lblLocalPonto2.setText("Rua Pindamonhangaba, Timbó, SC");
        lblLocalPonto2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lblLocalPonto2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblLocalPonto2.setOpaque(true);
        lblLocalPonto2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblLocalPonto2MouseClicked(evt);
            }
        });
        pnPontos.add(lblLocalPonto2, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 640, 240, 40));

        lblNomePonto2.setBackground(new java.awt.Color(255, 153, 51));
        lblNomePonto2.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblNomePonto2.setForeground(new java.awt.Color(255, 255, 255));
        lblNomePonto2.setText("Nome grande do acampamento");
        lblNomePonto2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lblNomePonto2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblNomePonto2.setOpaque(true);
        lblNomePonto2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblNomePonto2MouseClicked(evt);
            }
        });
        pnPontos.add(lblNomePonto2, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 560, 240, 40));

        lblDescPonto2.setBackground(new java.awt.Color(255, 153, 51));
        lblDescPonto2.setForeground(new java.awt.Color(255, 255, 255));
        lblDescPonto2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/descpeq.png"))); // NOI18N
        lblDescPonto2.setText("20 vagas, churrasqueira, estacionamento");
        lblDescPonto2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lblDescPonto2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblDescPonto2.setOpaque(true);
        lblDescPonto2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblDescPonto2MouseClicked(evt);
            }
        });
        pnPontos.add(lblDescPonto2, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 600, 240, 40));

        lblLocalPonto3.setBackground(new java.awt.Color(255, 255, 255));
        lblLocalPonto3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblLocalPonto3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/localização.png"))); // NOI18N
        lblLocalPonto3.setText("Rua Pindamonhangaba, Timbó, SC");
        lblLocalPonto3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lblLocalPonto3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblLocalPonto3.setOpaque(true);
        lblLocalPonto3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblLocalPonto3MouseClicked(evt);
            }
        });
        pnPontos.add(lblLocalPonto3, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 640, 240, 40));

        lblNomePonto3.setBackground(new java.awt.Color(255, 255, 255));
        lblNomePonto3.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblNomePonto3.setText("Nome grande do acampamento");
        lblNomePonto3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lblNomePonto3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblNomePonto3.setOpaque(true);
        lblNomePonto3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblNomePonto3MouseClicked(evt);
            }
        });
        pnPontos.add(lblNomePonto3, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 560, 240, 40));

        lblDescPonto3.setBackground(new java.awt.Color(255, 255, 255));
        lblDescPonto3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/descpeq.png"))); // NOI18N
        lblDescPonto3.setText("20 vagas, churrasqueira, estacionamento");
        lblDescPonto3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lblDescPonto3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblDescPonto3.setOpaque(true);
        lblDescPonto3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblDescPonto3MouseClicked(evt);
            }
        });
        pnPontos.add(lblDescPonto3, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 600, 240, 40));

        lblImgPonto4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/windows-xpcorrigido.png"))); // NOI18N
        lblImgPonto4.setText("imagem do ponto");
        lblImgPonto4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        lblImgPonto4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblImgPonto4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblImgPonto4MouseClicked(evt);
            }
        });
        pnPontos.add(lblImgPonto4, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 740, 240, 180));

        lblLocalPonto4.setBackground(new java.awt.Color(46, 108, 57));
        lblLocalPonto4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblLocalPonto4.setForeground(new java.awt.Color(255, 255, 255));
        lblLocalPonto4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/localização.png"))); // NOI18N
        lblLocalPonto4.setText("Rua Pindamonhangaba, Timbó, SC");
        lblLocalPonto4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lblLocalPonto4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblLocalPonto4.setOpaque(true);
        lblLocalPonto4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblLocalPonto4MouseClicked(evt);
            }
        });
        pnPontos.add(lblLocalPonto4, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 1000, 240, 40));

        lblNomePonto4.setBackground(new java.awt.Color(46, 108, 57));
        lblNomePonto4.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblNomePonto4.setForeground(new java.awt.Color(255, 255, 255));
        lblNomePonto4.setText("Nome grande do acampamento");
        lblNomePonto4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lblNomePonto4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblNomePonto4.setOpaque(true);
        lblNomePonto4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblNomePonto4MouseClicked(evt);
            }
        });
        pnPontos.add(lblNomePonto4, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 920, 240, 40));

        lblDescPonto4.setBackground(new java.awt.Color(46, 108, 57));
        lblDescPonto4.setForeground(new java.awt.Color(255, 255, 255));
        lblDescPonto4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/descpeq.png"))); // NOI18N
        lblDescPonto4.setText("20 vagas, churrasqueira, estacionamento");
        lblDescPonto4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lblDescPonto4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblDescPonto4.setOpaque(true);
        lblDescPonto4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblDescPonto4MouseClicked(evt);
            }
        });
        pnPontos.add(lblDescPonto4, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 960, 240, 40));

        lblImgPonto5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/windows-xpcorrigido.png"))); // NOI18N
        lblImgPonto5.setText("imagem do ponto");
        lblImgPonto5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        lblImgPonto5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblImgPonto5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblImgPonto5MouseClicked(evt);
            }
        });
        pnPontos.add(lblImgPonto5, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 740, 240, 180));

        lblLocalPonto5.setBackground(new java.awt.Color(255, 153, 51));
        lblLocalPonto5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblLocalPonto5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/localização.png"))); // NOI18N
        lblLocalPonto5.setText("Rua Pindamonhangaba, Timbó, SC");
        lblLocalPonto5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lblLocalPonto5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblLocalPonto5.setOpaque(true);
        lblLocalPonto5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblLocalPonto5MouseClicked(evt);
            }
        });
        pnPontos.add(lblLocalPonto5, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 1000, 240, 40));

        lblNomePonto5.setBackground(new java.awt.Color(255, 153, 51));
        lblNomePonto5.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblNomePonto5.setText("Nome grande do acampamento");
        lblNomePonto5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lblNomePonto5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblNomePonto5.setOpaque(true);
        lblNomePonto5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblNomePonto5MouseClicked(evt);
            }
        });
        pnPontos.add(lblNomePonto5, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 920, 240, 40));

        lblDescPonto5.setBackground(new java.awt.Color(255, 153, 51));
        lblDescPonto5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/descpeq.png"))); // NOI18N
        lblDescPonto5.setText("20 vagas, churrasqueira, estacionamento");
        lblDescPonto5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lblDescPonto5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblDescPonto5.setOpaque(true);
        lblDescPonto5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblDescPonto5MouseClicked(evt);
            }
        });
        pnPontos.add(lblDescPonto5, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 960, 240, 40));

        lblImgPonto6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/windows-xpcorrigido.png"))); // NOI18N
        lblImgPonto6.setText("imagem do ponto");
        lblImgPonto6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        lblImgPonto6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblImgPonto6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblImgPonto6MouseClicked(evt);
            }
        });
        pnPontos.add(lblImgPonto6, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 740, 240, 180));

        lblLocalPonto6.setBackground(new java.awt.Color(255, 255, 255));
        lblLocalPonto6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblLocalPonto6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/localização.png"))); // NOI18N
        lblLocalPonto6.setText("Rua Pindamonhangaba, Timbó, SC");
        lblLocalPonto6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lblLocalPonto6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblLocalPonto6.setOpaque(true);
        lblLocalPonto6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblLocalPonto6MouseClicked(evt);
            }
        });
        pnPontos.add(lblLocalPonto6, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 1000, 240, 40));

        lblNomePonto6.setBackground(new java.awt.Color(255, 255, 255));
        lblNomePonto6.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblNomePonto6.setText("Nome grande do acampamento");
        lblNomePonto6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lblNomePonto6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblNomePonto6.setOpaque(true);
        lblNomePonto6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblNomePonto6MouseClicked(evt);
            }
        });
        pnPontos.add(lblNomePonto6, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 920, 240, 40));

        lblDescPonto6.setBackground(new java.awt.Color(255, 255, 255));
        lblDescPonto6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/descpeq.png"))); // NOI18N
        lblDescPonto6.setText("20 vagas, churrasqueira, estacionamento");
        lblDescPonto6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lblDescPonto6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblDescPonto6.setOpaque(true);
        lblDescPonto6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblDescPonto6MouseClicked(evt);
            }
        });
        pnPontos.add(lblDescPonto6, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 960, 240, 40));

        lblImgPonto7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/windows-xpcorrigido.png"))); // NOI18N
        lblImgPonto7.setText("imagem do ponto");
        lblImgPonto7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        lblImgPonto7.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblImgPonto7.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblImgPonto7MouseClicked(evt);
            }
        });
        pnPontos.add(lblImgPonto7, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 1100, 240, 180));

        lblLocalPonto7.setBackground(new java.awt.Color(46, 108, 57));
        lblLocalPonto7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblLocalPonto7.setForeground(new java.awt.Color(255, 255, 255));
        lblLocalPonto7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/localização.png"))); // NOI18N
        lblLocalPonto7.setText("Rua Pindamonhangaba, Timbó, SC");
        lblLocalPonto7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lblLocalPonto7.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblLocalPonto7.setOpaque(true);
        lblLocalPonto7.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblLocalPonto7MouseClicked(evt);
            }
        });
        pnPontos.add(lblLocalPonto7, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 1360, 240, 40));

        lblNomePonto7.setBackground(new java.awt.Color(46, 108, 57));
        lblNomePonto7.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblNomePonto7.setForeground(new java.awt.Color(255, 255, 255));
        lblNomePonto7.setText("Nome grande do acampamento");
        lblNomePonto7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lblNomePonto7.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblNomePonto7.setOpaque(true);
        lblNomePonto7.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblNomePonto7MouseClicked(evt);
            }
        });
        pnPontos.add(lblNomePonto7, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 1280, 240, 40));

        lblDescPonto7.setBackground(new java.awt.Color(46, 108, 57));
        lblDescPonto7.setForeground(new java.awt.Color(255, 255, 255));
        lblDescPonto7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/descpeq.png"))); // NOI18N
        lblDescPonto7.setText("20 vagas, churrasqueira, estacionamento");
        lblDescPonto7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lblDescPonto7.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblDescPonto7.setOpaque(true);
        lblDescPonto7.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblDescPonto7MouseClicked(evt);
            }
        });
        pnPontos.add(lblDescPonto7, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 1320, 240, 40));

        lblImgPonto8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/windows-xpcorrigido.png"))); // NOI18N
        lblImgPonto8.setText("imagem do ponto");
        lblImgPonto8.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        lblImgPonto8.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblImgPonto8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblImgPonto8MouseClicked(evt);
            }
        });
        pnPontos.add(lblImgPonto8, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 1100, 240, 180));

        lblLocalPonto8.setBackground(new java.awt.Color(255, 153, 51));
        lblLocalPonto8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblLocalPonto8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/localização.png"))); // NOI18N
        lblLocalPonto8.setText("Rua Pindamonhangaba, Timbó, SC");
        lblLocalPonto8.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lblLocalPonto8.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblLocalPonto8.setOpaque(true);
        lblLocalPonto8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblLocalPonto8MouseClicked(evt);
            }
        });
        pnPontos.add(lblLocalPonto8, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 1360, 240, 40));

        lblNomePonto8.setBackground(new java.awt.Color(255, 153, 51));
        lblNomePonto8.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblNomePonto8.setText("Nome grande do acampamento");
        lblNomePonto8.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lblNomePonto8.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblNomePonto8.setOpaque(true);
        lblNomePonto8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblNomePonto8MouseClicked(evt);
            }
        });
        pnPontos.add(lblNomePonto8, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 1280, 240, 40));

        lblDescPonto8.setBackground(new java.awt.Color(255, 153, 51));
        lblDescPonto8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/descpeq.png"))); // NOI18N
        lblDescPonto8.setText("20 vagas, churrasqueira, estacionamento");
        lblDescPonto8.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lblDescPonto8.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblDescPonto8.setOpaque(true);
        lblDescPonto8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblDescPonto8MouseClicked(evt);
            }
        });
        pnPontos.add(lblDescPonto8, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 1320, 240, 40));

        lblImgPonto9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/windows-xpcorrigido.png"))); // NOI18N
        lblImgPonto9.setText("imagem do ponto");
        lblImgPonto9.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        lblImgPonto9.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblImgPonto9.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblImgPonto9MouseClicked(evt);
            }
        });
        pnPontos.add(lblImgPonto9, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 1100, 240, 180));

        lblLocalPonto9.setBackground(new java.awt.Color(255, 255, 255));
        lblLocalPonto9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblLocalPonto9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/localização.png"))); // NOI18N
        lblLocalPonto9.setText("Rua Pindamonhangaba, Timbó, SC");
        lblLocalPonto9.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lblLocalPonto9.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblLocalPonto9.setOpaque(true);
        lblLocalPonto9.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblLocalPonto9MouseClicked(evt);
            }
        });
        pnPontos.add(lblLocalPonto9, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 1360, 240, 40));

        lblNomePonto9.setBackground(new java.awt.Color(255, 255, 255));
        lblNomePonto9.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblNomePonto9.setText("Nome grande do acampamento");
        lblNomePonto9.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lblNomePonto9.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblNomePonto9.setOpaque(true);
        lblNomePonto9.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblNomePonto9MouseClicked(evt);
            }
        });
        pnPontos.add(lblNomePonto9, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 1280, 240, 40));

        lblDescPonto9.setBackground(new java.awt.Color(255, 255, 255));
        lblDescPonto9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagens/descpeq.png"))); // NOI18N
        lblDescPonto9.setText("20 vagas, churrasqueira, estacionamento");
        lblDescPonto9.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lblDescPonto9.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblDescPonto9.setOpaque(true);
        lblDescPonto9.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblDescPonto9MouseClicked(evt);
            }
        });
        pnPontos.add(lblDescPonto9, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 1320, 240, 40));

        btnProximo.setBackground(new java.awt.Color(46, 108, 57));
        btnProximo.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        btnProximo.setText(">");
        btnProximo.setAlignmentY(0.0F);
        btnProximo.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        btnProximo.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        btnProximo.setMargin(new java.awt.Insets(0, 2, 10, 0));
        btnProximo.setMaximumSize(new java.awt.Dimension(80, 76));
        btnProximo.setMinimumSize(new java.awt.Dimension(80, 76));
        btnProximo.setPreferredSize(new java.awt.Dimension(80, 76));
        btnProximo.setVerticalTextPosition(javax.swing.SwingConstants.TOP);
        btnProximo.addActionListener(this::btnProximoActionPerformed);
        pnPontos.add(btnProximo, new org.netbeans.lib.awtextra.AbsoluteConstraints(910, 1420, -1, -1));

        btnUltimo.setBackground(new java.awt.Color(46, 108, 57));
        btnUltimo.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        btnUltimo.setText(">>");
        btnUltimo.setAlignmentY(0.0F);
        btnUltimo.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        btnUltimo.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        btnUltimo.setMargin(new java.awt.Insets(0, 5, 10, 0));
        btnUltimo.setMaximumSize(new java.awt.Dimension(80, 76));
        btnUltimo.setPreferredSize(new java.awt.Dimension(80, 76));
        btnUltimo.setVerticalTextPosition(javax.swing.SwingConstants.TOP);
        btnUltimo.addActionListener(this::btnUltimoActionPerformed);
        pnPontos.add(btnUltimo, new org.netbeans.lib.awtextra.AbsoluteConstraints(820, 1420, 90, 76));

        btnAnterior.setBackground(new java.awt.Color(46, 108, 57));
        btnAnterior.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        btnAnterior.setText("<");
        btnAnterior.setAlignmentY(0.0F);
        btnAnterior.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        btnAnterior.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        btnAnterior.setMargin(new java.awt.Insets(0, 2, 10, 0));
        btnAnterior.setVerticalTextPosition(javax.swing.SwingConstants.TOP);
        btnAnterior.addActionListener(this::btnAnteriorActionPerformed);
        pnPontos.add(btnAnterior, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 1420, 80, 76));

        btnPrimeiro.setBackground(new java.awt.Color(46, 108, 57));
        btnPrimeiro.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        btnPrimeiro.setText("<<");
        btnPrimeiro.setAlignmentY(0.0F);
        btnPrimeiro.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        btnPrimeiro.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        btnPrimeiro.setMargin(new java.awt.Insets(0, 3, 10, 0));
        btnPrimeiro.setMaximumSize(new java.awt.Dimension(90, 76));
        btnPrimeiro.setMinimumSize(new java.awt.Dimension(90, 76));
        btnPrimeiro.setPreferredSize(new java.awt.Dimension(90, 76));
        btnPrimeiro.setVerticalTextPosition(javax.swing.SwingConstants.TOP);
        btnPrimeiro.addActionListener(this::btnPrimeiroActionPerformed);
        pnPontos.add(btnPrimeiro, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 1420, 90, 76));

        spPontos.setViewportView(pnPontos);

        getContentPane().add(spPontos, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1030, 856));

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

        mniCadastro.setText("Para fazer cadastro, acesse pela tela Home!");
        mniCadastro.setEnabled(false);
        mnPerfil.add(mniCadastro);

        barraMenu.add(mnPerfil);

        setJMenuBar(barraMenu);

        setSize(new java.awt.Dimension(1042, 865));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void formMouseWheelMoved(java.awt.event.MouseWheelEvent evt) {//GEN-FIRST:event_formMouseWheelMoved
        // TODO add your handling code here:
    }//GEN-LAST:event_formMouseWheelMoved

    private void jMenuItem2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jMenuItem2ActionPerformed

    private void jMenuItem1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jMenuItem1ActionPerformed

    private void btnProximoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProximoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnProximoActionPerformed

    private void btnUltimoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUltimoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnUltimoActionPerformed

    private void btnAnteriorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnteriorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnAnteriorActionPerformed

    private void btnPrimeiroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrimeiroActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnPrimeiroActionPerformed

    private void mnHomeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_mnHomeMouseClicked
        // TODO add your handling code here:
        TelaHome tlhome = new TelaHome();
        tlhome.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_mnHomeMouseClicked

    private void lblImgPonto1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblImgPonto1MouseClicked
        // TODO add your handling code here:
        fazAbrirPonto(1);
    }//GEN-LAST:event_lblImgPonto1MouseClicked

    private void lblNomePonto1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblNomePonto1MouseClicked
        // TODO add your handling code here:
        fazAbrirPonto(1);
    }//GEN-LAST:event_lblNomePonto1MouseClicked

    private void lblDescPonto1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblDescPonto1MouseClicked
        // TODO add your handling code here:
        fazAbrirPonto(1);
    }//GEN-LAST:event_lblDescPonto1MouseClicked

    private void lblLocalPonto1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblLocalPonto1MouseClicked
        // TODO add your handling code here:
        fazAbrirPonto(1);
    }//GEN-LAST:event_lblLocalPonto1MouseClicked

    private void lblImgPonto2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblImgPonto2MouseClicked
        // TODO add your handling code here:
        fazAbrirPonto(2);
    }//GEN-LAST:event_lblImgPonto2MouseClicked

    private void lblNomePonto2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblNomePonto2MouseClicked
        // TODO add your handling code here:
        fazAbrirPonto(2);
    }//GEN-LAST:event_lblNomePonto2MouseClicked

    private void lblDescPonto2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblDescPonto2MouseClicked
        // TODO add your handling code here:
        fazAbrirPonto(2);
    }//GEN-LAST:event_lblDescPonto2MouseClicked

    private void lblLocalPonto2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblLocalPonto2MouseClicked
        // TODO add your handling code here:
        fazAbrirPonto(2);
    }//GEN-LAST:event_lblLocalPonto2MouseClicked

    private void lblImgPonto3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblImgPonto3MouseClicked
        // TODO add your handling code here:
        fazAbrirPonto(3);
    }//GEN-LAST:event_lblImgPonto3MouseClicked

    private void lblNomePonto3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblNomePonto3MouseClicked
        // TODO add your handling code here:
        fazAbrirPonto(3);
    }//GEN-LAST:event_lblNomePonto3MouseClicked

    private void lblDescPonto3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblDescPonto3MouseClicked
        // TODO add your handling code here:
        fazAbrirPonto(3);
    }//GEN-LAST:event_lblDescPonto3MouseClicked

    private void lblLocalPonto3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblLocalPonto3MouseClicked
        // TODO add your handling code here:
        fazAbrirPonto(3);
    }//GEN-LAST:event_lblLocalPonto3MouseClicked

    private void lblImgPonto4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblImgPonto4MouseClicked
        // TODO add your handling code here:
        fazAbrirPonto(4);
    }//GEN-LAST:event_lblImgPonto4MouseClicked

    private void lblNomePonto4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblNomePonto4MouseClicked
        // TODO add your handling code here:
        fazAbrirPonto(4);
    }//GEN-LAST:event_lblNomePonto4MouseClicked

    private void lblDescPonto4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblDescPonto4MouseClicked
        // TODO add your handling code here:
        fazAbrirPonto(4);
    }//GEN-LAST:event_lblDescPonto4MouseClicked

    private void lblLocalPonto4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblLocalPonto4MouseClicked
        // TODO add your handling code here:
        fazAbrirPonto(4);
    }//GEN-LAST:event_lblLocalPonto4MouseClicked

    private void lblImgPonto5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblImgPonto5MouseClicked
        // TODO add your handling code here:
        fazAbrirPonto(5);
    }//GEN-LAST:event_lblImgPonto5MouseClicked

    private void lblNomePonto5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblNomePonto5MouseClicked
        // TODO add your handling code here:
        fazAbrirPonto(5);
    }//GEN-LAST:event_lblNomePonto5MouseClicked

    private void lblDescPonto5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblDescPonto5MouseClicked
        // TODO add your handling code here:
        fazAbrirPonto(5);
    }//GEN-LAST:event_lblDescPonto5MouseClicked

    private void lblLocalPonto5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblLocalPonto5MouseClicked
        // TODO add your handling code here:
        fazAbrirPonto(5);
    }//GEN-LAST:event_lblLocalPonto5MouseClicked

    private void lblImgPonto6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblImgPonto6MouseClicked
        // TODO add your handling code here:
        fazAbrirPonto(6);
    }//GEN-LAST:event_lblImgPonto6MouseClicked

    private void lblNomePonto6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblNomePonto6MouseClicked
        // TODO add your handling code here:
        fazAbrirPonto(6);
    }//GEN-LAST:event_lblNomePonto6MouseClicked

    private void lblDescPonto6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblDescPonto6MouseClicked
        // TODO add your handling code here:
        fazAbrirPonto(6);
    }//GEN-LAST:event_lblDescPonto6MouseClicked

    private void lblLocalPonto6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblLocalPonto6MouseClicked
        // TODO add your handling code here:
        fazAbrirPonto(6);
    }//GEN-LAST:event_lblLocalPonto6MouseClicked

    private void lblImgPonto7MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblImgPonto7MouseClicked
        // TODO add your handling code here:
        fazAbrirPonto(7);
    }//GEN-LAST:event_lblImgPonto7MouseClicked

    private void lblNomePonto7MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblNomePonto7MouseClicked
        // TODO add your handling code here:
        fazAbrirPonto(7);
    }//GEN-LAST:event_lblNomePonto7MouseClicked

    private void lblDescPonto7MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblDescPonto7MouseClicked
        // TODO add your handling code here:
        fazAbrirPonto(7);
    }//GEN-LAST:event_lblDescPonto7MouseClicked

    private void lblLocalPonto7MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblLocalPonto7MouseClicked
        // TODO add your handling code here:
        fazAbrirPonto(7);
    }//GEN-LAST:event_lblLocalPonto7MouseClicked

    private void lblImgPonto8MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblImgPonto8MouseClicked
        // TODO add your handling code here:
        fazAbrirPonto(8);
    }//GEN-LAST:event_lblImgPonto8MouseClicked

    private void lblNomePonto8MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblNomePonto8MouseClicked
        // TODO add your handling code here:
        fazAbrirPonto(8);
    }//GEN-LAST:event_lblNomePonto8MouseClicked

    private void lblDescPonto8MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblDescPonto8MouseClicked
        // TODO add your handling code here:
        fazAbrirPonto(8);
    }//GEN-LAST:event_lblDescPonto8MouseClicked

    private void lblLocalPonto8MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblLocalPonto8MouseClicked
        // TODO add your handling code here:
        fazAbrirPonto(8);
    }//GEN-LAST:event_lblLocalPonto8MouseClicked

    private void lblImgPonto9MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblImgPonto9MouseClicked
        // TODO add your handling code here:
        fazAbrirPonto(9);
    }//GEN-LAST:event_lblImgPonto9MouseClicked

    private void lblNomePonto9MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblNomePonto9MouseClicked
        // TODO add your handling code here:
        fazAbrirPonto(9);
    }//GEN-LAST:event_lblNomePonto9MouseClicked

    private void lblDescPonto9MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblDescPonto9MouseClicked
        // TODO add your handling code here:
        fazAbrirPonto(9);
    }//GEN-LAST:event_lblDescPonto9MouseClicked

    private void lblLocalPonto9MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblLocalPonto9MouseClicked
        // TODO add your handling code here:
        fazAbrirPonto(9);
    }//GEN-LAST:event_lblLocalPonto9MouseClicked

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
        java.awt.EventQueue.invokeLater(() -> new TelaPontos().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuBar barraMenu;
    private javax.swing.JButton btnAnterior;
    private javax.swing.JButton btnPrimeiro;
    private javax.swing.JButton btnProximo;
    private javax.swing.JButton btnUltimo;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JMenuItem jMenuItem2;
    private javax.swing.JLabel lblDescPonto1;
    private javax.swing.JLabel lblDescPonto2;
    private javax.swing.JLabel lblDescPonto3;
    private javax.swing.JLabel lblDescPonto4;
    private javax.swing.JLabel lblDescPonto5;
    private javax.swing.JLabel lblDescPonto6;
    private javax.swing.JLabel lblDescPonto7;
    private javax.swing.JLabel lblDescPonto8;
    private javax.swing.JLabel lblDescPonto9;
    private javax.swing.JLabel lblImgPonto1;
    private javax.swing.JLabel lblImgPonto2;
    private javax.swing.JLabel lblImgPonto3;
    private javax.swing.JLabel lblImgPonto4;
    private javax.swing.JLabel lblImgPonto5;
    private javax.swing.JLabel lblImgPonto6;
    private javax.swing.JLabel lblImgPonto7;
    private javax.swing.JLabel lblImgPonto8;
    private javax.swing.JLabel lblImgPonto9;
    private javax.swing.JLabel lblLocalPonto1;
    private javax.swing.JLabel lblLocalPonto2;
    private javax.swing.JLabel lblLocalPonto3;
    private javax.swing.JLabel lblLocalPonto4;
    private javax.swing.JLabel lblLocalPonto5;
    private javax.swing.JLabel lblLocalPonto6;
    private javax.swing.JLabel lblLocalPonto7;
    private javax.swing.JLabel lblLocalPonto8;
    private javax.swing.JLabel lblLocalPonto9;
    private javax.swing.JLabel lblNomePonto1;
    private javax.swing.JLabel lblNomePonto2;
    private javax.swing.JLabel lblNomePonto3;
    private javax.swing.JLabel lblNomePonto4;
    private javax.swing.JLabel lblNomePonto5;
    private javax.swing.JLabel lblNomePonto6;
    private javax.swing.JLabel lblNomePonto7;
    private javax.swing.JLabel lblNomePonto8;
    private javax.swing.JLabel lblNomePonto9;
    private javax.swing.JLabel lblPainelPontos;
    private javax.swing.JLabel lblThumbPontos;
    private javax.swing.JMenu mnDicas;
    private javax.swing.JMenu mnHome;
    private javax.swing.JMenu mnMarketplace;
    private javax.swing.JMenu mnMyCamping;
    public static javax.swing.JMenu mnPerfil;
    private javax.swing.JMenu mnPontos;
    private javax.swing.JMenu mnSobre;
    private javax.swing.JMenuItem mniCadastro;
    private javax.swing.JPanel pnPontos;
    private javax.swing.JScrollPane spPontos;
    // End of variables declaration//GEN-END:variables
}
