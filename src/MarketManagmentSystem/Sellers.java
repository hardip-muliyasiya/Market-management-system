package MarketManagmentSystem;

import javax.swing.JOptionPane;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Statement;
import javax.swing.JTextField;

public class Sellers extends javax.swing.JFrame {

    javax.swing.JFrame thisFrame = this;
    Connection con;
    CallableStatement call_st;
    Statement st;
    int selectedSelId = -1;
    String oldSellerName="";
    
    public Sellers(java.awt.Point p) {
        initComponents();
        if(p!=null)
            this.setLocation(p);
        Lib.makeMoving(jPanel1, this);
        Lib.enableDisableAddSaveButton(btnAdd, btnSave, false);
        Lib.updateTable(this, sTable, "sellers", "");
        sName.requestFocus();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        menuProd = new javax.swing.JButton();
        menuCat = new javax.swing.JButton();
        menuSel = new javax.swing.JButton();
        btnClose = new javax.swing.JButton();
        btnNewAdmin = new javax.swing.JButton();
        btnChangePass = new javax.swing.JButton();
        btnTrans = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        btnMInimize = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        sName = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        sGen = new javax.swing.JComboBox<>();
        btnAdd = new javax.swing.JButton();
        btnSave = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        sTable = new javax.swing.JTable();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        sMob = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        sPass = new javax.swing.JPasswordField();
        showPass = new javax.swing.JCheckBox();
        sSearch = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jPanel1.setBackground(java.awt.Color.gray);

        menuProd.setBackground(java.awt.Color.darkGray);
        menuProd.setFont(new java.awt.Font("Dubai", 0, 24)); // NOI18N
        menuProd.setForeground(new java.awt.Color(255, 255, 255));
        menuProd.setText("Products");
        menuProd.setBorderPainted(false);
        menuProd.setFocusPainted(false);
        menuProd.setMargin(new java.awt.Insets(0, 14, 0, 14));
        menuProd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                menuProdActionPerformed(evt);
            }
        });

        menuCat.setBackground(java.awt.Color.darkGray);
        menuCat.setFont(new java.awt.Font("Dubai", 0, 24)); // NOI18N
        menuCat.setForeground(new java.awt.Color(255, 255, 255));
        menuCat.setText("Categories");
        menuCat.setBorderPainted(false);
        menuCat.setFocusPainted(false);
        menuCat.setMargin(new java.awt.Insets(0, 14, 0, 14));
        menuCat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                menuCatActionPerformed(evt);
            }
        });

        menuSel.setBackground(java.awt.Color.darkGray);
        menuSel.setFont(new java.awt.Font("Dubai", 0, 24)); // NOI18N
        menuSel.setForeground(new java.awt.Color(255, 255, 255));
        menuSel.setText("Sellers");
        menuSel.setBorderPainted(false);
        menuSel.setFocusPainted(false);
        menuSel.setMargin(new java.awt.Insets(0, 14, 0, 14));
        menuSel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                menuSelActionPerformed(evt);
            }
        });

        btnClose.setBackground(new java.awt.Color(131, 151, 188));
        btnClose.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        btnClose.setForeground(new java.awt.Color(255, 255, 255));
        btnClose.setText("X");
        btnClose.setBorderPainted(false);
        btnClose.setFocusPainted(false);
        btnClose.setMargin(new java.awt.Insets(0, 14, 0, 14));
        btnClose.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnCloseMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnCloseMouseExited(evt);
            }
        });
        btnClose.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCloseActionPerformed(evt);
            }
        });

        btnNewAdmin.setBackground(java.awt.Color.darkGray);
        btnNewAdmin.setFont(new java.awt.Font("Dubai", 0, 24)); // NOI18N
        btnNewAdmin.setForeground(new java.awt.Color(255, 255, 255));
        btnNewAdmin.setText("New Admin");
        btnNewAdmin.setBorderPainted(false);
        btnNewAdmin.setFocusPainted(false);
        btnNewAdmin.setMargin(new java.awt.Insets(0, 5, 0, 5));
        btnNewAdmin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNewAdminActionPerformed(evt);
            }
        });

        btnChangePass.setBackground(java.awt.Color.darkGray);
        btnChangePass.setFont(new java.awt.Font("Dubai", 0, 24)); // NOI18N
        btnChangePass.setForeground(new java.awt.Color(255, 255, 255));
        btnChangePass.setText("Change Password");
        btnChangePass.setBorderPainted(false);
        btnChangePass.setFocusPainted(false);
        btnChangePass.setMargin(new java.awt.Insets(0, 5, 0, 5));
        btnChangePass.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnChangePassActionPerformed(evt);
            }
        });

        btnTrans.setBackground(java.awt.Color.darkGray);
        btnTrans.setFont(new java.awt.Font("Dubai", 0, 24)); // NOI18N
        btnTrans.setForeground(new java.awt.Color(255, 255, 255));
        btnTrans.setText("Transactions");
        btnTrans.setBorderPainted(false);
        btnTrans.setFocusPainted(false);
        btnTrans.setMargin(new java.awt.Insets(0, 5, 0, 5));
        btnTrans.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTransActionPerformed(evt);
            }
        });

        btnLogout.setBackground(java.awt.Color.gray);
        btnLogout.setFont(new java.awt.Font("Dubai", 0, 24)); // NOI18N
        btnLogout.setForeground(new java.awt.Color(255, 255, 255));
        btnLogout.setText("LogOut");
        btnLogout.setBorderPainted(false);
        btnLogout.setFocusPainted(false);
        btnLogout.setMargin(new java.awt.Insets(0, 14, 0, 14));
        btnLogout.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnMouseExited(evt);
            }
        });

        btnMInimize.setBackground(java.awt.Color.gray);
        btnMInimize.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        btnMInimize.setForeground(new java.awt.Color(255, 255, 255));
        btnMInimize.setText(" - ");
        btnMInimize.setBorderPainted(false);
        btnMInimize.setFocusPainted(false);
        btnMInimize.setMargin(new java.awt.Insets(0, 14, 0, 14));
        btnMInimize.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnMouseExited(evt);
            }
        });
        btnMInimize.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMInimizeActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(menuProd, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(menuCat)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(menuSel, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnTrans)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnNewAdmin)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnChangePass)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 105, Short.MAX_VALUE)
                .addComponent(btnLogout)
                .addGap(18, 18, 18)
                .addComponent(btnMInimize)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnClose))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnTrans, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnNewAdmin, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnChangePass, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                            .addComponent(btnMInimize, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(menuProd, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(menuCat, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(menuSel, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnClose, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent ae) {
                Lib.doLogout(thisFrame, getLocation());
            }
        });

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(131, 151, 188));
        jLabel1.setText("NAME : ");

        sName.setBackground(new java.awt.Color(255, 255, 255));
        sName.setColumns(10);
        sName.setFont(new java.awt.Font("Dubai", 0, 24)); // NOI18N
        sName.setForeground(new java.awt.Color(0, 0, 0));
        sName.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtFocusGained(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(131, 151, 188));
        jLabel3.setText("GENDER : ");

        jLabel4.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(131, 151, 188));
        jLabel4.setText("PASSWORD : ");

        sGen.setBackground(new java.awt.Color(255, 255, 255));
        sGen.setFont(new java.awt.Font("Dubai", 0, 22)); // NOI18N
        sGen.setForeground(new java.awt.Color(0, 0, 0));
        sGen.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Male", "Female" }));

        btnAdd.setBackground(new java.awt.Color(131, 151, 188));
        btnAdd.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        btnAdd.setForeground(new java.awt.Color(255, 255, 255));
        btnAdd.setText("Add");
        btnAdd.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(71, 71, 71), 1, true));
        btnAdd.setFocusPainted(false);
        btnAdd.setMargin(new java.awt.Insets(0, 14, 0, 14));
        btnAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddActionPerformed(evt);
            }
        });

        btnSave.setBackground(new java.awt.Color(131, 151, 188));
        btnSave.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        btnSave.setForeground(new java.awt.Color(255, 255, 255));
        btnSave.setText("Save");
        btnSave.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(71, 71, 71), 1, true));
        btnSave.setFocusPainted(false);
        btnSave.setMargin(new java.awt.Insets(0, 14, 0, 14));
        btnSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveActionPerformed(evt);
            }
        });

        btnDelete.setBackground(new java.awt.Color(131, 151, 188));
        btnDelete.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        btnDelete.setForeground(new java.awt.Color(255, 255, 255));
        btnDelete.setText("Delete");
        btnDelete.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(71, 71, 71), 1, true));
        btnDelete.setFocusPainted(false);
        btnDelete.setMargin(new java.awt.Insets(0, 14, 0, 14));
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });

        btnClear.setBackground(new java.awt.Color(131, 151, 188));
        btnClear.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        btnClear.setForeground(new java.awt.Color(255, 255, 255));
        btnClear.setText("Clear");
        btnClear.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(71, 71, 71), 1, true));
        btnClear.setFocusPainted(false);
        btnClear.setMargin(new java.awt.Insets(0, 14, 0, 14));
        btnClear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClearActionPerformed(evt);
            }
        });

        sTable.setBackground(new java.awt.Color(255, 255, 255));
        sTable.setFont(new java.awt.Font("Dialog", 0, 20)); // NOI18N
        sTable.setForeground(new java.awt.Color(0, 0, 0));
        sTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Id", "Name", "Mobile", "Password", "Gender"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        sTable.setGridColor(new java.awt.Color(51, 51, 51));
        sTable.setIntercellSpacing(new java.awt.Dimension(10, 0));
        sTable.setName(""); // NOI18N
        sTable.setRowHeight(35);
        sTable.setSelectionBackground(new java.awt.Color(108, 196, 161));
        sTable.getTableHeader().setReorderingAllowed(false);
        sTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                sTableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(sTable);

        jLabel6.setFont(new java.awt.Font("Dubai", 1, 32)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setText("-: Sellers List :-");

        jLabel7.setFont(new java.awt.Font("Dubai", 1, 32)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setText("Manage Sellers");

        sMob.setBackground(new java.awt.Color(255, 255, 255));
        sMob.setColumns(10);
        sMob.setFont(new java.awt.Font("Dubai", 0, 24)); // NOI18N
        sMob.setForeground(new java.awt.Color(0, 0, 0));
        sMob.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtFocusGained(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(131, 151, 188));
        jLabel2.setText("MOBILE:");

        sPass.setBackground(new java.awt.Color(255, 255, 255));
        sPass.setFont(new java.awt.Font("Dubai", 0, 24)); // NOI18N
        sPass.setForeground(new java.awt.Color(0, 0, 0));
        sPass.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                sPasspassFocusGained(evt);
            }
        });

        showPass.setBackground(new java.awt.Color(255, 255, 255));
        showPass.setForeground(new java.awt.Color(0, 0, 0));
        showPass.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                showPassItemStateChanged(evt);
            }
        });

        sSearch.setBackground(new java.awt.Color(255, 255, 255));
        sSearch.setColumns(10);
        sSearch.setFont(new java.awt.Font("Dubai", 0, 24)); // NOI18N
        sSearch.setForeground(new java.awt.Color(0, 0, 0));
        sSearch.setToolTipText("Search by seller name or date");
        sSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                sSearchKeyReleased(evt);
            }
        });

        jLabel9.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(131, 151, 188));
        jLabel9.setText("Search:");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(489, 489, 489)
                        .addComponent(jLabel7))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(209, 209, 209)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(btnAdd, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(55, 55, 55)
                                .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(59, 59, 59)
                                .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(54, 54, 54)
                                .addComponent(btnClear, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addComponent(jLabel1)
                                        .addGap(26, 26, 26)
                                        .addComponent(sName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addComponent(jLabel2)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(sMob, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(125, 125, 125)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addComponent(jLabel3)
                                        .addGap(64, 64, 64)
                                        .addComponent(sGen, javax.swing.GroupLayout.PREFERRED_SIZE, 194, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addComponent(jLabel4)
                                        .addGap(26, 26, 26)
                                        .addComponent(sPass)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(showPass))))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(138, 138, 138)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel6)
                                .addGap(89, 89, 89)
                                .addComponent(jLabel9)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(sSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 933, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel7)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(jLabel1)
                            .addComponent(sName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(sPass, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addComponent(showPass)))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel3)
                        .addComponent(sGen, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel2)
                        .addComponent(sMob, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(43, 43, 43)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAdd, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnClear, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 21, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(jLabel9)
                    .addComponent(sSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 434, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        sPass.setEchoChar('*');

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void menuProdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuProdActionPerformed
        new Products(this.getLocation()).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_menuProdActionPerformed

    private void menuCatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuCatActionPerformed
        new Categories(this.getLocation()).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_menuCatActionPerformed

    private void menuSelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuSelActionPerformed
        new Sellers(this.getLocation()).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_menuSelActionPerformed

    private void btnCloseMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnCloseMouseEntered
        javax.swing.JButton b = (javax.swing.JButton)evt.getSource();
        b.setBackground(java.awt.Color.red);
    }//GEN-LAST:event_btnCloseMouseEntered

    private void btnCloseMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnCloseMouseExited
        javax.swing.JButton b = (javax.swing.JButton)evt.getSource();
        b.setBackground(new java.awt.Color(131, 151, 188));
    }//GEN-LAST:event_btnCloseMouseExited

    private void btnCloseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCloseActionPerformed
        System.exit(0);
    }//GEN-LAST:event_btnCloseActionPerformed

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        String name = sName.getText(), pass = sPass.getText(), gen = sGen.getSelectedItem()+"", mob=sMob.getText();
        if(Lib.checkForNull(this, new JTextField[]{sName, sPass, sMob}, new String[]{"seller name", "password", "mobile number"})==false) {
            return;
        }
        else if(pass.length()<4 || pass.length() > 10) {
            JOptionPane.showMessageDialog(this, "Lenght of password should be greater than 3 and less than 11!", "Market managment", JOptionPane.WARNING_MESSAGE);
            sPass.requestFocus();
        }
        else if(!mob.matches("\\d{10}") || mob.charAt(0)=='0'){
            JOptionPane.showMessageDialog(this, "Please enter valid mobile number!", "Market managment", JOptionPane.WARNING_MESSAGE);
            sMob.requestFocus();
        }
        else if(Lib.isRecordExist(this, "Name", "sellers", " where Name='"+name+"'")=='t'){
            JOptionPane.showMessageDialog(this, "Seller "+name+" already exists!", "Market managment", JOptionPane.WARNING_MESSAGE);
            sName.requestFocus();
            return;
        }
        else {
            try {
                // int quantity = Integer.parseInt(qua), price = Integer.parseInt(pr);
                con = Lib.getConnection(this);
                if(con==null || con.isClosed()) {
                    JOptionPane.showMessageDialog(this, "Failed to connect!", "Market managment", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                
                call_st = con.prepareCall("{call add_sellers(?,?,?,?)}");
                call_st.setString(1, name);
                call_st.setLong(2, Long.parseLong(mob));
                call_st.setString(3, pass);
                call_st.setString(4, gen);
                call_st.execute();
                if(call_st.getUpdateCount()>0){
                    JOptionPane.showMessageDialog(this, "New seller added successfully.", "Market managment", JOptionPane.INFORMATION_MESSAGE);
                    Lib.updateTable(this, sTable, "sellers", "");
                    Lib.clearTextFields(new javax.swing.JTextField[]{sName, sMob}, sPass, null);
                    sName.requestFocus();
                }
                else {
                    JOptionPane.showMessageDialog(this, "Failed to add new seller!", "Market managment", JOptionPane.WARNING_MESSAGE);
                }
            }
            catch(Exception e) {
                JOptionPane.showMessageDialog(this, "btnAddActionPerformed : "+e, "Market managment", JOptionPane.WARNING_MESSAGE);
                e.printStackTrace();
            }
            finally {
                Lib.closeConnection(thisFrame, con, call_st);
            }
        }
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveActionPerformed
        String name = sName.getText(), pass = sPass.getText(), gen = sGen.getSelectedItem()+"", mob=sMob.getText();
        if(Lib.checkForNull(this, new JTextField[]{sName, sPass, sMob}, new String[]{"seller name", "password", "mobile number"})==false) {
            return;
        }
        else if(pass.length()<4 || pass.length() > 10) {
            JOptionPane.showMessageDialog(this, "Lenght of password should be greater than 3 and less than 11!", "Market managment", JOptionPane.WARNING_MESSAGE);
            sPass.requestFocus();
        }
        else if(!mob.matches("\\d{10}") || mob.charAt(0)=='0'){
            JOptionPane.showMessageDialog(this, "Please enter valid mobile number!", "Market managment", JOptionPane.WARNING_MESSAGE);
            sMob.requestFocus();
        }
        else if(!name.equalsIgnoreCase(oldSellerName) && Lib.isRecordExist(this, "Name", "sellers", " where Name='"+name+"'")=='t'){
            JOptionPane.showMessageDialog(this, "Seller "+name+" already exists!", "Market managment", JOptionPane.WARNING_MESSAGE);
            sName.requestFocus();
            return;
        }
        else {
            try {
                con = Lib.getConnection(this);
                if(con==null || con.isClosed()) {
                    JOptionPane.showMessageDialog(this, "Failed to connect!", "Market managment", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                call_st = con.prepareCall("{call update_sellers(?,?,?,?,?)}");
                call_st.setString(1, name);
                call_st.setLong(2, Long.parseLong(mob));
                call_st.setString(3, pass);
                call_st.setString(4, gen);
                call_st.setInt(5, selectedSelId);
                call_st.execute();
                if(call_st.getUpdateCount()>0){
                    JOptionPane.showMessageDialog(this, "Seller details edited successfully.", "Market managment", JOptionPane.INFORMATION_MESSAGE);
                    Lib.updateTable(this, sTable, "sellers", "");
                    btnClearActionPerformed(null);
                    sName.requestFocus();
                }
                else {
                    JOptionPane.showMessageDialog(this, "Failed to edit sellers details!", "Market managment", JOptionPane.WARNING_MESSAGE);
                }
            }
            catch(Exception e) {
                JOptionPane.showMessageDialog(this, "btnSaveActionPerformed : "+e, "Market managment", JOptionPane.WARNING_MESSAGE);
            }
            finally {
                Lib.closeConnection(this, con, call_st);
            }
        }
    }//GEN-LAST:event_btnSaveActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        int selectedSellers[] = sTable.getSelectedRows();
        if(selectedSellers.length<1) {
            JOptionPane.showMessageDialog(this, "Please select records which you want to delete!", "Market managment", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        javax.swing.table.TableModel tableModel = sTable.getModel();
        String deleteQuery = "DELETE FROM sellers WHERE Id IN (";
        int countSelection;
        for(countSelection=0; countSelection<selectedSellers.length; countSelection++) {
            deleteQuery+=tableModel.getValueAt(selectedSellers[countSelection], 0);
            if(countSelection+1<selectedSellers.length)
                deleteQuery+=",";
        }
        deleteQuery+=")";
        // JOptionPane.showMessageDialog(this, deleteQuery);
        int response = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete these "+countSelection+" sellers?", "", JOptionPane.YES_NO_OPTION);
        if(response != JOptionPane.YES_OPTION)
            return;
        
        try {
            con = Lib.getConnection(this);
            if(con==null || con.isClosed()) {
                JOptionPane.showMessageDialog(this, "Failed to connect!", "Market managment", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            st = con.createStatement();
            int countDelete = st.executeUpdate(deleteQuery);
            if(countDelete>0){
                JOptionPane.showMessageDialog(this, "Selected "+countDelete+" Sellers deleted successfully.", "Market managment", JOptionPane.INFORMATION_MESSAGE);
                Lib.updateTable(this, sTable, "sellers", "");
                btnClearActionPerformed(null);
                sName.requestFocus();
            }
            else {
                JOptionPane.showMessageDialog(this, "Failed to delete selected sellers!", "Market managment", JOptionPane.WARNING_MESSAGE);
            }
        }
        catch(Exception e) {
            JOptionPane.showMessageDialog(this, "btnDeleteActionPerformed : "+e, "Market managment", JOptionPane.WARNING_MESSAGE);
        }
        finally {
            Lib.closeConnection(thisFrame, con, st, null);
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        selectedSelId = -1;
        Lib.clearTextFields(new javax.swing.JTextField[]{sName, sMob}, sPass, null);
        Lib.enableDisableAddSaveButton(btnAdd, btnSave, false);
    }//GEN-LAST:event_btnClearActionPerformed

    private void btnTransActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTransActionPerformed
        new Transactions(this.getLocation()).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnTransActionPerformed

    private void btnNewAdminActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNewAdminActionPerformed
        new NewAdmin(this, this.getLocation()).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnNewAdminActionPerformed

    private void btnChangePassActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnChangePassActionPerformed
        new ChangePass(this, this.getLocation()).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnChangePassActionPerformed

    private void btnMInimizeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMInimizeActionPerformed
        this.setState(javax.swing.JFrame.ICONIFIED);
    }//GEN-LAST:event_btnMInimizeActionPerformed

    private void btnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnMouseEntered
        javax.swing.JButton b = (javax.swing.JButton)evt.getSource();
        b.setBackground(new java.awt.Color(110, 110, 110));
    }//GEN-LAST:event_btnMouseEntered

    private void btnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnMouseExited
        javax.swing.JButton b = (javax.swing.JButton)evt.getSource();
        b.setBackground(java.awt.Color.GRAY);
    }//GEN-LAST:event_btnMouseExited

    private void txtFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtFocusGained
        javax.swing.JTextField txt = (javax.swing.JTextField)evt.getSource();
        txt.selectAll();
    }//GEN-LAST:event_txtFocusGained

    private void sTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_sTableMouseClicked
        if(evt.getClickCount()==2) {
            javax.swing.table.TableModel tm = sTable.getModel();
            int sRow = sTable.getSelectedRow();
            selectedSelId = Integer.parseInt(tm.getValueAt(sRow, 0)+"");
            oldSellerName = tm.getValueAt(sRow, 1)+""; 
            sName.setText(oldSellerName);
            sMob.setText(tm.getValueAt(sRow, 2)+"");
            sPass.setText(tm.getValueAt(sRow, 3)+"");
            sGen.setSelectedItem(tm.getValueAt(sRow, 4)+"");
            Lib.enableDisableAddSaveButton(btnAdd, btnSave, true);
            sName.requestFocus();
        }
    }//GEN-LAST:event_sTableMouseClicked

    private void sPasspassFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_sPasspassFocusGained
        javax.swing.JPasswordField txt = (javax.swing.JPasswordField)evt.getSource();
        txt.selectAll();
    }//GEN-LAST:event_sPasspassFocusGained

    private void showPassItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_showPassItemStateChanged
        Lib.changePasswordVisibility(this, showPass, sPass);
    }//GEN-LAST:event_showPassItemStateChanged

    private void sSearchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_sSearchKeyReleased
        fetchSellers();
    }//GEN-LAST:event_sSearchKeyReleased

    public static void main(String args[]) {
        new Sellers(null).setVisible(true);
    }
    
    private void fetchSellers() {
        String sr=sSearch.getText();
        
        // create condition
        String c = "";
        if(!sr.equals("")) 
            c += " WHERE Name LIKE '%"+sr+"%'";
        // JOptionPane.showMessageDialog(this, "Condition = '"+c+"'  ,  ");
        Lib.updateTable(this, sTable, "sellers", c);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnChangePass;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnClose;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnMInimize;
    private javax.swing.JButton btnNewAdmin;
    private javax.swing.JButton btnSave;
    private javax.swing.JButton btnTrans;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton menuCat;
    private javax.swing.JButton menuProd;
    private javax.swing.JButton menuSel;
    private javax.swing.JComboBox<String> sGen;
    private javax.swing.JTextField sMob;
    private javax.swing.JTextField sName;
    private javax.swing.JPasswordField sPass;
    private javax.swing.JTextField sSearch;
    private javax.swing.JTable sTable;
    private javax.swing.JCheckBox showPass;
    // End of variables declaration//GEN-END:variables
}
