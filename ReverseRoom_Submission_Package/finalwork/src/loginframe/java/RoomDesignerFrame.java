package loginframe.java;

public class RoomDesignerFrame extends javax.swing.JFrame {
    public RoomDesignerFrame() {
        initComponents();
        setTitle("Reverse Room - Room Designer");
        setLocationRelativeTo(null);
        btnBack.addActionListener(e -> { new HomeFrame().setVisible(true); dispose(); });
        btnAddFurniture.addActionListener(e -> { String item = (String)cmbFurniture.getSelectedItem(); lblRoomPreview.setText("Room Preview\n\nAdded: " + item); });
        btnRemoveFurniture.addActionListener(e -> lblRoomPreview.setText("Room Preview\n\nFurniture removed"));
        btnClear.addActionListener(e -> lblRoomPreview.setText("Room Preview\n\nYour room is empty"));
        btnSave.addActionListener(e -> javax.swing.JOptionPane.showMessageDialog(this, "Your room design has been saved."));
    }

// <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lblTitle = new javax.swing.JLabel();
        btnBack = new javax.swing.JButton();
        lblInstructions = new javax.swing.JLabel();
        lblRoomPreview = new javax.swing.JLabel();
        lblFurniture = new javax.swing.JLabel();
        cmbFurniture = new javax.swing.JComboBox<>();
        btnAddFurniture = new javax.swing.JButton();
        btnRemoveFurniture = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        btnSave = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        lblTitle.setFont(new java.awt.Font("Arial", 1, 28));
        lblTitle.setForeground(new java.awt.Color(25, 75, 160));
        lblTitle.setText("Room Designer");
        btnBack.setText("Back to Home");
        lblInstructions.setText("Choose furniture and build your room design.");
        lblRoomPreview.setFont(new java.awt.Font("Arial", 1, 20));
        lblRoomPreview.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblRoomPreview.setText("Room Preview\n\nYour room is empty");
        lblRoomPreview.setBorder(javax.swing.BorderFactory.createTitledBorder("Preview Area"));
        lblFurniture.setFont(new java.awt.Font("Arial", 1, 16));
        lblFurniture.setText("Furniture");
        cmbFurniture.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Sofa", "Bed", "Desk", "Chair", "Table", "Lamp", "Wardrobe" }));
        btnAddFurniture.setText("Add Furniture");
        btnRemoveFurniture.setText("Remove Furniture");
        btnClear.setText("Clear Room");
        btnSave.setText("Save Design");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup().addGap(25).addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(lblTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(lblInstructions, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 190, Short.MAX_VALUE).addComponent(btnBack).addGap(25))
            .addGroup(layout.createSequentialGroup().addGap(25).addComponent(lblRoomPreview, javax.swing.GroupLayout.PREFERRED_SIZE, 450, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30).addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(lblFurniture).addComponent(cmbFurniture, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(btnAddFurniture, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(btnRemoveFurniture, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(btnClear, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)).addContainerGap(25, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup().addGap(20).addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(lblTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(btnBack))
                .addGap(5).addComponent(lblInstructions).addGap(25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblRoomPreview, javax.swing.GroupLayout.PREFERRED_SIZE, 360, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup().addComponent(lblFurniture).addGap(12).addComponent(cmbFurniture, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(20).addComponent(btnAddFurniture).addGap(12).addComponent(btnRemoveFurniture).addGap(12).addComponent(btnClear).addGap(35).addComponent(btnSave)))
                .addContainerGap(25, Short.MAX_VALUE))
        );
        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) { java.awt.EventQueue.invokeLater(() -> new RoomDesignerFrame().setVisible(true)); }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddFurniture;
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnRemoveFurniture;
    private javax.swing.JButton btnSave;
    private javax.swing.JComboBox<String> cmbFurniture;
    private javax.swing.JLabel lblFurniture;
    private javax.swing.JLabel lblInstructions;
    private javax.swing.JLabel lblRoomPreview;
    private javax.swing.JLabel lblTitle;
    // End of variables declaration//GEN-END:variables
}
