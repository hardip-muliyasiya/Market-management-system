package MarketManagmentSystem;

import javax.swing.JOptionPane;
import javax.swing.table.TableModel;
import java.sql.Connection;
import java.sql.Statement;

public class Transactions extends javax.swing.JFrame {

    Connection con;
    Statement st;
    javax.swing.JFrame thisFrame = this;
    
    public Transactions(java.awt.Point p) {
        initComponents();
        if(p!=null)
            this.setLocation(p);
        Lib.makeMoving(jPanel1, this);
        Lib.updateTable(this, tTable, "transactions", "");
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
        jScrollPane1 = new javax.swing.JScrollPane();
        tTable = new javax.swing.JTable();
        jLabel7 = new javax.swing.JLabel();
        btnDelete = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        tSearch = new javax.swing.JTextField();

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

        tTable.setBackground(new java.awt.Color(255, 255, 255));
        tTable.setFont(new java.awt.Font("Dialog", 0, 20)); // NOI18N
        tTable.setForeground(new java.awt.Color(0, 0, 0));
        tTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Id", "Seller Name", "Total Products", "Amount", "Date", "Time"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tTable.setFocusable(false);
        tTable.setGridColor(new java.awt.Color(51, 51, 51));
        tTable.setIntercellSpacing(new java.awt.Dimension(10, 0));
        tTable.setName(""); // NOI18N
        tTable.setRowHeight(35);
        tTable.setSelectionBackground(new java.awt.Color(108, 196, 161));
        tTable.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(tTable);

        jLabel7.setFont(new java.awt.Font("Dubai", 1, 32)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setText("-:Recent Transactions:-");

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

        jLabel9.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(131, 151, 188));
        jLabel9.setText("Search:");

        tSearch.setBackground(new java.awt.Color(255, 255, 255));
        tSearch.setColumns(10);
        tSearch.setFont(new java.awt.Font("Dubai", 0, 24)); // NOI18N
        tSearch.setForeground(new java.awt.Color(0, 0, 0));
        tSearch.setToolTipText("Search by seller name or date");
        tSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tSearchKeyReleased(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(137, 137, 137)
                        .addComponent(jLabel7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1130, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(37, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel7)
                        .addGap(18, 18, 18))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel9)
                                .addComponent(tSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(btnDelete))
                        .addGap(6, 6, 6)))
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 650, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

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
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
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

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        int selectedProds[] = tTable.getSelectedRows();
        if(selectedProds.length<1) {
            JOptionPane.showMessageDialog(this, "Please select records which you want to delete!", "Market managment", JOptionPane.WARNING_MESSAGE);
            return;
        }

        TableModel tableModel = tTable.getModel();
        String deleteQuery = "DELETE FROM transactions WHERE Id IN (";
        int countSelection;
        for(countSelection=0; countSelection<selectedProds.length; countSelection++) {
            deleteQuery+=tableModel.getValueAt(selectedProds[countSelection], 0);
            if(countSelection+1<selectedProds.length)
            deleteQuery+=",";
        }
        deleteQuery+=")";
        // JOptionPane.showMessageDialog(this, deleteQuery);
        int response = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete these "+countSelection+" transactions?", "", JOptionPane.YES_NO_OPTION);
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
                JOptionPane.showMessageDialog(this, "Selected "+countDelete+" Transactions deleted successfully.", "Market managment", JOptionPane.INFORMATION_MESSAGE);
                Lib.updateTable(this, tTable, "transactions", "");
            }
            else {
                JOptionPane.showMessageDialog(this, "Failed to delete selected transactions!", "Market managment", JOptionPane.WARNING_MESSAGE);
            }
        }
        catch(Exception e) {
            JOptionPane.showMessageDialog(this, "btnDeleteActionPerformed : "+e, "Market managment", JOptionPane.WARNING_MESSAGE);
        }
        finally {
            Lib.closeConnection(thisFrame, con, st, null);
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void tSearchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tSearchKeyReleased
        fetchTransactions();
    }//GEN-LAST:event_tSearchKeyReleased

    public static void main(String args[]) {
        new Transactions(null).setVisible(true);
    }
    
    private void fetchTransactions() {
        String sr=tSearch.getText();
        
        // create condition
        String c = "";
        if(!sr.equals("")) 
            c += " WHERE Seller_Name LIKE '%"+sr+"%' OR Date LIKE '%"+sr+"%'";
        // JOptionPane.showMessageDialog(this, "Condition = '"+c+"'  ,  ");
        Lib.updateTable(this, tTable, "transactions", c);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnChangePass;
    private javax.swing.JButton btnClose;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnMInimize;
    private javax.swing.JButton btnNewAdmin;
    private javax.swing.JButton btnTrans;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton menuCat;
    private javax.swing.JButton menuProd;
    private javax.swing.JButton menuSel;
    private javax.swing.JTextField tSearch;
    private javax.swing.JTable tTable;
    // End of variables declaration//GEN-END:variables
}
