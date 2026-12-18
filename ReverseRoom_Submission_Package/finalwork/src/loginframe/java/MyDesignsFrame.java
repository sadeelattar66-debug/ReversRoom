package loginframe.java;

public class MyDesignsFrame extends javax.swing.JFrame {
    public MyDesignsFrame() {
        initComponents();
        setTitle("Reverse Room - My Designs");
        setLocationRelativeTo(null);
        btnBack.addActionListener(e -> { new HomeFrame().setVisible(true); dispose(); });
        btnOpenLiving.addActionListener(e -> javax.swing.JOptionPane.showMessageDialog(this, "Living Room design selected."));
        btnOpenBedroom.addActionListener(e -> javax.swing.JOptionPane.showMessageDialog(this, "Bedroom design selected."));
        btnOpenStudy.addActionListener(e -> javax.swing.JOptionPane.showMessageDialog(this, "Study Room design selected."));
    }

// <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lblTitle = new javax.swing.JLabel();
        lblSubtitle = new javax.swing.JLabel();
        btnBack = new javax.swing.JButton();
        lblLiving = new javax.swing.JLabel();
        lblLivingInfo = new javax.swing.JLabel();
        btnOpenLiving = new javax.swing.JButton();
        lblBedroom = new javax.swing.JLabel();
        lblBedroomInfo = new javax.swing.JLabel();
        btnOpenBedroom = new javax.swing.JButton();
        lblStudy = new javax.swing.JLabel();
        lblStudyInfo = new javax.swing.JLabel();
        btnOpenStudy = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        lblTitle.setFont(new java.awt.Font("Arial", 1, 28));
        lblTitle.setForeground(new java.awt.Color(25, 75, 160));
        lblTitle.setText("My Designs");
        lblSubtitle.setFont(new java.awt.Font("Arial", 0, 14));
        lblSubtitle.setText("Your saved room ideas in one place");
        btnBack.setText("Back to Home");
        lblLiving.setFont(new java.awt.Font("Arial", 1, 18));
        lblLiving.setText("Living Room");
        lblLivingInfo.setText("Modern style  |  Saved design");
        btnOpenLiving.setText("Open Design");
        lblBedroom.setFont(new java.awt.Font("Arial", 1, 18));
        lblBedroom.setText("Bedroom");
        lblBedroomInfo.setText("Simple style  |  Saved design");
        btnOpenBedroom.setText("Open Design");
        lblStudy.setFont(new java.awt.Font("Arial", 1, 18));
        lblStudy.setText("Study Room");
        lblStudyInfo.setText("Minimal style  |  Saved design");
        btnOpenStudy.setText("Open Design");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup().addGap(30).addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(lblTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(lblSubtitle, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 180, Short.MAX_VALUE).addComponent(btnBack).addGap(30))
            .addGroup(layout.createSequentialGroup().addGap(30).addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(lblLiving, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(lblLivingInfo).addComponent(btnOpenLiving))
                .addGap(35).addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(lblBedroom, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(lblBedroomInfo).addComponent(btnOpenBedroom))
                .addGap(35).addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(lblStudy, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(lblStudyInfo).addComponent(btnOpenStudy)).addContainerGap(30, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup().addGap(25).addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(lblTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(btnBack))
                .addGap(5).addComponent(lblSubtitle).addGap(55)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(lblLiving).addComponent(lblBedroom).addComponent(lblStudy))
                .addGap(18).addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(lblLivingInfo).addComponent(lblBedroomInfo).addComponent(lblStudyInfo))
                .addGap(25).addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(btnOpenLiving).addComponent(btnOpenBedroom).addComponent(btnOpenStudy))
                .addContainerGap(230, Short.MAX_VALUE))
        );
        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) { java.awt.EventQueue.invokeLater(() -> new MyDesignsFrame().setVisible(true)); }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnOpenBedroom;
    private javax.swing.JButton btnOpenLiving;
    private javax.swing.JButton btnOpenStudy;
    private javax.swing.JLabel lblBedroom;
    private javax.swing.JLabel lblBedroomInfo;
    private javax.swing.JLabel lblLiving;
    private javax.swing.JLabel lblLivingInfo;
    private javax.swing.JLabel lblStudy;
    private javax.swing.JLabel lblStudyInfo;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblTitle;
    // End of variables declaration//GEN-END:variables
}
