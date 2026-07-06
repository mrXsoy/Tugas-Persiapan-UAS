package view;
import controller.Course_Controller;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.Course;

public class form_Course extends javax.swing.JFrame {
    
     private static final java.util.logging.Logger logger =
            java.util.logging.Logger.getLogger(form_Course.class.getName());
     
    private final Course_Controller controller = new Course_Controller();
    private List<Course> listCourses;
    private Course selectedCourse;
    private int currentPage = 1;
    private static final int LIMIT = 10;
    
    public form_Course() {
        initComponents();
        jComboBoxSemester.removeAllItems();
        jComboBoxSKS.removeAllItems();
        jComboBoxSKS.addItem("1");
        jComboBoxSKS.addItem("2");
        jComboBoxSKS.addItem("3");
        jComboBoxSemester.addItem("1");
        jComboBoxSemester.addItem("2");
        jComboBoxSemester.addItem("3");
      
        tampilData();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jList1 = new javax.swing.JList<>();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabelNamaMatakuliah = new javax.swing.JLabel();
        jLabelCODE = new javax.swing.JLabel();
        jLabelNIM = new javax.swing.JLabel();
        jLabelStudySemester = new javax.swing.JLabel();
        jButtonTambahDosen = new javax.swing.JButton();
        jButtonUpdateDosen = new javax.swing.JButton();
        jButtonHapusDosen = new javax.swing.JButton();
        jTextFieldMatakuliah = new javax.swing.JTextField();
        jComboBoxSKS = new javax.swing.JComboBox<>();
        jButtonCancelDosen = new javax.swing.JButton();
        jTextFieldCODE = new javax.swing.JTextField();
        jComboBoxSemester = new javax.swing.JComboBox<>();
        jPanel4 = new javax.swing.JPanel();
        jLabelPencarianMatakuliah = new javax.swing.JLabel();
        jTextFieldPencarianMatakuliah = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTableCourses = new javax.swing.JTable();
        jButtonNextDosen = new javax.swing.JButton();
        jButtonPreviousDosen = new javax.swing.JButton();
        jLabelNoHalaman = new javax.swing.JLabel();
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

        jList1.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane1.setViewportView(jList1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setText("Form Matakuliah");

        jPanel3.setBackground(new java.awt.Color(204, 204, 255));
        jPanel3.setForeground(new java.awt.Color(255, 51, 51));

        jLabelNamaMatakuliah.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelNamaMatakuliah.setText("Nama  Matakuliah");

        jLabelCODE.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelCODE.setText("CODE");

        jLabelNIM.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelNIM.setText("SKS ");

        jLabelStudySemester.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelStudySemester.setText("Semester");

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

        jTextFieldMatakuliah.addActionListener(this::jTextFieldMatakuliahActionPerformed);

        jComboBoxSKS.addActionListener(this::jComboBoxSKSActionPerformed);

        jButtonCancelDosen.setBackground(new java.awt.Color(255, 204, 0));
        jButtonCancelDosen.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButtonCancelDosen.setText("CANCEL");
        jButtonCancelDosen.addActionListener(this::jButtonCancelDosenActionPerformed);

        jComboBoxSemester.addActionListener(this::jComboBoxSemesterActionPerformed);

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
                    .addComponent(jLabelNIM)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(jComboBoxSKS, 0, 413, Short.MAX_VALUE)
                        .addComponent(jLabelCODE, javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabelNamaMatakuliah, javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabelStudySemester, javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jTextFieldMatakuliah, javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jTextFieldCODE, javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jComboBoxSemester, javax.swing.GroupLayout.Alignment.LEADING, 0, 413, Short.MAX_VALUE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabelNamaMatakuliah)
                .addGap(3, 3, 3)
                .addComponent(jTextFieldMatakuliah, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabelCODE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTextFieldCODE, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabelNIM)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jComboBoxSKS, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addComponent(jLabelStudySemester)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jComboBoxSemester, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 41, Short.MAX_VALUE)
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

        jLabelPencarianMatakuliah.setText("Pencarian");

        jTextFieldPencarianMatakuliah.addActionListener(this::jTextFieldPencarianMatakuliahActionPerformed);
        jTextFieldPencarianMatakuliah.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextFieldPencarianMatakuliahKeyReleased(evt);
            }
        });

        jTableCourses.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "CourseID", "Nama Matakuliah", "CODE", "SKS", "Semester"
            }
        ));
        jTableCourses.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableCoursesMouseClicked(evt);
            }
        });
        jTableCourses.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTableCoursesKeyReleased(evt);
            }
        });
        jScrollPane2.setViewportView(jTableCourses);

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
                        .addGap(100, 100, 100)
                        .addComponent(jButtonPreviousDosen)
                        .addGap(53, 53, 53)
                        .addComponent(jLabelNoHalaman, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(41, 41, 41)
                        .addComponent(jButtonNextDosen))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 504, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabelPencarianMatakuliah)
                                .addGap(18, 18, 18)
                                .addComponent(jTextFieldPencarianMatakuliah, javax.swing.GroupLayout.PREFERRED_SIZE, 365, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(13, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelPencarianMatakuliah)
                    .addComponent(jTextFieldPencarianMatakuliah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 219, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                .addGap(27, 27, 27)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButtonKembali, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(15, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(422, 422, 422))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButtonKembali, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(175, Short.MAX_VALUE))
        );

        jMenu3.setText("Master");

        jMenuItemDosen.setText("Form inputDosen");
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
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButtonTambahDosenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonTambahDosenActionPerformed
        controller.tambah(
          jTextFieldMatakuliah.getText(),
          jTextFieldCODE.getText(),
          Integer.parseInt(jComboBoxSKS.getSelectedItem().toString()),
          Integer.parseInt(jComboBoxSemester.getSelectedItem().toString())
        );

    JOptionPane.showMessageDialog(this, "Data berhasil ditambahkan.");

    clear();
    tampilData();
    }//GEN-LAST:event_jButtonTambahDosenActionPerformed

    private void jButtonUpdateDosenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonUpdateDosenActionPerformed
        if (selectedCourse == null) {
        JOptionPane.showMessageDialog(this, "Pilih data terlebih dahulu.");
    return;
        }

        controller.update(
        selectedCourse.getCourseID(),
        jTextFieldMatakuliah.getText(),
        jTextFieldCODE.getText(),
        Integer.parseInt(jComboBoxSKS.getSelectedItem().toString()),
        Integer.parseInt(jComboBoxSemester.getSelectedItem().toString())
        );

        JOptionPane.showMessageDialog(this, "Data berhasil diubah.");

        clear();
        tampilData();
    }//GEN-LAST:event_jButtonUpdateDosenActionPerformed

    private void jButtonHapusDosenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonHapusDosenActionPerformed
        if (selectedCourse == null) {
            JOptionPane.showMessageDialog(this, "Pilih data terlebih dahulu.");
            return;
        }

        controller.hapus(selectedCourse.getCourseID());
        JOptionPane.showMessageDialog(this, "Data berhasil dihapus.");

        clear();
        tampilData();
    }//GEN-LAST:event_jButtonHapusDosenActionPerformed

    private void jTextFieldMatakuliahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldMatakuliahActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextFieldMatakuliahActionPerformed

    private void jComboBoxSKSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxSKSActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBoxSKSActionPerformed

    private void jButtonCancelDosenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonCancelDosenActionPerformed
        clear();
    }//GEN-LAST:event_jButtonCancelDosenActionPerformed

    private void jTextFieldPencarianMatakuliahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldPencarianMatakuliahActionPerformed
        cariData();
    }//GEN-LAST:event_jTextFieldPencarianMatakuliahActionPerformed

    private void jTextFieldPencarianMatakuliahKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextFieldPencarianMatakuliahKeyReleased
        currentPage = 1;
        cariData();
    }//GEN-LAST:event_jTextFieldPencarianMatakuliahKeyReleased

    private void jTableCoursesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableCoursesMouseClicked
        int row = jTableCourses.getSelectedRow();

        if (row == -1) {
            return;
        }

        selectedCourse = listCourses.get(row);

        jTextFieldMatakuliah.setText(selectedCourse.getCourseName());
        jTextFieldCODE.setText(selectedCourse.getCode());
        jComboBoxSemester.setSelectedItem(selectedCourse.getSemester());
        jComboBoxSKS.setSelectedItem(selectedCourse.getSKS());
    }//GEN-LAST:event_jTableCoursesMouseClicked

    private void jTableCoursesKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTableCoursesKeyReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_jTableCoursesKeyReleased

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

    private void jComboBoxSemesterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxSemesterActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBoxSemesterActionPerformed

    private void jMenuItemDosenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemDosenActionPerformed
        new form_inputDosen().setVisible(true);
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
    private javax.swing.JComboBox<String> jComboBoxSKS;
    private javax.swing.JComboBox<String> jComboBoxSemester;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabelCODE;
    private javax.swing.JLabel jLabelNIM;
    private javax.swing.JLabel jLabelNamaMatakuliah;
    private javax.swing.JLabel jLabelNoHalaman;
    private javax.swing.JLabel jLabelPencarianMatakuliah;
    private javax.swing.JLabel jLabelStudySemester;
    private javax.swing.JList<String> jList1;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu3;
    private javax.swing.JMenu jMenu4;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem jMenuItemDashInputMahasiswa;
    private javax.swing.JMenuItem jMenuItemDashboard;
    private javax.swing.JMenuItem jMenuItemDosen;
    private javax.swing.JMenuItem jMenuItemKRS;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTableCourses;
    private javax.swing.JTextField jTextFieldCODE;
    private javax.swing.JTextField jTextFieldMatakuliah;
    private javax.swing.JTextField jTextFieldPencarianMatakuliah;
    // End of variables declaration//GEN-END:variables

private void updatePageLabel() {
    jLabelNoHalaman.setText("Page: " + currentPage);
}

private void cariData() {

    DefaultTableModel model =
            (DefaultTableModel) jTableCourses.getModel();

    model.setRowCount(0);

    int offset = (currentPage - 1) * LIMIT;

    listCourses = controller.cari(
            jTextFieldPencarianMatakuliah.getText().trim(),
            LIMIT,
            offset
    );

    for (Course c : listCourses) {
        model.addRow(new Object[]{
            c.getCourseID(),
            c.getCourseName(),
            c.getCode(),
            c.getSKS(),
            c.getSemester()
        });
    }

    updatePageLabel();
}

private void tampilData() {

    DefaultTableModel model =
            (DefaultTableModel) jTableCourses.getModel();

    model.setRowCount(0);

    int offset = (currentPage - 1) * LIMIT;
    String keyword = jTextFieldPencarianMatakuliah.getText().trim();

    if (keyword.isEmpty()) {
        listCourses = controller.page(LIMIT, offset);
    } else {
        listCourses = controller.cari(keyword, LIMIT, offset);
    }

    for (Course c : listCourses) {
        model.addRow(new Object[]{
            c.getCourseID(),
            c.getCourseName(),
            c.getCode(),
            c.getSKS(),
            c.getSemester()
        });
    }

    updatePageLabel();
}

private void clear() {
    jTextFieldMatakuliah.setText("");
    jTextFieldCODE.setText("");
    jComboBoxSemester.setSelectedIndex(0);
    jComboBoxSKS.setSelectedIndex(0);
    jTableCourses.clearSelection();

    selectedCourse = null;
}
}
