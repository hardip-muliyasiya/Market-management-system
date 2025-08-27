package MarketManagmentSystem;

import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JTextField;

public class NewAdmin extends javax.swing.JFrame {
    javax.swing.JFrame frame;
    Connection con;
    PreparedStatement preSt = null;
    Statement st = null;
    ResultSet rs = null;
    public NewAdmin(javax.swing.JFrame f, java.awt.Point p) {
        initComponents();
        if(p!=null)
            this.setLocation(p);
        frame=f;
        Lib.makeMoving(jPanel1, this);
        aName.requestFocus();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lblTItle3 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btnAdd = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        aPass = new javax.swing.JPasswordField();
        aConf = new javax.swing.JPasswordField();
        deleteAdminLabel = new javax.swing.JLabel();
        aName = new javax.swing.JTextField();
        btnClose = new javax.swing.JButton();
        showPass = new javax.swing.JCheckBox();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        jPanel1.setBackground(new java.awt.Color(131, 151, 188));

        lblTItle3.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 36)); // NOI18N
        lblTItle3.setForeground(new java.awt.Color(255, 255, 255));
        lblTItle3.setText("New Admin");

        jLabel1.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("PASSWORD : ");

        jLabel2.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("ADMIN NAME :");

        btnAdd.setBackground(new java.awt.Color(255, 255, 255));
        btnAdd.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        btnAdd.setForeground(new java.awt.Color(131, 151, 188));
        btnAdd.setText("Add");
        btnAdd.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(71, 71, 71), 0, true));
        btnAdd.setBorderPainted(false);
        btnAdd.setFocusPainted(false);
        btnAdd.setMargin(new java.awt.Insets(0, 14, 0, 14));
        btnAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddActionPerformed(evt);
            }
        });

        btnBack.setBackground(new java.awt.Color(131, 151, 188));
        btnBack.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        btnBack.setForeground(new java.awt.Color(255, 255, 255));
        btnBack.setText("<-");
        btnBack.setBorderPainted(false);
        btnBack.setFocusPainted(false);
        btnBack.setMargin(new java.awt.Insets(0, 14, 0, 14));
        btnBack.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnBackMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnBackMouseExited(evt);
            }
        });
        btnBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBackActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("CONFIRM PASSWORD :");

        aPass.setBackground(new java.awt.Color(255, 255, 255));
        aPass.setFont(new java.awt.Font("Dubai", 0, 24)); // NOI18N
        aPass.setForeground(new java.awt.Color(0, 0, 0));
        aPass.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                passFocusGained(evt);
            }
        });

        aConf.setBackground(new java.awt.Color(255, 255, 255));
        aConf.setFont(new java.awt.Font("Dubai", 0, 24)); // NOI18N
        aConf.setForeground(new java.awt.Color(0, 0, 0));
        aConf.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                passFocusGained(evt);
            }
        });

        deleteAdminLabel.setFont(new java.awt.Font("Dialog", 0, 14)); // NOI18N
        deleteAdminLabel.setForeground(new java.awt.Color(0, 0, 0));
        deleteAdminLabel.setText("Delete admin?");
        deleteAdminLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                deleteAdminLabelMouseClicked(evt);
            }
        });

        aName.setBackground(new java.awt.Color(255, 255, 255));
        aName.setFont(new java.awt.Font("Dubai", 0, 24)); // NOI18N
        aName.setForeground(new java.awt.Color(0, 0, 0));
        aName.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                aNameFocusGained(evt);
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

        showPass.setBackground(new java.awt.Color(131, 151, 188));
        showPass.setForeground(new java.awt.Color(0, 0, 0));
        showPass.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                showPassItemStateChanged(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addComponent(btnBack)
                .addGap(137, 137, 137)
                .addComponent(lblTItle3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnClose))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(76, 76, 76)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel3)
                            .addComponent(jLabel2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(aConf, javax.swing.GroupLayout.DEFAULT_SIZE, 194, Short.MAX_VALUE)
                            .addComponent(aPass, javax.swing.GroupLayout.DEFAULT_SIZE, 194, Short.MAX_VALUE)
                            .addComponent(aName))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(showPass))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(229, 229, 229)
                        .addComponent(btnAdd, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(deleteAdminLabel)))
                .addContainerGap(60, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnClose, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(33, 33, 33)
                        .addComponent(lblTItle3)))
                .addGap(58, 58, 58)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(aName, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(23, 23, 23)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(aPass, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(aConf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 62, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(showPass)
                        .addGap(77, 77, 77)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnAdd, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(deleteAdminLabel, javax.swing.GroupLayout.Alignment.TRAILING))
                .addGap(39, 39, 39))
        );

        aPass.setEchoChar('*');
        aConf.setEchoChar('*');

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        String name=aName.getText(), pass = aPass.getText(), conf = aConf.getText();
        if(Lib.checkForNull(this, new JTextField[]{aName, aPass, aConf}, new String[]{"admin name", "admin password", "confirm password"})==false) {
            return;
        }
        else if(name.length()<3) {
            JOptionPane.showMessageDialog(this, "Length of name should be greater than or equal to 3!", "Market managment", JOptionPane.WARNING_MESSAGE);
        }
        else if(pass.length()<4 || pass.length()>10) {
            JOptionPane.showMessageDialog(this, "Length of password should be greater than 3 and less than 11!", "Market managment", JOptionPane.WARNING_MESSAGE);
            aPass.requestFocus();
        }
        else if(!pass.equals(conf)) {
            JOptionPane.showMessageDialog(this, "Confirm password doesn't match!", "Market managment", JOptionPane.WARNING_MESSAGE);
            aConf.requestFocus();
        }
        else {
            addNewAdmin(name, pass);
        }
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnBackMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnBackMouseEntered
        javax.swing.JButton b = (javax.swing.JButton)evt.getSource();
        b.setBackground(new java.awt.Color(156, 174, 209));
    }//GEN-LAST:event_btnBackMouseEntered

    private void btnBackMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnBackMouseExited
        javax.swing.JButton b = (javax.swing.JButton)evt.getSource();
        b.setBackground(new java.awt.Color(131, 151, 188));
    }//GEN-LAST:event_btnBackMouseExited

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        if(frame != null)
            frame.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnBackActionPerformed

    private void deleteAdminLabelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_deleteAdminLabelMouseClicked
        new DeleteAdmin(this, this.getLocation()).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_deleteAdminLabelMouseClicked

    private void passFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_passFocusGained
        javax.swing.JPasswordField txt = (javax.swing.JPasswordField)evt.getSource();
        txt.selectAll();
    }//GEN-LAST:event_passFocusGained

    private void btnCloseMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnCloseMouseEntered
        javax.swing.JButton b = (javax.swing.JButton)evt.getSource();
        b.setBackground(java.awt.Color.red);
    }//GEN-LAST:event_btnCloseMouseEntered

    private void btnCloseMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnCloseMouseExited
        javax.swing.JButton b = (javax.swing.JButton)evt.getSource();
        b.setBackground(new java.awt.Color(131, 151, 188));
    }//GEN-LAST:event_btnCloseMouseExited

    private void btnCloseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCloseActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnCloseActionPerformed

    private void aNameFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_aNameFocusGained
        javax.swing.JTextField txt = (javax.swing.JTextField)evt.getSource();
        txt.selectAll();
    }//GEN-LAST:event_aNameFocusGained

    private void showPassItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_showPassItemStateChanged
        Lib.changePasswordVisibility(this, showPass, aPass);
        Lib.changePasswordVisibility(this, showPass, aConf);
    }//GEN-LAST:event_showPassItemStateChanged

    public static void main(String args[]) {
        new NewAdmin(null, null).setVisible(true);
    }
    
    private void addNewAdmin(String aName, String aPass) {
        try {
            con = Lib.getConnection(this);
            if(con==null || con.isClosed()) {
                JOptionPane.showMessageDialog(this, "Failed to connect!", "Market managment", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            // check if entered admin name exists or not
            if(Lib.isRecordExist(this, "Id", "admins", " where Name='"+aName+"'") == 't') {
                JOptionPane.showMessageDialog(this, "Admin '"+aName+"' already exists! please choose another name.", "Market managment", JOptionPane.WARNING_MESSAGE);
                this.aName.requestFocus();
                return;
            }
            
            // count number of admins in the table
            st = con.createStatement();
            rs = st.executeQuery("select Name from admins");
            rs.last();
            int noOfRec = rs.getRow();
            if(noOfRec==5) {
                JOptionPane.showMessageDialog(this, "You have created maximum number of admins! Maximum 5 admins can be created.");
                clearTextFields();
                return;
            }
            
            // add new admin if validations are passed
            preSt = con.prepareStatement("insert into admins (Name, Pass) values(?,?)");
            preSt.setString(1, aName);
            preSt.setString(2, aPass);
            int n = preSt.executeUpdate();
            if(n > 0) {
                JOptionPane.showMessageDialog(this, "New admin "+aName+" created successfully.", "Market managment", JOptionPane.INFORMATION_MESSAGE);
                clearTextFields();
                this.aName.requestFocus();
            }
            else
                JOptionPane.showMessageDialog(this, "Failed to create new admin!", "Market managment", JOptionPane.WARNING_MESSAGE);
        } catch(Exception e) {
            JOptionPane.showMessageDialog(this, e, "Market managment", JOptionPane.WARNING_MESSAGE);
            e.printStackTrace();
        }
        finally {
            Lib.closeConnection(this, con, st, rs, preSt);
        }
    }
    
    private void clearTextFields() {
        aName.setText("");
        aPass.setText("");
        aConf.setText("");
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPasswordField aConf;
    private javax.swing.JTextField aName;
    private javax.swing.JPasswordField aPass;
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnClose;
    private javax.swing.JLabel deleteAdminLabel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblTItle3;
    private javax.swing.JCheckBox showPass;
    // End of variables declaration//GEN-END:variables
}
