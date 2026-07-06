package view;

import controller.Dosen_controller;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.dosen;

public class form_inputDosen extends javax.swing.JFrame {
    

    private static final java.util.logging.Logger logger =
            java.util.logging.Logger.getLogger(form_inputDosen.class.getName());

    private final Dosen_controller controller = new Dosen_controller();
    private List<dosen> listDosen;
    private dosen selectedDosen;
    private int currentPage = 1;
    private static final int LIMIT = 10;

    public form_inputDosen() {
        initComponents();
        jComboBoxExpertise.removeAllItems();
        jComboBoxExpertise.addItem("Basis Data");
        jComboBoxExpertise.addItem("Pemrograman");
        jComboBoxExpertise.addItem("Jaringan Komputer");
        jComboBoxExpertise.addItem("Basic Computing");
        jComboBoxExpertise.addItem("Sistem Informasi");
        
        tampilData();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTextField2 = new javax.swing.JTextField();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabelNamaDosen = new javax.swing.JLabel();
        jLabelIDcarddosen = new javax.swing.JLabel();
        jLabelNidn = new javax.swing.JLabel();
        jLabelExpertise = new javax.swing.JLabel();
        jButtonTambahDosen = new javax.swing.JButton();
        jButtonUpdateDosen = new javax.swing.JButton();
        jButtonHapusDosen = new javax.swing.JButton();
        jTextFieldDosen = new javax.swing.JTextField();
        jComboBoxExpertise = new javax.swing.JComboBox<>();
        jButtonCancelDosen = new javax.swing.JButton();
        jTextFieldIDcard = new javax.swing.JTextField();
        jTextFieldNidn = new javax.swing.JTextField();
        jPanel3 = new javax.swing.JPanel();
        jLabelPencarianDosen = new javax.swing.JLabel();
        jTextFieldPencarianDosen = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTabledosen = new javax.swing.JTable();
        jButtonNextDosen = new javax.swing.JButton();
        jButtonPreviousDosen = new javax.swing.JButton();
        jLabelNoHalaman = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jButtonKembali = new javax.swing.JButton();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu3 = new javax.swing.JMenu();
        jMenuItemDosen = new javax.swing.JMenuItem();
        jMenuItemDashInputMahasiswa = new javax.swing.JMenuItem();
        jMenuItemDashboard = new javax.swing.JMenuItem();
        jMenu1 = new javax.swing.JMenu();
        jMenuItemKRS = new javax.swing.JMenuItem();
        jMenu4 = new javax.swing.JMenu();
        exit = new javax.swing.JMenuItem();

        jTextField2.setText("jTextField2");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setText("Form Dosen");

        jPanel2.setBackground(new java.awt.Color(204, 204, 255));
        jPanel2.setForeground(new java.awt.Color(255, 51, 51));

        jLabelNamaDosen.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelNamaDosen.setText("Nama ");

        jLabelIDcarddosen.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelIDcarddosen.setText("IDCard");

        jLabelNidn.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelNidn.setText("Nidn");

        jLabelExpertise.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelExpertise.setText("expertise");

        jButtonTambahDosen.setBackground(new java.awt.Color(0, 204, 51));
        jButtonTambahDosen.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButtonTambahDosen.setText("TAMBAH");
        jButtonTambahDosen.addActionListener(this::jButtonTambahDosenActionPerformed);

        jButtonUpdateDosen.setBackground(new java.awt.Color(255, 255, 102));
        jButtonUpdateDosen.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButtonUpdateDosen.setText("UPDATE");
        jButtonUpdateDosen.addActionListener(this::jButtonUpdateDosenActionPerformed);

        jButtonHapusDosen.setBackground(new java.awt.Color(51, 51, 255));
        jButtonHapusDosen.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButtonHapusDosen.setText("HAPUS");
        jButtonHapusDosen.addActionListener(this::jButtonHapusDosenActionPerformed);

        jTextFieldDosen.addActionListener(this::jTextFieldDosenActionPerformed);

        jComboBoxExpertise.addActionListener(this::jComboBoxExpertiseActionPerformed);

        jButtonCancelDosen.setBackground(new java.awt.Color(255, 204, 0));
        jButtonCancelDosen.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButtonCancelDosen.setText("CANCEL");
        jButtonCancelDosen.addActionListener(this::jButtonCancelDosenActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jButtonTambahDosen, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButtonUpdateDosen, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButtonHapusDosen, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButtonCancelDosen, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 17, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabelNidn)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jComboBoxExpertise, 0, 413, Short.MAX_VALUE)
                            .addComponent(jLabelIDcarddosen, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabelNamaDosen, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabelExpertise, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTextFieldDosen, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTextFieldIDcard, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTextFieldNidn, javax.swing.GroupLayout.Alignment.LEADING))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabelNamaDosen)
                .addGap(3, 3, 3)
                .addComponent(jTextFieldDosen, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabelIDcarddosen)
                .addGap(1, 1, 1)
                .addComponent(jTextFieldIDcard, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabelNidn)
                .addGap(2, 2, 2)
                .addComponent(jTextFieldNidn, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabelExpertise)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jComboBoxExpertise, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 46, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jButtonUpdateDosen, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jButtonTambahDosen, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jButtonHapusDosen, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jButtonCancelDosen, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(38, 38, 38))
        );

        jPanel3.setBackground(new java.awt.Color(204, 204, 255));

        jLabelPencarianDosen.setText("Pencarian");

        jTextFieldPencarianDosen.addActionListener(this::jTextFieldPencarianDosenActionPerformed);
        jTextFieldPencarianDosen.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextFieldPencarianDosenKeyReleased(evt);
            }
        });

        jTabledosen.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID Dosen", "Nama", "IDCard", "Nidn", "Expertise"
            }
        ));
        jTabledosen.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTabledosenMouseClicked(evt);
            }
        });
        jTabledosen.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTabledosenKeyReleased(evt);
            }
        });
        jScrollPane1.setViewportView(jTabledosen);

        jButtonNextDosen.setBackground(new java.awt.Color(153, 153, 153));
        jButtonNextDosen.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButtonNextDosen.setText("Next");
        jButtonNextDosen.addActionListener(this::jButtonNextDosenActionPerformed);

        jButtonPreviousDosen.setBackground(new java.awt.Color(153, 153, 153));
        jButtonPreviousDosen.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButtonPreviousDosen.setText("Previous");
        jButtonPreviousDosen.addActionListener(this::jButtonPreviousDosenActionPerformed);

        jLabelNoHalaman.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(jLabelPencarianDosen)
                        .addGap(18, 18, 18)
                        .addComponent(jTextFieldPencarianDosen, javax.swing.GroupLayout.PREFERRED_SIZE, 365, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(64, 64, 64)
                        .addComponent(jButtonPreviousDosen)
                        .addGap(48, 48, 48)
                        .addComponent(jLabelNoHalaman, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(29, 29, 29)
                        .addComponent(jButtonNextDosen)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelPencarianDosen)
                    .addComponent(jTextFieldPencarianDosen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 219, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonPreviousDosen)
                    .addComponent(jButtonNextDosen)
                    .addComponent(jLabelNoHalaman))
                .addContainerGap(12, Short.MAX_VALUE))
        );

        jButtonKembali.setBackground(new java.awt.Color(204, 204, 255));
        jButtonKembali.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButtonKembali.setText("Kembali Ke DashBoard");
        jButtonKembali.addActionListener(this::jButtonKembaliActionPerformed);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 197, Short.MAX_VALUE)
            .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel4Layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(jButtonKembali, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 51, Short.MAX_VALUE)
            .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel4Layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(jButtonKembali, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(60, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(41, 41, 41))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(458, 458, 458))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addComponent(jLabel1)
                .addGap(40, 40, 40)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(84, Short.MAX_VALUE))
        );

        jMenu3.setText("Master");

        jMenuItemDosen.setText("Form inputCourse");
        jMenuItemDosen.addActionListener(this::jMenuItemDosenActionPerformed);
        jMenu3.add(jMenuItemDosen);

        jMenuItemDashInputMahasiswa.setText("Form InputMahasiswa");
        jMenuItemDashInputMahasiswa.addActionListener(this::jMenuItemDashInputMahasiswaActionPerformed);
        jMenu3.add(jMenuItemDashInputMahasiswa);

        jMenuItemDashboard.setText("DashBoard");
        jMenuItemDashboard.addActionListener(this::jMenuItemDashboardActionPerformed);
        jMenu3.add(jMenuItemDashboard);

        jMenuBar1.add(jMenu3);

        jMenu1.setText("Transaksi");

        jMenuItemKRS.setText("Form KRS");
        jMenuItemKRS.addActionListener(this::jMenuItemKRSActionPerformed);
        jMenu1.add(jMenuItemKRS);

        jMenuBar1.add(jMenu1);

        jMenu4.setText("Exit");

        exit.setText("exit");
        exit.addActionListener(this::exitActionPerformed);
        jMenu4.add(exit);

        jMenuBar1.add(jMenu4);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButtonHapusDosenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonHapusDosenActionPerformed
     if (selectedDosen == null) {
        JOptionPane.showMessageDialog(this, "Pilih data terlebih dahulu.");
        return;
    }
     
    controller.hapus(selectedDosen.getIDdosen());

    JOptionPane.showMessageDialog(this, "Data berhasil dihapus.");

    clear();
    tampilData();
    }//GEN-LAST:event_jButtonHapusDosenActionPerformed

    private void jButtonTambahDosenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonTambahDosenActionPerformed

    controller.tambah(
            jTextFieldIDcard.getText(),
            jTextFieldDosen.getText(),
            jTextFieldNidn.getText(),
            jComboBoxExpertise.getSelectedItem().toString()
    );

    JOptionPane.showMessageDialog(this, "Data berhasil ditambahkan.");

    clear();
    tampilData();
    }//GEN-LAST:event_jButtonTambahDosenActionPerformed

    private void jButtonPreviousDosenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonPreviousDosenActionPerformed
       if (currentPage > 1) {
        currentPage--;
        tampilData();
    }
    }//GEN-LAST:event_jButtonPreviousDosenActionPerformed

    private void jButtonNextDosenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonNextDosenActionPerformed
    int totalPage = (int) Math.ceil((double) controller.count() / LIMIT);

    if (currentPage < totalPage) {
        currentPage++;
        tampilData();
    }
    }//GEN-LAST:event_jButtonNextDosenActionPerformed

    private void jTextFieldPencarianDosenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldPencarianDosenActionPerformed
     cariData();
    }//GEN-LAST:event_jTextFieldPencarianDosenActionPerformed

    private void jTextFieldDosenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldDosenActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextFieldDosenActionPerformed

    private void jComboBoxExpertiseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxExpertiseActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBoxExpertiseActionPerformed

    private void jButtonUpdateDosenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonUpdateDosenActionPerformed
    if (selectedDosen == null) {
        JOptionPane.showMessageDialog(this, "Pilih data terlebih dahulu.");
        return;
    }
    controller.update(
            selectedDosen.getIDdosen(),
            jTextFieldIDcard.getText(),
            jTextFieldDosen.getText(),
            jTextFieldNidn.getText(),
            jComboBoxExpertise.getSelectedItem().toString()
    );
    
    JOptionPane.showMessageDialog(this, "Data berhasil diubah.");
    
    clear();
    tampilData();
    }//GEN-LAST:event_jButtonUpdateDosenActionPerformed

    private void jTabledosenKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTabledosenKeyReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_jTabledosenKeyReleased

    private void jTabledosenMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTabledosenMouseClicked
    int row = jTabledosen.getSelectedRow();

    if (row == -1) {
        return;
    }

    selectedDosen = listDosen.get(row);

    jTextFieldIDcard.setText(selectedDosen.getIdCard());
    jTextFieldDosen.setText(selectedDosen.getName());
    jTextFieldNidn.setText(selectedDosen.getNidn());
    jComboBoxExpertise.setSelectedItem(selectedDosen.getExpertise());
    }//GEN-LAST:event_jTabledosenMouseClicked

    private void jTextFieldPencarianDosenKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextFieldPencarianDosenKeyReleased
         currentPage = 1;
         cariData();
    }//GEN-LAST:event_jTextFieldPencarianDosenKeyReleased

    private void jButtonCancelDosenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonCancelDosenActionPerformed
    clear();        // TODO add your handling code here:
    }//GEN-LAST:event_jButtonCancelDosenActionPerformed

    private void jMenuItemDosenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemDosenActionPerformed
        new form_Course().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jMenuItemDosenActionPerformed

    private void jMenuItemDashInputMahasiswaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemDashInputMahasiswaActionPerformed
        new form_inputMahasiswa().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jMenuItemDashInputMahasiswaActionPerformed

    private void jMenuItemDashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemDashboardActionPerformed
        new DashBoard().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jMenuItemDashboardActionPerformed

    private void jMenuItemKRSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemKRSActionPerformed
        new InputNilai().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jMenuItemKRSActionPerformed

    private void exitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exitActionPerformed
        System.exit(0);
    }//GEN-LAST:event_exitActionPerformed

    private void jButtonKembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonKembaliActionPerformed
        new DashBoard().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButtonKembaliActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem exit;
    private javax.swing.JButton jButtonCancelDosen;
    private javax.swing.JButton jButtonHapusDosen;
    private javax.swing.JButton jButtonKembali;
    private javax.swing.JButton jButtonNextDosen;
    private javax.swing.JButton jButtonPreviousDosen;
    private javax.swing.JButton jButtonTambahDosen;
    private javax.swing.JButton jButtonUpdateDosen;
    private javax.swing.JComboBox<String> jComboBoxExpertise;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabelExpertise;
    private javax.swing.JLabel jLabelIDcarddosen;
    private javax.swing.JLabel jLabelNamaDosen;
    private javax.swing.JLabel jLabelNidn;
    private javax.swing.JLabel jLabelNoHalaman;
    private javax.swing.JLabel jLabelPencarianDosen;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu3;
    private javax.swing.JMenu jMenu4;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem jMenuItemDashInputMahasiswa;
    private javax.swing.JMenuItem jMenuItemDashboard;
    private javax.swing.JMenuItem jMenuItemDosen;
    private javax.swing.JMenuItem jMenuItemKRS;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTabledosen;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextFieldDosen;
    private javax.swing.JTextField jTextFieldIDcard;
    private javax.swing.JTextField jTextFieldNidn;
    private javax.swing.JTextField jTextFieldPencarianDosen;
    // End of variables declaration//GEN-END:variables

    private void updatePageLabel() {
     jLabelNoHalaman.setText("Page: " + currentPage);
    }
    private void cariData() {

    DefaultTableModel model =
            (DefaultTableModel) jTabledosen.getModel();

    model.setRowCount(0);
    int offset = (currentPage - 1) * LIMIT;
    
    listDosen = controller.cari(
        jTextFieldPencarianDosen.getText().trim(),
        LIMIT,offset);
    for (dosen d : listDosen) {
    model.addRow(new Object[]{
            d.getIDdosen(),
            d.getName(),
            d.getIdCard(),
            d.getNidn(),
            d.getExpertise()
        });
    }
}
    
  private void tampilData() {
    DefaultTableModel model =
            (DefaultTableModel) jTabledosen.getModel();
    model.setRowCount(0);
    int offset = (currentPage - 1) * LIMIT;
    String keyword = jTextFieldPencarianDosen.getText().trim();

    if (keyword.isEmpty()) {
        listDosen = controller.page(LIMIT, offset);

    } 
    else {
        listDosen = controller.cari(keyword, LIMIT, offset);
    }

    for (dosen d : listDosen) {
        model.addRow(new Object[]{
            d.getIDdosen(),
            d.getName(),
            d.getIdCard(),
            d.getNidn(),
            d.getExpertise()
        });
    }
    updatePageLabel();
}
    private void clear() {
    
    jTextFieldIDcard.setText("");
    jTextFieldDosen.setText("");
    jTextFieldNidn.setText("");
    
    jTabledosen.clearSelection();
    jComboBoxExpertise.setSelectedIndex(0);

    selectedDosen = null;
    }
    
}
