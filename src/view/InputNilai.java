package view;
import DAO.CourseDAO;
import DAO.MahasiswaDAO;
import DAO.dosenDAO;
import controller.KRS_controller;
import java.util.List;
import model.Course;
import model.KRS;
import model.Mahasiswa;
import model.dosen;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

    
public class InputNilai extends javax.swing.JFrame {
    private static final java.util.logging.Logger logger =
        java.util.logging.Logger.getLogger(InputNilai.class.getName());
        private final KRS_controller controller = new KRS_controller();
        
        private final MahasiswaDAO mahasiswaDAO = new MahasiswaDAO();
        private final CourseDAO courseDAO = new CourseDAO();
        private final dosenDAO dosenDAO = new dosenDAO();
        
        private DefaultComboBoxModel<Mahasiswa> modelMahasiswa = new DefaultComboBoxModel<>();
        private DefaultComboBoxModel<Course> modelCourse = new DefaultComboBoxModel<>();
        private DefaultComboBoxModel<dosen> modelDosen = new DefaultComboBoxModel<>();
        
        
        private List<KRS> listKRS;
        private int currentPage = 1;
        private static final int LIMIT = 10;
        private Mahasiswa selectedMahasiswa;
        private Course selectedCourse;
        private dosen selectedDosen;

        private KRS selectedKRS;
    
    public InputNilai() {

        initComponents();
        jComboBoxMahasiswa.setModel(modelMahasiswa);
        jComboBoxCourse.setModel(modelCourse);
        jComboBoxDosen.setModel(modelDosen);
        jComboBoxSemester.addItem("1");
        jComboBoxSemester.addItem("2");
        jComboBoxSemester.addItem("3");
        loadMahasiswa();
        loadCourse();
        loadDosen();
        tampilData();
        updatePageLabel();
        clear();
        initNilaiListener();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane2 = new javax.swing.JScrollPane();
        jEditorPane1 = new javax.swing.JEditorPane();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabelNama = new javax.swing.JLabel();
        jLabelNIM = new javax.swing.JLabel();
        jLabelTitikNIM = new javax.swing.JLabel();
        jLabelProdi = new javax.swing.JLabel();
        jLabelTitikProdi = new javax.swing.JLabel();
        jLabelNIM2 = new javax.swing.JLabel();
        jLabelprodi2 = new javax.swing.JLabel();
        jLabelJudul2 = new javax.swing.JLabel();
        jComboBoxMahasiswa = new javax.swing.JComboBox<>();
        jPanel3 = new javax.swing.JPanel();
        jLabelMatakuliah = new javax.swing.JLabel();
        jLabelKODE = new javax.swing.JLabel();
        jLabelTitikKode = new javax.swing.JLabel();
        jLabelCode = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabelTitilSKS = new javax.swing.JLabel();
        jLabelSKS = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jTextFieldNilai = new javax.swing.JTextField();
        jTextFieldNilai2 = new javax.swing.JTextField();
        jTextFieldNilai3 = new javax.swing.JTextField();
        jLabelSemester = new javax.swing.JLabel();
        jLabelNilai_Huruf = new javax.swing.JLabel();
        jLabelTitikNilaiHuruf = new javax.swing.JLabel();
        jLabelhuruf1 = new javax.swing.JLabel();
        jButtonTambah = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabelidCard = new javax.swing.JLabel();
        jLabelnidn = new javax.swing.JLabel();
        jLabelexpertise = new javax.swing.JLabel();
        jButtonHapus = new javax.swing.JButton();
        jButtonUpdate = new javax.swing.JButton();
        jButtonCancel = new javax.swing.JButton();
        jLabelScore = new javax.swing.JLabel();
        jLabelJudul3 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabelGrade = new javax.swing.JLabel();
        jComboBoxCourse = new javax.swing.JComboBox<>();
        jComboBoxDosen = new javax.swing.JComboBox<>();
        jComboBoxSemester = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTableKRS = new javax.swing.JTable();
        jLabel16 = new javax.swing.JLabel();
        jTextFieldpencarian = new javax.swing.JTextField();
        jButtonPreviousKRS = new javax.swing.JButton();
        jLabelNoHalaman = new javax.swing.JLabel();
        jButtonNextKRS = new javax.swing.JButton();
        jButtonKembali = new javax.swing.JButton();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu3 = new javax.swing.JMenu();
        jMenuItemDosen = new javax.swing.JMenuItem();
        jMenuItemDashBoard = new javax.swing.JMenuItem();
        jMenuItemCourse = new javax.swing.JMenuItem();
        jMenuItemDashboard = new javax.swing.JMenuItem();
        jMenu1 = new javax.swing.JMenu();
        jMenu4 = new javax.swing.JMenu();
        exit = new javax.swing.JMenuItem();

        jScrollPane2.setViewportView(jEditorPane1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jPanel2.setBackground(new java.awt.Color(204, 204, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabelNama.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelNama.setText("Nama ");

        jLabelNIM.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelNIM.setText("NIM");

        jLabelTitikNIM.setText(":");

        jLabelProdi.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelProdi.setText("Prodi");

        jLabelTitikProdi.setText(":");

        jLabelNIM2.setText("jLabel2");

        jLabelprodi2.setText("jLabel3");

        jLabelJudul2.setFont(new java.awt.Font("Segoe UI Light", 1, 14)); // NOI18N
        jLabelJudul2.setText("identitas Mahasiswa");

        jComboBoxMahasiswa.setModel(modelMahasiswa);
        jComboBoxMahasiswa.addActionListener(this::jComboBoxMahasiswaActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jComboBoxMahasiswa, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabelNama)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabelNIM)
                                    .addComponent(jLabelProdi))
                                .addGap(13, 13, 13)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabelTitikProdi, javax.swing.GroupLayout.DEFAULT_SIZE, 17, Short.MAX_VALUE)
                                    .addComponent(jLabelTitikNIM, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabelprodi2)
                                    .addComponent(jLabelNIM2)))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(72, 72, 72)
                                .addComponent(jLabelJudul2)))
                        .addGap(0, 83, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabelJudul2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 18, Short.MAX_VALUE)
                .addComponent(jLabelNama)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jComboBoxMahasiswa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelNIM2)
                    .addComponent(jLabelTitikNIM)
                    .addComponent(jLabelNIM))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelprodi2, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelProdi)
                    .addComponent(jLabelTitikProdi))
                .addGap(16, 16, 16))
        );

        jPanel3.setBackground(new java.awt.Color(204, 204, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabelMatakuliah.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelMatakuliah.setText("Course");

        jLabelKODE.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelKODE.setText("CODE");

        jLabelTitikKode.setText(":");

        jLabelCode.setText("jLabel1");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("SKS");

        jLabelTitilSKS.setText(":");

        jLabelSKS.setText("jLabel2");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setText("Nilai");

        jTextFieldNilai.setBackground(new java.awt.Color(204, 255, 255));
        jTextFieldNilai.addActionListener(this::jTextFieldNilaiActionPerformed);

        jTextFieldNilai2.setBackground(new java.awt.Color(204, 255, 255));
        jTextFieldNilai2.addActionListener(this::jTextFieldNilai2ActionPerformed);

        jTextFieldNilai3.setBackground(new java.awt.Color(204, 255, 255));
        jTextFieldNilai3.addActionListener(this::jTextFieldNilai3ActionPerformed);

        jLabelSemester.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelSemester.setText("Semester");

        jLabelNilai_Huruf.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelNilai_Huruf.setText("Score");

        jLabelTitikNilaiHuruf.setText(":");

        jButtonTambah.setBackground(new java.awt.Color(204, 255, 204));
        jButtonTambah.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButtonTambah.setText("Tambah");
        jButtonTambah.addActionListener(this::jButtonTambahActionPerformed);

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setText("Dosen Pengempu");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel6.setText("idCard");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel7.setText("nidn");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel8.setText("expertise");

        jLabel9.setText(":");

        jLabel10.setText(":");

        jLabel11.setText(":");

        jLabelidCard.setText("jLabel12");

        jLabelnidn.setText("jLabel13");

        jLabelexpertise.setText("jLabel14");

        jButtonHapus.setBackground(new java.awt.Color(204, 255, 204));
        jButtonHapus.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButtonHapus.setText("Hapus");
        jButtonHapus.addActionListener(this::jButtonHapusActionPerformed);

        jButtonUpdate.setBackground(new java.awt.Color(204, 255, 204));
        jButtonUpdate.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButtonUpdate.setText("Update");
        jButtonUpdate.addActionListener(this::jButtonUpdateActionPerformed);

        jButtonCancel.setBackground(new java.awt.Color(204, 255, 204));
        jButtonCancel.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButtonCancel.setText("Cancel");
        jButtonCancel.addActionListener(this::jButtonCancelActionPerformed);

        jLabelScore.setText("jLabel15");

        jLabelJudul3.setFont(new java.awt.Font("Segoe UI Light", 1, 18)); // NOI18N
        jLabelJudul3.setText("KRS");

        jLabel17.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel17.setText("Grade");

        jLabel18.setText(":");

        jLabelGrade.setText("jLabel19");

        jComboBoxCourse.setModel(modelCourse);
        jComboBoxCourse.addActionListener(this::jComboBoxCourseActionPerformed);

        jComboBoxDosen.setModel(modelDosen);
        jComboBoxDosen.addActionListener(this::jComboBoxDosenActionPerformed);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(231, 231, 231)
                .addComponent(jLabelJudul3)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel6)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel9)
                                .addGap(18, 18, 18)
                                .addComponent(jLabelidCard))
                            .addComponent(jLabel4)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabelKODE)
                                    .addComponent(jLabel1))
                                .addGap(24, 24, 24)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabelTitilSKS, javax.swing.GroupLayout.DEFAULT_SIZE, 12, Short.MAX_VALUE)
                                    .addComponent(jLabel5)
                                    .addComponent(jLabelTitikKode, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabelCode)
                                    .addComponent(jLabelSKS)))
                            .addComponent(jLabelSemester)
                            .addComponent(jLabelMatakuliah)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel7)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel10)
                                .addGap(18, 18, 18)
                                .addComponent(jLabelnidn))
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel8)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabelexpertise))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(477, 477, 477)
                                .addComponent(jLabelhuruf1))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jTextFieldNilai, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jTextFieldNilai2, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jTextFieldNilai3, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addContainerGap(14, Short.MAX_VALUE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jButtonTambah)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabelNilai_Huruf)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jLabelTitikNilaiHuruf, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabelScore)))
                        .addGap(37, 37, 37)
                        .addComponent(jButtonHapus)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButtonUpdate)
                        .addGap(33, 33, 33)
                        .addComponent(jButtonCancel)
                        .addGap(53, 53, 53))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel17)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabelGrade, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jComboBoxCourse, 0, 447, Short.MAX_VALUE)
                            .addComponent(jComboBoxDosen, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jComboBoxSemester, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabelJudul3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabelMatakuliah)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(136, 136, 136)
                        .addComponent(jLabelhuruf1))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jComboBoxCourse, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabelKODE)
                            .addComponent(jLabelTitikKode)
                            .addComponent(jLabelCode))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(jLabelTitilSKS)
                            .addComponent(jLabelSKS))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jComboBoxDosen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel9)
                            .addComponent(jLabelidCard))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(jLabel10)
                            .addComponent(jLabelnidn))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel11)
                            .addComponent(jLabelexpertise))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextFieldNilai, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextFieldNilai2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextFieldNilai3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabelSemester))
                    .addComponent(jLabel6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jComboBoxSemester, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 18, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelNilai_Huruf)
                    .addComponent(jLabelTitikNilaiHuruf)
                    .addComponent(jLabelScore))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel17)
                    .addComponent(jLabel18)
                    .addComponent(jLabelGrade))
                .addGap(27, 27, 27)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonTambah)
                    .addComponent(jButtonHapus)
                    .addComponent(jButtonUpdate)
                    .addComponent(jButtonCancel))
                .addContainerGap(62, Short.MAX_VALUE))
        );

        jLabel2.setFont(new java.awt.Font("Segoe UI Light", 1, 24)); // NOI18N
        jLabel2.setText("Form Input Nilai");

        jTableKRS.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "IDKrs", "Code", "NIM", "nidn", "semester", "score", "grade"
            }
        ));
        jTableKRS.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableKRSMouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(jTableKRS);

        jLabel16.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel16.setText("Pencarian");

        jTextFieldpencarian.addActionListener(this::jTextFieldpencarianActionPerformed);
        jTextFieldpencarian.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextFieldpencarianKeyReleased(evt);
            }
        });

        jButtonPreviousKRS.setBackground(new java.awt.Color(153, 153, 153));
        jButtonPreviousKRS.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButtonPreviousKRS.setText("Previous");
        jButtonPreviousKRS.addActionListener(this::jButtonPreviousKRSActionPerformed);

        jLabelNoHalaman.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        jButtonNextKRS.setBackground(new java.awt.Color(153, 153, 153));
        jButtonNextKRS.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButtonNextKRS.setText("Next");
        jButtonNextKRS.addActionListener(this::jButtonNextKRSActionPerformed);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane3)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jLabel16)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextFieldpencarian, javax.swing.GroupLayout.PREFERRED_SIZE, 459, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(86, 86, 86)
                        .addComponent(jButtonPreviousKRS, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(26, 26, 26)
                        .addComponent(jLabelNoHalaman, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButtonNextKRS, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 101, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel16)
                        .addComponent(jTextFieldpencarian, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jButtonPreviousKRS))
                    .addComponent(jButtonNextKRS)
                    .addComponent(jLabelNoHalaman, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 494, Short.MAX_VALUE)
                .addContainerGap())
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
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(46, 46, 46))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jButtonKembali, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)))
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(34, 34, 34))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(444, 444, 444))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButtonKembali, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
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

        jMenuItemDashboard.setText("DashBoard");
        jMenuItemDashboard.addActionListener(this::jMenuItemDashboardActionPerformed);
        jMenu3.add(jMenuItemDashboard);

        jMenuBar1.add(jMenu3);

        jMenu1.setText("Transaksi");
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
                .addGap(26, 26, 26)
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jTextFieldpencarianActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldpencarianActionPerformed
        cariData();
    }//GEN-LAST:event_jTextFieldpencarianActionPerformed

    private void jButtonNextKRSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonNextKRSActionPerformed
        int totalPage = (int) Math.ceil((double) controller.count() / LIMIT);

        if (currentPage < totalPage) {
            currentPage++;
            tampilData();
        }
    }//GEN-LAST:event_jButtonNextKRSActionPerformed

    private void jButtonPreviousKRSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonPreviousKRSActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButtonPreviousKRSActionPerformed

    private void jButtonCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonCancelActionPerformed
    clear();
    tampilData();
    }//GEN-LAST:event_jButtonCancelActionPerformed

    private void jButtonUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonUpdateActionPerformed
    if (selectedKRS == null) {
        JOptionPane.showMessageDialog(this, "Pilih data yang akan diupdate!");
        return;
    }

    Mahasiswa mahasiswa = (Mahasiswa) jComboBoxMahasiswa.getSelectedItem();
    Course course = (Course) jComboBoxCourse.getSelectedItem();
    dosen dosen = (dosen) jComboBoxDosen.getSelectedItem();

    int semester = Integer.parseInt(
            jComboBoxSemester.getSelectedItem().toString());

    double score = Double.parseDouble(jLabelScore.getText());

    controller.update(
            selectedKRS.getKrsID(),
            mahasiswa,
            course,
            dosen,
            semester,
            score
    );

    JOptionPane.showMessageDialog(this, "Data berhasil diupdate.");

    clear();
    tampilData();
    }//GEN-LAST:event_jButtonUpdateActionPerformed

    private void jButtonHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonHapusActionPerformed
    if (selectedKRS == null) {
        JOptionPane.showMessageDialog(this, "Pilih data yang akan dihapus!");
        return;
    }

    int konfirmasi = JOptionPane.showConfirmDialog(
        this,
            "Yakin ingin menghapus data ini?",
            "Konfirmasi",
            JOptionPane.YES_NO_OPTION
    );

    if (konfirmasi == JOptionPane.YES_OPTION) {
        controller.hapus(selectedKRS.getKrsID());

        JOptionPane.showMessageDialog(this, "Data berhasil dihapus.");

        clear();
        tampilData();
    }
    }//GEN-LAST:event_jButtonHapusActionPerformed

    private void jButtonTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonTambahActionPerformed
    Mahasiswa mahasiswa = (Mahasiswa) jComboBoxMahasiswa.getSelectedItem();
    Course course = (Course) jComboBoxCourse.getSelectedItem();
    dosen dosen = (dosen) jComboBoxDosen.getSelectedItem();
    if (mahasiswa == null || course == null || dosen == null) {
        JOptionPane.showMessageDialog(this, "Lengkapi data terlebih dahulu!");
        return;
        }
    int semester = Integer.parseInt(
            jComboBoxSemester.getSelectedItem().toString());
    double score = Double.parseDouble(jLabelScore.getText());
    controller.tambah(
            mahasiswa,
            course,
            dosen,
            semester,
            score
    );
    JOptionPane.showMessageDialog(this, "Data berhasil ditambahkan.");
    clear();
    tampilData();
    }//GEN-LAST:event_jButtonTambahActionPerformed

    private void jTextFieldNilaiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldNilaiActionPerformed
    hitungNilai();
    }//GEN-LAST:event_jTextFieldNilaiActionPerformed

    private void jComboBoxMahasiswaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxMahasiswaActionPerformed
    selectedMahasiswa = (Mahasiswa) jComboBoxMahasiswa.getSelectedItem();
    if (selectedMahasiswa != null) {
    jLabelNIM2.setText(selectedMahasiswa.getNim());
    jLabelprodi2.setText(selectedMahasiswa.getStudyProgram());
    }
    }//GEN-LAST:event_jComboBoxMahasiswaActionPerformed

    private void jComboBoxCourseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxCourseActionPerformed
    selectedCourse = (Course) jComboBoxCourse.getSelectedItem();
    if (selectedCourse != null) {
        jLabelCode.setText(selectedCourse.getCode());
        jLabelSKS.setText(String.valueOf(selectedCourse.getSKS()));
    }
    }//GEN-LAST:event_jComboBoxCourseActionPerformed

    private void jComboBoxDosenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxDosenActionPerformed
    selectedDosen = (dosen) jComboBoxDosen.getSelectedItem();
    if (selectedDosen != null) {
        jLabelidCard.setText(selectedDosen.getIdCard());
        jLabelnidn.setText(selectedDosen.getNidn());
        jLabelexpertise.setText(selectedDosen.getExpertise());
    }
    }//GEN-LAST:event_jComboBoxDosenActionPerformed

    private void jTextFieldNilai2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldNilai2ActionPerformed
    hitungNilai();
    }//GEN-LAST:event_jTextFieldNilai2ActionPerformed

    private void jTextFieldNilai3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldNilai3ActionPerformed
    hitungNilai();
    }//GEN-LAST:event_jTextFieldNilai3ActionPerformed

    private void jTableKRSMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableKRSMouseClicked
    int row = jTableKRS.getSelectedRow();

    if (row == -1) return;

    selectedKRS = listKRS.get(row);

    jComboBoxMahasiswa.setSelectedItem(selectedKRS.getMahasiswa());
    jComboBoxCourse.setSelectedItem(selectedKRS.getCourse());
    jComboBoxDosen.setSelectedItem(selectedKRS.getDosen());

    jComboBoxSemester.setSelectedItem(
            String.valueOf(selectedKRS.getSemester()));

    jLabelScore.setText(String.valueOf(selectedKRS.getScore()));
    jLabelGrade.setText(selectedKRS.getGrade());
    }//GEN-LAST:event_jTableKRSMouseClicked

    private void jTextFieldpencarianKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextFieldpencarianKeyReleased
    currentPage = 1;
    cariData();
    }//GEN-LAST:event_jTextFieldpencarianKeyReleased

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

    private void exitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exitActionPerformed
        System.exit(0);
    }//GEN-LAST:event_exitActionPerformed

    private void jMenuItemDashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemDashboardActionPerformed
        new DashBoard().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jMenuItemDashboardActionPerformed

    private void jButtonKembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonKembaliActionPerformed
        new DashBoard().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButtonKembaliActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem exit;
    private javax.swing.JButton jButtonCancel;
    private javax.swing.JButton jButtonHapus;
    private javax.swing.JButton jButtonKembali;
    private javax.swing.JButton jButtonNextKRS;
    private javax.swing.JButton jButtonPreviousKRS;
    private javax.swing.JButton jButtonTambah;
    private javax.swing.JButton jButtonUpdate;
    private javax.swing.JComboBox<Course> jComboBoxCourse;
    private javax.swing.JComboBox<dosen> jComboBoxDosen;
    private javax.swing.JComboBox<Mahasiswa> jComboBoxMahasiswa;
    private javax.swing.JComboBox<String> jComboBoxSemester;
    private javax.swing.JEditorPane jEditorPane1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLabel jLabelCode;
    private javax.swing.JLabel jLabelGrade;
    private javax.swing.JLabel jLabelJudul2;
    private javax.swing.JLabel jLabelJudul3;
    private javax.swing.JLabel jLabelKODE;
    private javax.swing.JLabel jLabelMatakuliah;
    private javax.swing.JLabel jLabelNIM;
    private javax.swing.JLabel jLabelNIM2;
    private javax.swing.JLabel jLabelNama;
    private javax.swing.JLabel jLabelNilai_Huruf;
    private javax.swing.JLabel jLabelNoHalaman;
    private javax.swing.JLabel jLabelProdi;
    private javax.swing.JLabel jLabelSKS;
    private javax.swing.JLabel jLabelScore;
    private javax.swing.JLabel jLabelSemester;
    private javax.swing.JLabel jLabelTitikKode;
    private javax.swing.JLabel jLabelTitikNIM;
    private javax.swing.JLabel jLabelTitikNilaiHuruf;
    private javax.swing.JLabel jLabelTitikProdi;
    private javax.swing.JLabel jLabelTitilSKS;
    private javax.swing.JLabel jLabelexpertise;
    private javax.swing.JLabel jLabelhuruf1;
    private javax.swing.JLabel jLabelidCard;
    private javax.swing.JLabel jLabelnidn;
    private javax.swing.JLabel jLabelprodi2;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu3;
    private javax.swing.JMenu jMenu4;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem jMenuItemCourse;
    private javax.swing.JMenuItem jMenuItemDashBoard;
    private javax.swing.JMenuItem jMenuItemDashboard;
    private javax.swing.JMenuItem jMenuItemDosen;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable jTableKRS;
    private javax.swing.JTextField jTextFieldNilai;
    private javax.swing.JTextField jTextFieldNilai2;
    private javax.swing.JTextField jTextFieldNilai3;
    private javax.swing.JTextField jTextFieldpencarian;
    // End of variables declaration//GEN-END:variables
   
    private void loadMahasiswa() {
       modelMahasiswa.removeAllElements();
       for (Mahasiswa m : mahasiswaDAO.getAll()) {
           modelMahasiswa.addElement(m);
        }

    }
   
    private void loadCourse() {
        modelCourse.removeAllElements();
        for (Course c : courseDAO.getAll()) {
            modelCourse.addElement(c);
        }

    }      

    
   private void loadDosen() {
       modelDosen.removeAllElements();
       for (dosen d : dosenDAO.getAll()) {
           modelDosen.addElement(d);
        }

    }
    
   
    private void updatePageLabel() {
        jLabelNoHalaman.setText("Page: " + currentPage);
    }
    
    
    private void cariData() {
    DefaultTableModel model =
                (DefaultTableModel) jTableKRS.getModel();
        model.setRowCount(0);
        int offset = (currentPage - 1) * LIMIT;

    listKRS = controller.cari(
            jTextFieldpencarian.getText().trim(),
            LIMIT,
            offset
        );

    for (KRS k : listKRS) {

        model.addRow(new Object[]{
            k.getKrsID(),
            k.getCourse().getCode(),
            k.getMahasiswa().getNim(),
            k.getDosen().getNidn(),
            k.getSemester(),
            k.getScore(),
            k.getGrade()
            });

        }
    }
    
    
    private void tampilData() {
        DefaultTableModel model =
                (DefaultTableModel) jTableKRS.getModel();
        model.setRowCount(0);
        int offset = (currentPage - 1) * LIMIT;
        String keyword = jTextFieldpencarian.getText().trim();
        
        if (keyword.isEmpty()) {
            listKRS = controller.page(LIMIT, offset);
        } 
        else {
            listKRS = controller.cari(keyword, LIMIT, offset);
        }
        for (KRS k : listKRS) {

            model.addRow(new Object[]{
                k.getKrsID(),
                k.getCourse().getCode(),
                k.getMahasiswa().getNim(),
                k.getDosen().getNidn(),
                k.getSemester(),
                k.getScore(),
                k.getGrade()
            });
        }
        updatePageLabel();
    }
    
    
    private void clear() {
        jComboBoxMahasiswa.setSelectedIndex(-1);
        jComboBoxCourse.setSelectedIndex(-1);
        jComboBoxDosen.setSelectedIndex(-1);;
        jComboBoxSemester.setSelectedIndex(0);
        jTextFieldNilai.setText("");
        jLabelNIM2.setText("");
        jLabelprodi2.setText("");
        jLabelCode.setText("");
        jLabelSKS.setText("");
        jLabelidCard.setText("");
        jLabelnidn.setText("");
        jLabelexpertise.setText("");
        jLabelScore.setText("");
        jLabelGrade.setText("");
        jTableKRS.clearSelection();
        selectedKRS = null;
    }
    
    
    private void hitungNilai() {
        if (jTextFieldNilai.getText().trim().isEmpty() ||
        jTextFieldNilai2.getText().trim().isEmpty() ||
        jTextFieldNilai3.getText().trim().isEmpty()) {
            jLabelScore.setText("");
            jLabelGrade.setText("");
            return;
        }

    try {
    double n1 = Double.parseDouble(jTextFieldNilai.getText());
        double n2 = Double.parseDouble(jTextFieldNilai2.getText());
        double n3 = Double.parseDouble(jTextFieldNilai3.getText());

        double score = (n1 + n2 + n3) / 3;

        String grade;

        if (score >= 90) {
            grade = "A+";
        } else if (score >= 85) {
            grade = "A";
        } else if (score >= 75) {
            grade = "B";
        } else if (score >= 65) {
            grade = "C";
        } else {
            grade = "D";
        }

        jLabelScore.setText(String.format("%.2f", score));
        jLabelGrade.setText(grade);
    }
    catch (NumberFormatException e) {
            jLabelScore.setText("");
            jLabelGrade.setText("");
        }
    }
    
    private void initNilaiListener() {
        DocumentListener listener = new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                hitungNilai();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                hitungNilai();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                hitungNilai();
            }
        };

        jTextFieldNilai.getDocument().addDocumentListener(listener);
        jTextFieldNilai2.getDocument().addDocumentListener(listener);
        jTextFieldNilai3.getDocument().addDocumentListener(listener);
    }
}
