package view;
import controller.Mahasiswa_controller;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.Mahasiswa;

public class form_inputMahasiswa extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger =
            java.util.logging.Logger.getLogger(form_inputMahasiswa.class.getName());
    
    private final Mahasiswa_controller controller = new Mahasiswa_controller();
    private List<Mahasiswa> listMahasiswa;
    private Mahasiswa selectedMahasiswa;
    private int currentPage = 1;
    private static final int LIMIT = 10;
    
    public form_inputMahasiswa() {
      initComponents();
      jComboBoxStudyProgram.removeAllItems();
      jComboBoxStudyProgram.addItem("Pendidikan Teknik Informatika ");
      jComboBoxStudyProgram.addItem("Sistem Informasi");
      jComboBoxStudyProgram.addItem("Teknologi Rekayasa Perangkat Lunak ");
      jComboBoxStudyProgram.addItem("Ilmu Komputer");
      
      tampilData();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabelNamaMahasiswa = new javax.swing.JLabel();
        jLabelIDcardMahasiswa = new javax.swing.JLabel();
        jLabelNIM = new javax.swing.JLabel();
        jLabelStudyProgram = new javax.swing.JLabel();
        jButtonTambahDosen = new javax.swing.JButton();
        jButtonUpdateDosen = new javax.swing.JButton();
        jButtonHapusDosen = new javax.swing.JButton();
        jTextFieldMahasiswa = new javax.swing.JTextField();
        jComboBoxStudyProgram = new javax.swing.JComboBox<>();
        jButtonCancelDosen = new javax.swing.JButton();
        jTextFieldIDcard = new javax.swing.JTextField();
        jTextFieldNim = new javax.swing.JTextField();
        jPanel4 = new javax.swing.JPanel();
        jLabelPencarianMahasiswa = new javax.swing.JLabel();
        jTextFieldPencarianMahasiswa = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableMahasiswa = new javax.swing.JTable();
        jButtonNextDosen = new javax.swing.JButton();
        jButtonPreviousDosen = new javax.swing.JButton();
        jLabelNoHalaman = new javax.swing.JLabel();
        jButtonKembali = new javax.swing.JButton();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu3 = new javax.swing.JMenu();
        jMenuItemDosen = new javax.swing.JMenuItem();
        jMenuItemDashBoard = new javax.swing.JMenuItem();
        jMenuItemCourse = new javax.swing.JMenuItem();
        jMenu1 = new javax.swing.JMenu();
        jMenuItemKRS = new javax.swing.JMenuItem();
        jMenu4 = new javax.swing.JMenu();
        exit = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("Form Mahasiswa");

        jPanel3.setBackground(new java.awt.Color(204, 204, 255));
        jPanel3.setForeground(new java.awt.Color(255, 51, 51));

        jLabelNamaMahasiswa.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelNamaMahasiswa.setText("Nama ");

        jLabelIDcardMahasiswa.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelIDcardMahasiswa.setText("IDCard");

        jLabelNIM.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelNIM.setText("Nim");

        jLabelStudyProgram.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelStudyProgram.setText("studyProgram");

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

        jTextFieldMahasiswa.addActionListener(this::jTextFieldMahasiswaActionPerformed);

        jComboBoxStudyProgram.addActionListener(this::jComboBoxStudyProgramActionPerformed);

        jButtonCancelDosen.setBackground(new java.awt.Color(255, 204, 0));
        jButtonCancelDosen.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButtonCancelDosen.setText("CANCEL");
        jButtonCancelDosen.addActionListener(this::jButtonCancelDosenActionPerformed);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jButtonTambahDosen, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButtonUpdateDosen, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButtonHapusDosen, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButtonCancelDosen, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 17, Short.MAX_VALUE))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabelNIM)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jComboBoxStudyProgram, 0, 413, Short.MAX_VALUE)
                            .addComponent(jLabelIDcardMahasiswa, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabelNamaMahasiswa, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabelStudyProgram, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTextFieldMahasiswa, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTextFieldIDcard, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTextFieldNim, javax.swing.GroupLayout.Alignment.LEADING))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabelNamaMahasiswa)
                .addGap(3, 3, 3)
                .addComponent(jTextFieldMahasiswa, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabelIDcardMahasiswa)
                .addGap(1, 1, 1)
                .addComponent(jTextFieldIDcard, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabelNIM)
                .addGap(2, 2, 2)
                .addComponent(jTextFieldNim, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabelStudyProgram)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jComboBoxStudyProgram, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 46, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jButtonUpdateDosen, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jButtonTambahDosen, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jButtonHapusDosen, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jButtonCancelDosen, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(38, 38, 38))
        );

        jPanel4.setBackground(new java.awt.Color(204, 204, 255));

        jLabelPencarianMahasiswa.setText("Pencarian");

        jTextFieldPencarianMahasiswa.addActionListener(this::jTextFieldPencarianMahasiswaActionPerformed);
        jTextFieldPencarianMahasiswa.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextFieldPencarianMahasiswaKeyReleased(evt);
            }
        });

        jTableMahasiswa.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "IDStudens", "Nama", "IDCard", "NIM", "studyProgram"
            }
        ));
        jTableMahasiswa.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableMahasiswaMouseClicked(evt);
            }
        });
        jTableMahasiswa.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTableMahasiswaKeyReleased(evt);
            }
        });
        jScrollPane1.setViewportView(jTableMahasiswa);

        jButtonNextDosen.setBackground(new java.awt.Color(153, 153, 153));
        jButtonNextDosen.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButtonNextDosen.setText("Next");
        jButtonNextDosen.addActionListener(this::jButtonNextDosenActionPerformed);

        jButtonPreviousDosen.setBackground(new java.awt.Color(153, 153, 153));
        jButtonPreviousDosen.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButtonPreviousDosen.setText("Previous");
        jButtonPreviousDosen.addActionListener(this::jButtonPreviousDosenActionPerformed);

        jLabelNoHalaman.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 504, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabelPencarianMahasiswa)
                                .addGap(18, 18, 18)
                                .addComponent(jTextFieldPencarianMahasiswa, javax.swing.GroupLayout.PREFERRED_SIZE, 365, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(100, 100, 100)
                        .addComponent(jButtonPreviousDosen)
                        .addGap(53, 53, 53)
                        .addComponent(jLabelNoHalaman, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(41, 41, 41)
                        .addComponent(jButtonNextDosen)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelPencarianMahasiswa)
                    .addComponent(jTextFieldPencarianMahasiswa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 219, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonPreviousDosen)
                    .addComponent(jButtonNextDosen)
                    .addComponent(jLabelNoHalaman))
                .addContainerGap(12, Short.MAX_VALUE))
        );

        jButtonKembali.setBackground(new java.awt.Color(204, 204, 255));
        jButtonKembali.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButtonKembali.setText("Kembali Ke DashBoard");
        jButtonKembali.addActionListener(this::jButtonKembaliActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(450, 450, 450)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(53, 53, 53)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(27, 27, 27))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jButtonKembali, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButtonKembali, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(53, Short.MAX_VALUE))
        );

        jMenu3.setText("Master");

        jMenuItemDosen.setText("Form inputDosen");
        jMenuItemDosen.addActionListener(this::jMenuItemDosenActionPerformed);
        jMenu3.add(jMenuItemDosen);

        jMenuItemDashBoard.setText("DashBoard");
        jMenuItemDashBoard.addActionListener(this::jMenuItemDashBoardActionPerformed);
        jMenu3.add(jMenuItemDashBoard);

        jMenuItemCourse.setText("Form InputCourse");
        jMenuItemCourse.addActionListener(this::jMenuItemCourseActionPerformed);
        jMenu3.add(jMenuItemCourse);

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
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButtonTambahDosenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonTambahDosenActionPerformed
    controller.tambah(
            jTextFieldIDcard.getText(),
            jTextFieldMahasiswa.getText(),
            jTextFieldNim.getText(),
            jComboBoxStudyProgram.getSelectedItem().toString()
    );

    JOptionPane.showMessageDialog(this, "Data berhasil ditambahkan.");

    clear();
    tampilData();
    }//GEN-LAST:event_jButtonTambahDosenActionPerformed

    private void jButtonUpdateDosenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonUpdateDosenActionPerformed
    if (selectedMahasiswa == null) {
        JOptionPane.showMessageDialog(this, "Pilih data terlebih dahulu.");
        return;
    }
    controller.update(
            selectedMahasiswa.getIDMahasiswa(),
            jTextFieldIDcard.getText(),
            jTextFieldMahasiswa.getText(),
            jTextFieldNim.getText(),
            jComboBoxStudyProgram.getSelectedItem().toString()
    );
    
    JOptionPane.showMessageDialog(this, "Data berhasil diubah.");
    
    clear();
    tampilData();
    }//GEN-LAST:event_jButtonUpdateDosenActionPerformed

    private void jButtonHapusDosenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonHapusDosenActionPerformed
    if (selectedMahasiswa == null) {
        JOptionPane.showMessageDialog(this, "Pilih data terlebih dahulu.");
        return;
    }
     
    controller.hapus(selectedMahasiswa.getIDMahasiswa());

    JOptionPane.showMessageDialog(this, "Data berhasil dihapus.");

    clear();
    tampilData();
    }//GEN-LAST:event_jButtonHapusDosenActionPerformed

    private void jTextFieldMahasiswaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldMahasiswaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextFieldMahasiswaActionPerformed

    private void jComboBoxStudyProgramActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxStudyProgramActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBoxStudyProgramActionPerformed

    private void jButtonCancelDosenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonCancelDosenActionPerformed
    clear();
    }//GEN-LAST:event_jButtonCancelDosenActionPerformed

    private void jTextFieldPencarianMahasiswaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldPencarianMahasiswaActionPerformed
    cariData();
    }//GEN-LAST:event_jTextFieldPencarianMahasiswaActionPerformed

    private void jTextFieldPencarianMahasiswaKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextFieldPencarianMahasiswaKeyReleased
    currentPage = 1;
    cariData();
    }//GEN-LAST:event_jTextFieldPencarianMahasiswaKeyReleased

    private void jTableMahasiswaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableMahasiswaMouseClicked
    int row = jTableMahasiswa.getSelectedRow();

    if (row == -1) {
        return;
    }

    selectedMahasiswa = listMahasiswa.get(row);

    jTextFieldIDcard.setText(selectedMahasiswa.getIdCard());
    jTextFieldMahasiswa.setText(selectedMahasiswa.getName());
    jTextFieldNim.setText(selectedMahasiswa.getNim());
    jComboBoxStudyProgram.setSelectedItem(selectedMahasiswa.getStudyProgram());
    }//GEN-LAST:event_jTableMahasiswaMouseClicked

    private void jTableMahasiswaKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTableMahasiswaKeyReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_jTableMahasiswaKeyReleased

    private void jButtonNextDosenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonNextDosenActionPerformed
    int totalPage = (int) Math.ceil((double) controller.count() / LIMIT);

    if (currentPage < totalPage) {
        currentPage++;
        tampilData();
    }
    }//GEN-LAST:event_jButtonNextDosenActionPerformed

    private void jButtonPreviousDosenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonPreviousDosenActionPerformed
     if (currentPage > 1) {
      currentPage--;
      tampilData();
     }  
    }//GEN-LAST:event_jButtonPreviousDosenActionPerformed

    private void jButtonKembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonKembaliActionPerformed
       new DashBoard().setVisible(true);
       this.dispose();
    }//GEN-LAST:event_jButtonKembaliActionPerformed

    private void jMenuItemDosenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemDosenActionPerformed
        new form_inputDosen().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jMenuItemDosenActionPerformed

    private void jMenuItemDashBoardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemDashBoardActionPerformed
        new DashBoard().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jMenuItemDashBoardActionPerformed

    private void jMenuItemCourseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemCourseActionPerformed
        new form_Course().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jMenuItemCourseActionPerformed

    private void jMenuItemKRSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemKRSActionPerformed
        new InputNilai().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jMenuItemKRSActionPerformed

    private void exitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exitActionPerformed
        System.exit(0);
    }//GEN-LAST:event_exitActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem exit;
    private javax.swing.JButton jButtonCancelDosen;
    private javax.swing.JButton jButtonHapusDosen;
    private javax.swing.JButton jButtonKembali;
    private javax.swing.JButton jButtonNextDosen;
    private javax.swing.JButton jButtonPreviousDosen;
    private javax.swing.JButton jButtonTambahDosen;
    private javax.swing.JButton jButtonUpdateDosen;
    private javax.swing.JComboBox<String> jComboBoxStudyProgram;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabelIDcardMahasiswa;
    private javax.swing.JLabel jLabelNIM;
    private javax.swing.JLabel jLabelNamaMahasiswa;
    private javax.swing.JLabel jLabelNoHalaman;
    private javax.swing.JLabel jLabelPencarianMahasiswa;
    private javax.swing.JLabel jLabelStudyProgram;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu3;
    private javax.swing.JMenu jMenu4;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem jMenuItemCourse;
    private javax.swing.JMenuItem jMenuItemDashBoard;
    private javax.swing.JMenuItem jMenuItemDosen;
    private javax.swing.JMenuItem jMenuItemKRS;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTableMahasiswa;
    private javax.swing.JTextField jTextFieldIDcard;
    private javax.swing.JTextField jTextFieldMahasiswa;
    private javax.swing.JTextField jTextFieldNim;
    private javax.swing.JTextField jTextFieldPencarianMahasiswa;
    // End of variables declaration//GEN-END:variables

    private void updatePageLabel() {
     jLabelNoHalaman.setText("Page: " + currentPage);
    }
    private void cariData() {

    DefaultTableModel model =
            (DefaultTableModel) jTableMahasiswa.getModel();

    model.setRowCount(0);
    int offset = (currentPage - 1) * LIMIT;
    
    listMahasiswa = controller.cari(
        jTextFieldPencarianMahasiswa.getText().trim(),
        LIMIT,offset);
    for (Mahasiswa d : listMahasiswa) {
    model.addRow(new Object[]{
            d.getIDMahasiswa(),
            d.getName(),
            d.getIdCard(),
            d.getNim(),
            d.getStudyProgram()
            });
        }
    }
    
    private void tampilData() {
    DefaultTableModel model =
            (DefaultTableModel) jTableMahasiswa.getModel();
    model.setRowCount(0);
    int offset = (currentPage - 1) * LIMIT;
    String keyword = jTextFieldPencarianMahasiswa.getText().trim();

    if (keyword.isEmpty()) {
        listMahasiswa = controller.page(LIMIT, offset);
    } 
    else {
        listMahasiswa = controller.cari(keyword, LIMIT, offset);
    }

    for (Mahasiswa d : listMahasiswa) {
        model.addRow(new Object[]{
            d.getIDMahasiswa(),
            d.getName(),
            d.getIdCard(),
            d.getNim(),
            d.getStudyProgram()
            });
        }
    updatePageLabel();
    }
    private void clear() {
    
    jTextFieldIDcard.setText("");
    jTextFieldMahasiswa.setText("");
    jTextFieldNim.setText("");
    jTableMahasiswa.clearSelection();
    jComboBoxStudyProgram.setSelectedIndex(0);

    selectedMahasiswa = null;
    }

}
