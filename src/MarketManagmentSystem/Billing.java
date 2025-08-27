package MarketManagmentSystem;

import java.awt.print.PrinterException;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Date;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.table.TableModel;

public class Billing extends javax.swing.JFrame {
    
    private Connection con;
    private Statement st = null;
    private ResultSet rs = null; 
    private CallableStatement call_st = null;
    
    private JFrame thisFrame = this;
    private TableModel tModel, cartModel;
    private int selectedProd;
    private Object data[][];

    public Billing() {
        initComponents();
        Lib.makeMoving(jPanel1, this);
        Lib.fillDataInComboBox(this, pCat, "categories", "All");
        pSearch.requestFocus();
        fetchProducts();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        btnClose = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        btnMInimize = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        btnChangePass = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        pName = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        pQua = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        pCat = new javax.swing.JComboBox<>();
        btnAdd = new javax.swing.JButton();
        btnCancel = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        pTable = new javax.swing.JTable();
        jLabel6 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        pSearch = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        btnPrint = new javax.swing.JButton();
        btnGenBill = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        cartTable = new javax.swing.JTable();
        jLabel9 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        billBox = new javax.swing.JTextArea();
        btnDelete = new javax.swing.JButton();
        cartTotal = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jPanel1.setBackground(java.awt.Color.gray);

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
                btnLogoutbtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnLogoutbtnMouseExited(evt);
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
                btnMInimizebtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnMInimizebtnMouseExited(evt);
            }
        });
        btnMInimize.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMInimizeActionPerformed(evt);
            }
        });

        jLabel7.setBackground(java.awt.Color.gray);
        jLabel7.setFont(new java.awt.Font("Dubai", 1, 32)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Billing Point");
        jLabel7.setOpaque(true);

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
                .addContainerGap()
                .addComponent(jLabel7)
                .addGap(39, 39, 39)
                .addComponent(btnChangePass)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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
                    .addComponent(btnClose, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLogout, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnMInimize, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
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
        jLabel1.setText("Product Name: ");

        pName.setEditable(false);
        pName.setBackground(new java.awt.Color(255, 255, 255));
        pName.setColumns(10);
        pName.setFont(new java.awt.Font("Dubai", 0, 24)); // NOI18N
        pName.setForeground(new java.awt.Color(0, 0, 0));
        pName.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                pNametxtFocusGained(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(131, 151, 188));
        jLabel4.setText("Quantity:");

        pQua.setBackground(new java.awt.Color(255, 255, 255));
        pQua.setColumns(10);
        pQua.setFont(new java.awt.Font("Dubai", 0, 24)); // NOI18N
        pQua.setForeground(new java.awt.Color(0, 0, 0));
        pQua.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                pQuatxtFocusGained(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(131, 151, 188));
        jLabel5.setText("Category:");

        pCat.setBackground(new java.awt.Color(255, 255, 255));
        pCat.setFont(new java.awt.Font("Dubai", 0, 22)); // NOI18N
        pCat.setForeground(new java.awt.Color(0, 0, 0));
        pCat.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                pCatItemStateChanged(evt);
            }
        });

        btnAdd.setBackground(new java.awt.Color(131, 151, 188));
        btnAdd.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        btnAdd.setForeground(new java.awt.Color(255, 255, 255));
        btnAdd.setText("Add");
        btnAdd.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(71, 71, 71), 1, true));
        btnAdd.setEnabled(false);
        btnAdd.setFocusPainted(false);
        btnAdd.setMargin(new java.awt.Insets(0, 14, 0, 14));
        btnAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddActionPerformed(evt);
            }
        });

        btnCancel.setBackground(new java.awt.Color(131, 151, 188));
        btnCancel.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        btnCancel.setForeground(new java.awt.Color(255, 255, 255));
        btnCancel.setText("Cancel");
        btnCancel.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(71, 71, 71), 1, true));
        btnCancel.setEnabled(false);
        btnCancel.setFocusPainted(false);
        btnCancel.setMargin(new java.awt.Insets(0, 14, 0, 14));
        btnCancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelActionPerformed(evt);
            }
        });

        jScrollPane1.setBackground(java.awt.Color.darkGray);

        pTable.setBackground(new java.awt.Color(255, 255, 255));
        pTable.setFont(new java.awt.Font("Dialog", 0, 20)); // NOI18N
        pTable.setForeground(new java.awt.Color(0, 0, 0));
        pTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"1", "Pavbhaji", "Yummy", "80", "34"},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Id", "Name", "Category", "Price", "Quntity"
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
        pTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        pTable.getTableHeader().setReorderingAllowed(false);
        pTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                pTableMouseReleased(evt);
            }
        });
        jScrollPane1.setViewportView(pTable);

        jLabel6.setFont(new java.awt.Font("Dubai", 1, 32)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setText("-: Products List :-");

        jLabel8.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(131, 151, 188));
        jLabel8.setText("Search:");

        pSearch.setBackground(new java.awt.Color(255, 255, 255));
        pSearch.setColumns(10);
        pSearch.setFont(new java.awt.Font("Dubai", 0, 24)); // NOI18N
        pSearch.setForeground(new java.awt.Color(0, 0, 0));
        pSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                pSearchKeyReleased(evt);
            }
        });

        jLabel10.setFont(new java.awt.Font("Dubai", 1, 32)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(0, 0, 0));
        jLabel10.setText("-: Add To Cart :-");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(145, 145, 145)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                            .addComponent(btnAdd, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                            .addComponent(jLabel4)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(pQua, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                            .addComponent(jLabel1)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(pName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel10)
                        .addGap(66, 66, 66)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 633, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel6)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(pCat, javax.swing.GroupLayout.PREFERRED_SIZE, 194, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel8)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(pSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel10)
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pName, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addGap(15, 15, 15)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(pQua, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAdd, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 77, Short.MAX_VALUE)
                .addComponent(jLabel6)
                .addGap(6, 6, 6)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel8)
                    .addComponent(pCat, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 480, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        Lib.setNumberOnlyValidation(this, pQua);

        btnPrint.setBackground(new java.awt.Color(131, 151, 188));
        btnPrint.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        btnPrint.setForeground(new java.awt.Color(255, 255, 255));
        btnPrint.setText("Print");
        btnPrint.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(71, 71, 71), 1, true));
        btnPrint.setEnabled(false);
        btnPrint.setFocusPainted(false);
        btnPrint.setMargin(new java.awt.Insets(0, 14, 0, 14));
        btnPrint.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPrintActionPerformed(evt);
            }
        });

        btnGenBill.setBackground(new java.awt.Color(131, 151, 188));
        btnGenBill.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        btnGenBill.setForeground(new java.awt.Color(255, 255, 255));
        btnGenBill.setText("Generate Bill");
        btnGenBill.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(71, 71, 71), 1, true));
        btnGenBill.setFocusPainted(false);
        btnGenBill.setMargin(new java.awt.Insets(0, 14, 0, 14));
        btnGenBill.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGenBillActionPerformed(evt);
            }
        });

        jScrollPane2.setBackground(java.awt.Color.darkGray);

        cartTable.setBackground(new java.awt.Color(255, 255, 255));
        cartTable.setFont(new java.awt.Font("Dialog", 0, 20)); // NOI18N
        cartTable.setForeground(new java.awt.Color(0, 0, 0));
        cartTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Id", "Name", "Category", "Quntity", "Price"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        cartTable.setGridColor(new java.awt.Color(51, 51, 51));
        cartTable.setIntercellSpacing(new java.awt.Dimension(10, 0));
        cartTable.setName(""); // NOI18N
        cartTable.setRowHeight(35);
        cartTable.setSelectionBackground(new java.awt.Color(108, 196, 161));
        cartTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        cartTable.getTableHeader().setReorderingAllowed(false);
        cartTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cartTableMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(cartTable);

        jLabel9.setFont(new java.awt.Font("Dubai", 1, 32)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(0, 0, 0));
        jLabel9.setText("-: Your Cart :-");

        billBox.setEditable(false);
        billBox.setBackground(new java.awt.Color(224, 224, 224));
        billBox.setColumns(20);
        billBox.setFont(new java.awt.Font("Dubai", 0, 20)); // NOI18N
        billBox.setForeground(new java.awt.Color(0, 0, 0));
        billBox.setRows(5);
        jScrollPane3.setViewportView(billBox);

        btnDelete.setBackground(new java.awt.Color(131, 151, 188));
        btnDelete.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        btnDelete.setForeground(new java.awt.Color(255, 255, 255));
        btnDelete.setText("Delete");
        btnDelete.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(71, 71, 71), 1, true));
        btnDelete.setEnabled(false);
        btnDelete.setFocusPainted(false);
        btnDelete.setMargin(new java.awt.Insets(0, 14, 0, 14));
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });

        cartTotal.setFont(new java.awt.Font("Dubai", 0, 24)); // NOI18N
        cartTotal.setForeground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane3)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 257, Short.MAX_VALUE)
                                .addComponent(btnGenBill, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnPrint, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.TRAILING))
                        .addContainerGap())
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(cartTotal)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel9)
                        .addGap(294, 294, 294))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 12, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cartTotal))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 327, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnGenBill, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnPrint, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane3)))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnGenBillActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenBillActionPerformed
        if(cartTable.getRowCount()==0) {
            JOptionPane.showMessageDialog(this, "Cart is empty!", "Market Management", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "Before generating bill once conform that you want to purchase these all products", "Market Management", JOptionPane.OK_CANCEL_OPTION);
        if(confirm != JOptionPane.OK_OPTION)
            return;
        generateBill();
        displayTotal();
        btnPrint.setEnabled(true);
    }//GEN-LAST:event_btnGenBillActionPerformed

    private void btnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrintActionPerformed
        try {
            billBox.print();
        } catch (PrinterException ex) {
            JOptionPane.showMessageDialog(this, "Failed to print the bill!", "Market managment", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_btnPrintActionPerformed

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelActionPerformed
        enableDisableAddCancel(false);
        Lib.clearTextFields(new JTextField[]{pName, pQua}, null, null);
        if(pTable.getSelectedRow()==selectedProd)
            pTable.removeRowSelectionInterval(selectedProd, selectedProd);
    }//GEN-LAST:event_btnCancelActionPerformed

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        String name = pName.getText(), qua = pQua.getText();
        int totalQua;
        if(name.equals("")) {
            JOptionPane.showMessageDialog(this, "Please select the product!", "Market managment", JOptionPane.WARNING_MESSAGE);
            pName.requestFocus();
        }
        else if(qua.equals("")) {
            JOptionPane.showMessageDialog(this, "Please enter the product quantity!", "Market managment", JOptionPane.WARNING_MESSAGE);
            pQua.requestFocus();
        }
        else if(Integer.parseInt(qua)<1) {
            JOptionPane.showMessageDialog(this, "Quantity must be greater than Zero!", "Market managment", JOptionPane.WARNING_MESSAGE);
            pQua.requestFocus();
        }
        else {
            try {
                con = Lib.getConnection(this);
                if(con==null || con.isClosed()) {
                    JOptionPane.showMessageDialog(this, "Failed to connect!", "Market managment", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                
                st = con.createStatement();
                rs = st.executeQuery("SELECT Quantity FROM products WHERE Id="+tModel.getValueAt(selectedProd, 0));
                rs.next();
                totalQua = rs.getInt(1);
                if(Integer.parseInt(qua)>totalQua){
                    JOptionPane.showMessageDialog(this, "Please enter quantity less than total quantity!", "Market managment", JOptionPane.WARNING_MESSAGE);
                    pQua.requestFocus();
                }
                else {
                    call_st = con.prepareCall("{call update_p_qua(?,?)}");
                    call_st.setInt(1, totalQua-Integer.parseInt(qua));
                    call_st.setInt(2, Integer.parseInt(tModel.getValueAt(selectedProd, 0)+""));
                    call_st.execute();
                    int no = call_st.getUpdateCount();
                    if(no>0){
                        try {
                            cartModel = cartTable.getModel();
                            addToCart(cartModel.getRowCount(), cartModel.getColumnCount(), Integer.parseInt(qua));
                            btnCancelActionPerformed(null);
                            displayTotal();
                        }
                        catch(Exception e) {
                            call_st.setInt(1, totalQua);
                            call_st.setInt(2, Integer.parseInt(tModel.getValueAt(selectedProd, 0)+""));
                            call_st.execute();
                        }
                        fetchProducts();
                        btnDelete.setEnabled(false);
                        Lib.clearTextFields(new JTextField[]{pName, pQua}, null, null);
                    }
                    else {
                        JOptionPane.showMessageDialog(this, "Failed to decrease quantity!", "Market managment", JOptionPane.WARNING_MESSAGE);
                    }
                }
            }
            catch(Exception e) {
                JOptionPane.showMessageDialog(this, "btnAddActionPerformed : "+e, "Market managment", JOptionPane.WARNING_MESSAGE);
                e.printStackTrace();
            }
            finally {
                Lib.closeConnection(this, con, st, rs, call_st);
            }
        }
    }//GEN-LAST:event_btnAddActionPerformed

    private void pQuatxtFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_pQuatxtFocusGained
        javax.swing.JTextField txt = (javax.swing.JTextField)evt.getSource();
        txt.selectAll();
    }//GEN-LAST:event_pQuatxtFocusGained

    private void pNametxtFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_pNametxtFocusGained
        javax.swing.JTextField txt = (javax.swing.JTextField)evt.getSource();
        txt.selectAll();
    }//GEN-LAST:event_pNametxtFocusGained

    private void btnMInimizeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMInimizeActionPerformed
        this.setState(javax.swing.JFrame.ICONIFIED);
    }//GEN-LAST:event_btnMInimizeActionPerformed

    private void btnMInimizebtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnMInimizebtnMouseExited
        javax.swing.JButton b = (javax.swing.JButton)evt.getSource();
        b.setBackground(java.awt.Color.GRAY);
    }//GEN-LAST:event_btnMInimizebtnMouseExited

    private void btnMInimizebtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnMInimizebtnMouseEntered
        javax.swing.JButton b = (javax.swing.JButton)evt.getSource();
        b.setBackground(new java.awt.Color(110, 110, 110));
    }//GEN-LAST:event_btnMInimizebtnMouseEntered

    private void btnLogoutbtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnLogoutbtnMouseExited
        javax.swing.JButton b = (javax.swing.JButton)evt.getSource();
        b.setBackground(java.awt.Color.GRAY);
    }//GEN-LAST:event_btnLogoutbtnMouseExited

    private void btnLogoutbtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnLogoutbtnMouseEntered
        javax.swing.JButton b = (javax.swing.JButton)evt.getSource();
        b.setBackground(new java.awt.Color(110, 110, 110));
    }//GEN-LAST:event_btnLogoutbtnMouseEntered

    private void btnCloseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCloseActionPerformed
        System.exit(0);
    }//GEN-LAST:event_btnCloseActionPerformed

    private void btnCloseMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnCloseMouseExited
        javax.swing.JButton b = (javax.swing.JButton)evt.getSource();
        b.setBackground(new java.awt.Color(131, 151, 188));
    }//GEN-LAST:event_btnCloseMouseExited

    private void btnCloseMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnCloseMouseEntered
        javax.swing.JButton b = (javax.swing.JButton)evt.getSource();
        b.setBackground(java.awt.Color.red);
    }//GEN-LAST:event_btnCloseMouseEntered

    private void cartTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cartTableMouseClicked
        cartModel = cartTable.getModel();
        btnDelete.setEnabled(true);
    }//GEN-LAST:event_cartTableMouseClicked

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        int i, j, row=cartModel.getRowCount(), col=cartModel.getColumnCount(), selectedRow=cartTable.getSelectedRow(), totalQua=0;
        int cartPQua=Integer.parseInt(cartModel.getValueAt(selectedRow, 3)+""), cartPId=Integer.parseInt(cartModel.getValueAt(selectedRow, 0)+"");
        try {
            con = Lib.getConnection(this);
            if(con==null || con.isClosed()) {
                JOptionPane.showMessageDialog(this, "Failed to connect!", "Market managment", JOptionPane.WARNING_MESSAGE);
                return;
            }

            st = con.createStatement();
            rs = st.executeQuery("SELECT Quantity FROM products WHERE Id="+cartPId);
            if(rs.next()==false) {
                JOptionPane.showMessageDialog(this, "Failed to fetch quantity.", "Market managment", JOptionPane.WARNING_MESSAGE);
                return;
            }
            totalQua = rs.getInt(1);
            
            call_st = con.prepareCall("{call update_p_qua(?,?)}");
            call_st.setInt(1, totalQua+cartPQua);
            call_st.setInt(2, cartPId);
            call_st.execute();
            if(call_st.getUpdateCount()==0) {
                JOptionPane.showMessageDialog(this, "Failed to update quantity.", "Market managment", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            data = new Object[row-1][col];
            int flag=0;
            for(i=0; i<row; i++) {
                if(i==selectedRow) {
                    flag=1;
                    continue;
                }
                for(j=0; j<col; j++) {
                    data[i-flag][j] = cartModel.getValueAt(i, j);
                }
            }
            Lib.fillTable(this, cartTable, 0, data);
            displayTotal();
            fetchProducts();
        }
        catch(Exception e) {
            JOptionPane.showMessageDialog(this, "btnDeleteActionPerformed : "+e, "Market managment", JOptionPane.WARNING_MESSAGE);
        }
        finally {
            Lib.closeConnection(this, con, st, rs, call_st);
        }
        
        if(cartTable.getRowCount()==0){
            billBox.setText("");
        }
        btnPrint.setEnabled(false);
        btnDelete.setEnabled(false);
        //generateBill();
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void pSearchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_pSearchKeyReleased
        fetchProducts();
    }//GEN-LAST:event_pSearchKeyReleased

    private void pCatItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_pCatItemStateChanged
        fetchProducts();
    }//GEN-LAST:event_pCatItemStateChanged

    private void pTableMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pTableMouseReleased
        tModel = pTable.getModel();
        selectedProd = pTable.getSelectedRow();
        pName.setText(tModel.getValueAt(selectedProd, 1)+"");
        enableDisableAddCancel(true);
        pQua.requestFocus();
    }//GEN-LAST:event_pTableMouseReleased

    private void btnChangePassActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnChangePassActionPerformed
        new ChangeSellerPass(this, this.getLocation()).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnChangePassActionPerformed

    public static void main(String args[]) {
        new Billing().setVisible(true);
    }
    
    private void fetchProducts() {
        String cat=pCat.getSelectedItem()+"", sr=pSearch.getText();
        
        // create condition
        String c = " WHERE NOT Quantity=0";
        if(!cat.equals("All"))
            c += " AND Category='"+cat+"'";
        if(!sr.equals("")) 
            c += " AND Name LIKE '%"+sr+"%'";
        
//        JOptionPane.showMessageDialog(this, "Condition = '"+c+"'");
        Lib.updateTable(this, pTable, "products", c);
    }
    
    private void addToCart(int row, int col, int qua) {
        // JOptionPane.showMessageDialog(this, "Rows = "+rows+", Cols = "+cols);        
        int i, j, existProdIndex = 0, row_size = row;
        boolean isExist=false;
        String p_nm = tModel.getValueAt(selectedProd, 1)+"";
        for(i=0; i<row; i++) {
            if(!isExist && cartModel.getValueAt(i, 1).equals(p_nm)) {
                isExist = true;
                existProdIndex = i;
                break;
            }
        }
        if(isExist==false)
            row_size = row+1;
        data = new Object[row_size][col];
        for(i=0; i<row; i++) {
            for(j=0; j<col; j++) {
                data[i][j] = cartModel.getValueAt(i, j);
            }
        }
        if(isExist==true) {
            data[existProdIndex][3] = Integer.parseInt(data[existProdIndex][3]+"")+qua;
        }
        else {
            for(i=0; i<col; i++) {
                data[row][i] = tModel.getValueAt(selectedProd, i);
            }
            data[row][3] = qua;
        }
        Lib.fillTable(this, cartTable, 0, data);
    }
    
    private void generateBill() {
        String bill="";
        Date date = new Date();
        if(cartTable.getRowCount()==0) {
            billBox.setText(bill);
            btnPrint.setEnabled(false);
            return;
        }
        bill = "\t\t                 Galaxy Market\t\t     "+date.getDate()+"/"+(date.getMonth()+1)+"/"+(date.getYear()+1900)+"\n";
        Object pName, pCat;
        int index=1, totalProd=0;
        double pQua, pPri, pTotal, grandTotal=0;
        int i, rows=data.length, cols=data[0].length;
        for(i=0; i<94; i++)
            bill+="-";
        bill+="\nNo.     "+"Product Name\tCategory\tQuantity\tPrice\tTotal\n";
        for(i=0; i<94; i++)
            bill+="-";
        bill+="\n";
        
        for(i=0; i<rows; i++) {
            totalProd += Integer.parseInt(data[i][3]+"");
            pName = data[i][1];
            pCat = data[i][2];
            pQua = Double.parseDouble(data[i][3]+"");
            pPri = Double.parseDouble(data[i][4]+"");
            pTotal = pQua*pPri;   
            grandTotal += pTotal;
            if(pName.toString().length()>18)
                pName = pName.toString().substring(0, 18)+"...";
            if(pName.toString().length()<9)
                pName += "\t";
            if(pCat.toString().length()>12)
                pCat = pCat.toString().substring(0, 12)+"...";
            bill += index+genSpace(9, String.format("%d", index++).length());
            bill += pName+"\t" + pCat+"\t";
            bill += String.format("%.0f", pQua)+"\t";
            bill += String.format("%.2f", pPri)+"\t";
            bill += String.format("%.2f\n", pTotal);
        }
        bill+="\t\t\t\t----------------------------------\n\t\t\t\tGrand Total : \t"+String.format("%.2f\n ", grandTotal);
        
        try {
            con = Lib.getConnection(this);
            if(con==null || con.isClosed()) {
                JOptionPane.showMessageDialog(this, "Failed to connect!", "Market managment", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            call_st = con.prepareCall("{call add_transaction(?,?,?)}");
            call_st.setString(1, Lib.userName);
            call_st.setInt(2, totalProd);
            call_st.setDouble(3, grandTotal);
            call_st.execute();
            if(call_st.getUpdateCount()>0) {
                Lib.fillTable(this, cartTable, 0, null);
                billBox.setText(bill);
            }
            else {
                JOptionPane.showMessageDialog(this, "Failed to add transaction!", "Market managment", JOptionPane.WARNING_MESSAGE);
            }
        }
        catch(Exception e) {
            JOptionPane.showMessageDialog(this, "generateBill : "+e, "Market managment", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void enableDisableAddCancel(boolean val) {
        btnAdd.setEnabled(val);
        btnCancel.setEnabled(val);
    }
    
    private String genSpace(int total, int space) {
        String t="";
        for(int i=0; i<total-space; i++) 
            t+=" ";
        
        return t;
    }
    
    private void displayTotal() {
        cartModel = cartTable.getModel();
        int c = cartModel.getRowCount();
        double t = 0;
        if(c<1)
            cartTotal.setText("");
        else {
            for(int i=0; i<c; i++) {
                t+=Double.parseDouble(cartModel.getValueAt(i, 3)+"")*Double.parseDouble(cartModel.getValueAt(i, 4)+"");
            }
            cartTotal.setText("Total : "+t);
        }   
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextArea billBox;
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnCancel;
    private javax.swing.JButton btnChangePass;
    private javax.swing.JButton btnClose;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnGenBill;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnMInimize;
    private javax.swing.JButton btnPrint;
    private javax.swing.JTable cartTable;
    private javax.swing.JLabel cartTotal;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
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
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JComboBox<String> pCat;
    private javax.swing.JTextField pName;
    private javax.swing.JTextField pQua;
    private javax.swing.JTextField pSearch;
    private javax.swing.JTable pTable;
    // End of variables declaration//GEN-END:variables
}
