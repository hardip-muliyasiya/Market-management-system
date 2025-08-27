package MarketManagmentSystem;

// import packages
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Statement;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.table.TableModel;


public class Products extends javax.swing.JFrame {
    Connection con = null;
    CallableStatement call_st = null;
    Statement st = null;
    JFrame thisFrame = this;
    int selectedProdIndex=-1;
    String oldProdName="";

    public Products(java.awt.Point p) {
        // create frame
        initComponents();
        if(p!=null)
            this.setLocation(p);
        Lib.makeMoving(jPanel1, this);
        Lib.fillDataInComboBox(this, pCat, "categories", "");
        Lib.fillDataInComboBox(this, fCat, "categories", "All");
        Lib.updateTable(this, pTable, "products", "");
        Lib.enableDisableAddSaveButton(btnAdd, btnSave, false);
        pName.requestFocus();
        //this.btnAdd.setMnemonic(java.awt.event.KeyEvent.VK_DELETE);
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
        pName = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        pPrice = new javax.swing.JTextField();
        pQua = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        pCat = new javax.swing.JComboBox<>();
        btnAdd = new javax.swing.JButton();
        btnSave = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        pTable = new javax.swing.JTable();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        fCat = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        pSearch = new javax.swing.JTextField();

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
        menuProd.setMargin(new java.awt.Insets(0, 5, 0, 5));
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
        menuCat.setMargin(new java.awt.Insets(0, 5, 0, 5));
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
        menuSel.setMargin(new java.awt.Insets(0, 5, 0, 5));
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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 114, Short.MAX_VALUE)
                .addComponent(btnLogout)
                .addGap(18, 18, 18)
                .addComponent(btnMInimize)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnClose))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(menuProd, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(menuCat, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(menuSel, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnClose, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(btnMInimize, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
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

        pName.setBackground(new java.awt.Color(255, 255, 255));
        pName.setColumns(10);
        pName.setFont(new java.awt.Font("Dubai", 0, 24)); // NOI18N
        pName.setForeground(new java.awt.Color(0, 0, 0));
        pName.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtFocusGained(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(131, 151, 188));
        jLabel3.setText("PRICE : ");

        jLabel4.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(131, 151, 188));
        jLabel4.setText("QUANTITY : ");

        pPrice.setBackground(new java.awt.Color(255, 255, 255));
        pPrice.setColumns(10);
        pPrice.setFont(new java.awt.Font("Dubai", 0, 24)); // NOI18N
        pPrice.setForeground(new java.awt.Color(0, 0, 0));
        pPrice.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtFocusGained(evt);
            }
        });

        pQua.setBackground(new java.awt.Color(255, 255, 255));
        pQua.setColumns(10);
        pQua.setFont(new java.awt.Font("Dubai", 0, 24)); // NOI18N
        pQua.setForeground(new java.awt.Color(0, 0, 0));
        pQua.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtFocusGained(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(131, 151, 188));
        jLabel5.setText("CATEGORY : ");

        pCat.setBackground(new java.awt.Color(255, 255, 255));
        pCat.setFont(new java.awt.Font("Dubai", 0, 22)); // NOI18N
        pCat.setForeground(new java.awt.Color(0, 0, 0));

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

        pTable.setBackground(new java.awt.Color(255, 255, 255));
        pTable.setFont(new java.awt.Font("Dialog", 0, 20)); // NOI18N
        pTable.setForeground(new java.awt.Color(0, 0, 0));
        pTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Id", "Name", "Price", "Quntity", "Category"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        pTable.setGridColor(new java.awt.Color(51, 51, 51));
        pTable.setIntercellSpacing(new java.awt.Dimension(10, 0));
        pTable.setName(""); // NOI18N
        pTable.setRowHeight(35);
        pTable.setSelectionBackground(new java.awt.Color(108, 196, 161));
        pTable.getTableHeader().setReorderingAllowed(false);
        pTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pTableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(pTable);

        jLabel6.setFont(new java.awt.Font("Dubai", 1, 32)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setText("-: Products List :-");

        jLabel7.setFont(new java.awt.Font("Dubai", 1, 32)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setText("Manage Products");

        fCat.setBackground(new java.awt.Color(255, 255, 255));
        fCat.setFont(new java.awt.Font("Dubai", 0, 22)); // NOI18N
        fCat.setForeground(new java.awt.Color(0, 0, 0));
        fCat.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                fCatItemStateChanged(evt);
            }
        });

        jLabel8.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(131, 151, 188));
        jLabel8.setText("Category:");

        jLabel9.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(131, 151, 188));
        jLabel9.setText("Search:");

        pSearch.setBackground(new java.awt.Color(255, 255, 255));
        pSearch.setColumns(10);
        pSearch.setFont(new java.awt.Font("Dubai", 0, 24)); // NOI18N
        pSearch.setForeground(new java.awt.Color(0, 0, 0));
        pSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                pSearchKeyReleased(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(475, 475, 475)
                        .addComponent(jLabel7))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(203, 203, 203)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(pCat, javax.swing.GroupLayout.PREFERRED_SIZE, 194, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(pName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(113, 113, 113)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(pPrice, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(pQua, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(132, 132, 132)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(76, 76, 76)
                                .addComponent(btnAdd, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(55, 55, 55)
                                .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(59, 59, 59)
                                .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(54, 54, 54)
                                .addComponent(btnClear, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addComponent(jLabel8)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(fCat, javax.swing.GroupLayout.PREFERRED_SIZE, 194, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(41, 41, 41)
                                    .addComponent(jLabel6)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel9)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(pSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 933, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(145, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel7)
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel4)
                                    .addComponent(pQua, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(pPrice, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel3)))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel1)
                                    .addComponent(pName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel5)
                                    .addComponent(pCat, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(49, 49, 49)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnAdd, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnClear, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel8)
                                .addComponent(fCat, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel6)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel9)
                            .addComponent(pSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 365, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(69, 69, 69))
        );

        Lib.setDecimalNumberOnlyValidation(this, pPrice);
        Lib.setNumberOnlyValidation(this, pQua);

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
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 735, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
        setLocationRelativeTo(null);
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

    private void btnCloseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCloseActionPerformed
        System.exit(0);
    }//GEN-LAST:event_btnCloseActionPerformed

    private void btnCloseMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnCloseMouseEntered
        javax.swing.JButton b = (javax.swing.JButton)evt.getSource();
        b.setBackground(java.awt.Color.red);
    }//GEN-LAST:event_btnCloseMouseEntered

    private void btnCloseMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnCloseMouseExited
        javax.swing.JButton b = (javax.swing.JButton)evt.getSource();
        b.setBackground(new java.awt.Color(131, 151, 188));
    }//GEN-LAST:event_btnCloseMouseExited

    private void txtFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtFocusGained
        javax.swing.JTextField txt = (javax.swing.JTextField)evt.getSource();
        txt.selectAll();
    }//GEN-LAST:event_txtFocusGained

    private void btnMInimizeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMInimizeActionPerformed
        this.setState(javax.swing.JFrame.ICONIFIED);
    }//GEN-LAST:event_btnMInimizeActionPerformed

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        String name = pName.getText(), qua = pQua.getText(), price = pPrice.getText(), category = pCat.getSelectedItem()+"";
        
        if(Lib.checkForNull(this, new JTextField[]{pName, pQua, pPrice}, new String[]{"product name", "product quantity", "product price"})==false){
            return;
        }
        else if(Lib.isRecordExist(this, "Name", "products", " where Name='"+name+"'")=='t'){
            JOptionPane.showMessageDialog(this, "Product "+name+" already exists!", "Market managment", JOptionPane.WARNING_MESSAGE);
            pName.requestFocus();
            return;
        }
        
        else {
            try {
                con = Lib.getConnection(this);
                if(con==null || con.isClosed()) {
                    JOptionPane.showMessageDialog(this, "Failed to connect!", "Market managment", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                
                call_st = con.prepareCall("{call add_products(?,?,?,?)}");
                call_st.setString(1, name);
                call_st.setString(2, category);
                call_st.setInt(3, Integer.parseInt(qua));
                call_st.setDouble(4, Double.parseDouble(price));
                call_st.execute();
                if(call_st.getUpdateCount()>0){
                    JOptionPane.showMessageDialog(this, "New product added successfully.", "Market managment", JOptionPane.INFORMATION_MESSAGE);
                    Lib.updateTable(this, pTable, "products", "");
                    Lib.clearTextFields(new javax.swing.JTextField[]{pName, pQua, pPrice}, null, null);
                    pName.requestFocus();
                }
                else {
                    JOptionPane.showMessageDialog(this, "Failed to add new product!", "Market managment", JOptionPane.WARNING_MESSAGE);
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
        String name = pName.getText(), qua = pQua.getText(), price = pPrice.getText(), category = pCat.getSelectedItem()+"";
        if(Lib.checkForNull(this, new JTextField[]{pName, pQua, pPrice}, new String[]{"product name", "product quantity", "product price"})==false){
            return;
        }
        else if(!name.equalsIgnoreCase(oldProdName) && Lib.isRecordExist(this, "Name", "products", " where Name='"+name+"'")=='t'){
            JOptionPane.showMessageDialog(this, "Product "+name+" already exists!", "Market managment", JOptionPane.WARNING_MESSAGE);
            pName.requestFocus();
            return;
        }
        else {
            try {
                con = Lib.getConnection(this);
                if(con==null || con.isClosed()) {
                    JOptionPane.showMessageDialog(this, "Failed to connect!", "Market managment", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                call_st = con.prepareCall("{call update_products(?,?,?,?,?)}");
                call_st.setString(1, name);
                call_st.setString(2, category);
                call_st.setInt(3, Integer.parseInt(qua));
                call_st.setDouble(4, Double.parseDouble(price));
                call_st.setInt(5, selectedProdIndex);
                call_st.execute();
                if(call_st.getUpdateCount()>0){
                    JOptionPane.showMessageDialog(this, "Product edited successfully.", "Market managment", JOptionPane.INFORMATION_MESSAGE);
                    Lib.updateTable(this, pTable, "products", "");
                    btnClearActionPerformed(null);
                    pName.requestFocus();
                }
                else {
                    JOptionPane.showMessageDialog(this, "Failed to edit product!", "Market managment", JOptionPane.WARNING_MESSAGE);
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
        int selectedProds[] = pTable.getSelectedRows();
        if(selectedProds.length<1) {
            JOptionPane.showMessageDialog(this, "Please select records which you want to delete!", "Market managment", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        TableModel tableModel = pTable.getModel();
        String deleteQuery = "DELETE FROM products WHERE Id IN (";
        int countSelection;
        for(countSelection=0; countSelection<selectedProds.length; countSelection++) {
            deleteQuery+=tableModel.getValueAt(selectedProds[countSelection], 0);
            if(countSelection+1<selectedProds.length)
                deleteQuery+=",";
        }
        deleteQuery+=")";
        // JOptionPane.showMessageDialog(this, deleteQuery);
        int response = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete these "+countSelection+" products?", "", JOptionPane.YES_NO_OPTION);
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
                JOptionPane.showMessageDialog(this, "Selected "+countDelete+" Products deleted successfully.", "Market managment", JOptionPane.INFORMATION_MESSAGE);
                Lib.updateTable(this, pTable, "products", "");
                btnClearActionPerformed(null);
                pName.requestFocus();
            }
            else {
                JOptionPane.showMessageDialog(this, "Failed to delete selected products!", "Market managment", JOptionPane.WARNING_MESSAGE);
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
        selectedProdIndex=-1;
        Lib.clearTextFields(new JTextField[]{pName, pQua, pPrice}, null, null);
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

    private void btnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnMouseEntered
        javax.swing.JButton b = (javax.swing.JButton)evt.getSource();
        b.setBackground(new java.awt.Color(110, 110, 110));
    }//GEN-LAST:event_btnMouseEntered

    private void btnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnMouseExited
        javax.swing.JButton b = (javax.swing.JButton)evt.getSource();
        b.setBackground(java.awt.Color.GRAY);
    }//GEN-LAST:event_btnMouseExited

    private void pTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pTableMouseClicked
        if(evt.getClickCount()==2) {
            javax.swing.table.TableModel tm = pTable.getModel();
            int sRow = pTable.getSelectedRow();
            selectedProdIndex = Integer.parseInt(tm.getValueAt(sRow, 0)+"");
            oldProdName = tm.getValueAt(sRow, 1)+"";
            pName.setText(oldProdName);
            pCat.setSelectedItem(tm.getValueAt(sRow, 2)+"");
            pQua.setText(tm.getValueAt(sRow, 3)+"");
            pPrice.setText(tm.getValueAt(sRow, 4)+"");
            Lib.enableDisableAddSaveButton(btnAdd, btnSave, true);
            pName.requestFocus();
        }
    }//GEN-LAST:event_pTableMouseClicked

    private void fCatItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_fCatItemStateChanged
        fetchProducts();
    }//GEN-LAST:event_fCatItemStateChanged

    private void pSearchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_pSearchKeyReleased
        fetchProducts();
    }//GEN-LAST:event_pSearchKeyReleased

    // main method
    public static void main(String args[]) {
        new Products(null).setVisible(true);
    }
    
    private void fetchProducts() {
        String cat=fCat.getSelectedItem()+"", sr=pSearch.getText();
        
        // create condition
        String c = "";
        if(!cat.equals("All") || !sr.equals("")) {
            c+=" WHERE";
            if(!cat.equals("All"))
                c += " Category='"+cat+"'";
            if(!sr.equals("")) {
                if(!cat.equals("All"))
                    c += " AND";
                c += " Name LIKE '%"+sr+"%' OR Category LIKE '%"+sr+"%'";
            }
        }
        // JOptionPane.showMessageDialog(this, "Condition = '"+c+"'  ,  ");
        Lib.updateTable(this, pTable, "products", c);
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
    private javax.swing.JComboBox<String> fCat;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton menuCat;
    private javax.swing.JButton menuProd;
    private javax.swing.JButton menuSel;
    private javax.swing.JComboBox<String> pCat;
    private javax.swing.JTextField pName;
    private javax.swing.JTextField pPrice;
    private javax.swing.JTextField pQua;
    private javax.swing.JTextField pSearch;
    private javax.swing.JTable pTable;
    // End of variables declaration//GEN-END:variables
}
