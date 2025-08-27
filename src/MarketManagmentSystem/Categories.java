package MarketManagmentSystem;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class Categories extends javax.swing.JFrame {
    Connection con = null;
    CallableStatement call_st = null;
    Statement st;
    ResultSet rs;
    JFrame thisFrame = this;
    int selectedCatIndex=-1;
    String oldCatName="";

    public Categories(java.awt.Point p) {
        initComponents();
        if(p!=null)
            this.setLocation(p);
        Lib.makeMoving(jPanel1, this);
        Lib.enableDisableAddSaveButton(btnAdd, btnSave, false);
        Lib.updateTable(this, cTable, "categories", "");
        cName.requestFocus();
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
        btnLogout = new javax.swing.JButton();
        btnMInimize = new javax.swing.JButton();
        btnTrans = new javax.swing.JButton();
        btnNewAdmin = new javax.swing.JButton();
        btnChangePass = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        cName = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        btnAdd = new javax.swing.JButton();
        btnSave = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        cTable = new javax.swing.JTable();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        cDet = new javax.swing.JTextArea();
        jLabel9 = new javax.swing.JLabel();
        cSearch = new javax.swing.JTextField();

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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 16, Short.MAX_VALUE)
                .addComponent(btnLogout)
                .addGap(18, 18, 18)
                .addComponent(btnMInimize)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnClose))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(menuProd, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(menuCat, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(menuSel, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(btnClose, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                .addComponent(btnMInimize, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTrans, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnNewAdmin, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnChangePass, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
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

        cName.setBackground(new java.awt.Color(255, 255, 255));
        cName.setColumns(10);
        cName.setFont(new java.awt.Font("Dubai", 0, 24)); // NOI18N
        cName.setForeground(new java.awt.Color(0, 0, 0));
        cName.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtFocusGained(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(131, 151, 188));
        jLabel4.setText("DETAILS : ");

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

        cTable.setBackground(new java.awt.Color(255, 255, 255));
        cTable.setFont(new java.awt.Font("Dialog", 0, 20)); // NOI18N
        cTable.setForeground(new java.awt.Color(0, 0, 0));
        cTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Id", "Name", "Detail"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        cTable.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        cTable.setGridColor(new java.awt.Color(51, 51, 51));
        cTable.setIntercellSpacing(new java.awt.Dimension(10, 0));
        cTable.setName(""); // NOI18N
        cTable.setRowHeight(35);
        cTable.setSelectionBackground(new java.awt.Color(108, 196, 161));
        cTable.setSelectionMode(javax.swing.ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        cTable.getTableHeader().setReorderingAllowed(false);
        cTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cTableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(cTable);

        jLabel6.setFont(new java.awt.Font("Dubai", 1, 32)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setText("-: Categories List :-");

        jLabel7.setFont(new java.awt.Font("Dubai", 1, 32)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setText("Manage Categories");

        cDet.setBackground(new java.awt.Color(255, 255, 255));
        cDet.setColumns(20);
        cDet.setFont(new java.awt.Font("Dubai", 0, 24)); // NOI18N
        cDet.setRows(5);
        cDet.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtAreaFocusGained(evt);
            }
        });
        jScrollPane2.setViewportView(cDet);

        jLabel9.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(131, 151, 188));
        jLabel9.setText("Search:");

        cSearch.setBackground(new java.awt.Color(255, 255, 255));
        cSearch.setColumns(10);
        cSearch.setFont(new java.awt.Font("Dubai", 0, 24)); // NOI18N
        cSearch.setForeground(new java.awt.Color(0, 0, 0));
        cSearch.setToolTipText("Search by seller name or date");
        cSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                cSearchKeyReleased(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel7)
                .addGap(469, 469, 469))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(114, 114, 114)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(cName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(33, 33, 33)
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 450, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(99, 99, 99)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(79, 79, 79)
                                .addComponent(btnAdd, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(55, 55, 55)
                                .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(59, 59, 59)
                                .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(54, 54, 54)
                                .addComponent(btnClear, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                                    .addGap(334, 334, 334)
                                    .addComponent(jLabel6)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel9)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(cSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 923, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(108, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel7)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(jLabel1)
                            .addComponent(cName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 30, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAdd, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnClear, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel6)
                        .addGap(18, 18, 18))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel9)
                            .addComponent(cSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(5, 5, 5)))
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 434, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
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

    private void txtAreaFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtAreaFocusGained
        javax.swing.JTextArea txt = (javax.swing.JTextArea)evt.getSource();
        txt.selectAll();
    }//GEN-LAST:event_txtAreaFocusGained

    private void cTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cTableMouseClicked
        if(evt.getClickCount()==2) {
            javax.swing.table.TableModel tm = cTable.getModel();
            int sRow = cTable.getSelectedRow();
            oldCatName = tm.getValueAt(sRow, 1)+"";
            selectedCatIndex = Integer.parseInt(tm.getValueAt(sRow, 0)+"");
            cName.setText(oldCatName);
            cDet.setText(tm.getValueAt(sRow, 2)+"");
            Lib.enableDisableAddSaveButton(btnAdd, btnSave, true);
            cName.requestFocus();
        }
    }//GEN-LAST:event_cTableMouseClicked

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        selectedCatIndex = -1;
        Lib.clearTextFields(new javax.swing.JTextField[]{cName}, null, cDet);
        Lib.enableDisableAddSaveButton(btnAdd, btnSave, false);
    }//GEN-LAST:event_btnClearActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        int selectedCats[] = cTable.getSelectedRows();
        if(selectedCats.length<1) {
            JOptionPane.showMessageDialog(this, "Please select records which you want to delete!", "Market managment", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        javax.swing.table.TableModel tableModel = cTable.getModel();
        String deleteQuery = "DELETE FROM categories WHERE Id IN (";
        int countSelection;
        String cat;
        for(countSelection=0; countSelection<selectedCats.length; countSelection++) {
            cat = tableModel.getValueAt(selectedCats[countSelection], 1)+"";
            if(Lib.isRecordExist(this, "Id", "products", " where Category='"+cat+"'")=='t') {
                JOptionPane.showMessageDialog(this, "<html>Can't delete the category '"+cat+"'!<br>Some products exist in this category.</html>", "Market managment", JOptionPane.WARNING_MESSAGE);
                return;
            }
            deleteQuery+=tableModel.getValueAt(selectedCats[countSelection], 0);
            if(countSelection+1<selectedCats.length)
                deleteQuery+=",";
        }
        deleteQuery+=")";
        // JOptionPane.showMessageDialog(this, deleteQuery);
        int response = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete these "+countSelection+" categories?", "", JOptionPane.YES_NO_OPTION);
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
                JOptionPane.showMessageDialog(this, "Selected "+countDelete+" Categories deleted successfully.", "Market managment", JOptionPane.INFORMATION_MESSAGE);
                Lib.updateTable(this, cTable, "categories", "");
                btnClearActionPerformed(null);
                cName.requestFocus();
            }
            else {
                JOptionPane.showMessageDialog(this, "Failed to delete selected categories!", "Market managment", JOptionPane.WARNING_MESSAGE);
            }
        }
        catch(Exception e) {
            JOptionPane.showMessageDialog(this, "btnDeleteActionPerformed : "+e, "Market managment", JOptionPane.WARNING_MESSAGE);
        }
        finally {
            Lib.closeConnection(thisFrame, con, st, null);
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveActionPerformed
        String name = cName.getText(), detail = cDet.getText();
        if(name.equals("")) {
            JOptionPane.showMessageDialog(this, "Please enter the category name!", "Market managment", JOptionPane.WARNING_MESSAGE);
            cName.requestFocus();
        }
        else if(detail.equals("")) {
            JOptionPane.showMessageDialog(this, "Please enter the category detail!", "Market managment", JOptionPane.WARNING_MESSAGE);
            cDet.requestFocus();
        }
        else if(!name.equalsIgnoreCase(oldCatName) && Lib.isRecordExist(this, "Name", "categories", " where Name='"+name+"'")=='t'){
            JOptionPane.showMessageDialog(this, "Category "+name+" already exists!", "Market managment", JOptionPane.WARNING_MESSAGE);
            cName.requestFocus();
            return;
        }
        else {
            try {
                con = Lib.getConnection(this);
                if(con==null || con.isClosed()) {
                    JOptionPane.showMessageDialog(this, "Failed to connect!", "Market managment", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                
                call_st = con.prepareCall("{call update_categories(?,?,?)}");
                call_st.setInt(1, selectedCatIndex);
                call_st.setString(2, name);
                call_st.setString(3, detail);
                call_st.execute();
                if(call_st.getUpdateCount()>0){
                    JOptionPane.showMessageDialog(this, "Category edited successfully.", "Market managment", JOptionPane.INFORMATION_MESSAGE);
                    Lib.updateTable(this, cTable, "categories", "");
                    btnClearActionPerformed(null);
                    cName.requestFocus();
                }
                else {
                    JOptionPane.showMessageDialog(this, "Failed to edit category!", "Market managment", JOptionPane.WARNING_MESSAGE);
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

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        String name = cName.getText(), detail = cDet.getText();
        if(name.equals("")) {
            JOptionPane.showMessageDialog(this, "Please enter the category name!", "Market managment", JOptionPane.WARNING_MESSAGE);
            cName.requestFocus();
        }
        else if(detail.equals("")) {
            JOptionPane.showMessageDialog(this, "Please enter the category detail!", "Market managment", JOptionPane.WARNING_MESSAGE);
            cDet.requestFocus();
        }
        else if(Lib.isRecordExist(this, "Name", "categories", " where Name='"+name+"'")=='t'){
                    JOptionPane.showMessageDialog(this, "Category "+name+" already exists!", "Market managment", JOptionPane.WARNING_MESSAGE);
                    cName.requestFocus();
                    return;
        }
        else {
            try {
                con = Lib.getConnection(this);
                if(con==null || con.isClosed()) {
                    JOptionPane.showMessageDialog(this, "Failed to connect!", "Market managment", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                call_st = con.prepareCall("{call add_categories(?,?)}");
                call_st.setString(1, name);
                call_st.setString(2, detail);
                call_st.execute();
                if(call_st.getUpdateCount()>0){
                    JOptionPane.showMessageDialog(this, "New category added successfully.", "Market managment", JOptionPane.INFORMATION_MESSAGE);
                    Lib.updateTable(this, cTable, "categories", "");
                    Lib.clearTextFields(new javax.swing.JTextField[]{cName}, null, cDet);
                    cName.requestFocus();
                }
                else {
                    JOptionPane.showMessageDialog(this, "Failed to add new category!", "Market managment", JOptionPane.WARNING_MESSAGE);
                }
            }
            catch(Exception e) {
                JOptionPane.showMessageDialog(this, "btnAddActionPerformed : "+e, "Market managment", JOptionPane.WARNING_MESSAGE);
            }
            finally {
                Lib.closeConnection(thisFrame, con, call_st);
            }
        }
    }//GEN-LAST:event_btnAddActionPerformed

    private void txtFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtFocusGained
        javax.swing.JTextField txt = (javax.swing.JTextField)evt.getSource();
        txt.selectAll();
    }//GEN-LAST:event_txtFocusGained

    private void cSearchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_cSearchKeyReleased
        fetchCategories();
    }//GEN-LAST:event_cSearchKeyReleased

    public static void main(String args[]) {
        new Categories(null).setVisible(true);
    }
    
    private void fetchCategories() {
        String sr=cSearch.getText();
        
        // create condition
        String c = "";
        if(!sr.equals("")) 
            c += " WHERE Name LIKE '%"+sr+"%'";
        // JOptionPane.showMessageDialog(this, "Condition = '"+c+"'  ,  ");
        Lib.updateTable(this, cTable, "categories", c);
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
    private javax.swing.JTextArea cDet;
    private javax.swing.JTextField cName;
    private javax.swing.JTextField cSearch;
    private javax.swing.JTable cTable;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JButton menuCat;
    private javax.swing.JButton menuProd;
    private javax.swing.JButton menuSel;
    // End of variables declaration//GEN-END:variables
}
