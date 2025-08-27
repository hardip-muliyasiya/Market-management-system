package MarketManagmentSystem;

// import packages

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.CallableStatement;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTextField;


public class ChangePass extends javax.swing.JFrame {
    
    Statement st = null;
    ResultSet rs = null;
    Connection con = null;
    PreparedStatement pre_st = null;
    CallableStatement call_st = null;
    JFrame parentFrame;
    
    //create frarme
    public ChangePass(javax.swing.JFrame f, java.awt.Point p) {
        initComponents();
        if(p!=null)
            this.setLocation(p);
        Lib.makeMoving(jPanel1, this);
        parentFrame = f;
        Lib.fillDataInComboBox(this, aNames, "admins", "");
        fetchAdminPassword();
        aPass.requestFocus();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lblTItle3 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btnUpdate = new javax.swing.JButton();
        btnClose = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        aPass = new javax.swing.JPasswordField();
        aConf = new javax.swing.JPasswordField();
        aNames = new javax.swing.JComboBox<>();
        aCurrentPass = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        btnBack = new javax.swing.JButton();
        showPass = new javax.swing.JCheckBox();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        jPanel1.setBackground(new java.awt.Color(131, 151, 188));

        lblTItle3.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 36)); // NOI18N
        lblTItle3.setForeground(new java.awt.Color(255, 255, 255));
        lblTItle3.setText("Change Password");

        jLabel1.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("PASSWORD : ");

        jLabel2.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("ADMIN NAME :");

        btnUpdate.setBackground(new java.awt.Color(255, 255, 255));
        btnUpdate.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        btnUpdate.setForeground(new java.awt.Color(131, 151, 188));
        btnUpdate.setText("Update");
        btnUpdate.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(71, 71, 71), 0, true));
        btnUpdate.setBorderPainted(false);
        btnUpdate.setFocusPainted(false);
        btnUpdate.setMargin(new java.awt.Insets(0, 14, 0, 14));
        btnUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateActionPerformed(evt);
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

        jLabel3.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("CONFIRM PASSWORD :");

        aPass.setBackground(new java.awt.Color(255, 255, 255));
        aPass.setFont(new java.awt.Font("Dubai", 0, 24)); // NOI18N
        aPass.setForeground(new java.awt.Color(0, 0, 0));
        aPass.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                onFocusSelectAll(evt);
            }
        });

        aConf.setBackground(new java.awt.Color(255, 255, 255));
        aConf.setFont(new java.awt.Font("Dubai", 0, 24)); // NOI18N
        aConf.setForeground(new java.awt.Color(0, 0, 0));
        aConf.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                onFocusSelectAll(evt);
            }
        });

        aNames.setBackground(new java.awt.Color(255, 255, 255));
        aNames.setFont(new java.awt.Font("Dubai", 0, 24)); // NOI18N
        aNames.setForeground(new java.awt.Color(0, 0, 0));
        aNames.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                aNamesItemStateChanged(evt);
            }
        });

        aCurrentPass.setEditable(false);
        aCurrentPass.setBackground(new java.awt.Color(255, 255, 255));
        aCurrentPass.setFont(new java.awt.Font("Dubai", 0, 24)); // NOI18N
        aCurrentPass.setForeground(new java.awt.Color(57, 57, 57));

        jLabel4.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setText("CURRENT PASSWORD :");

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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblTItle3)
                .addGap(112, 112, 112)
                .addComponent(btnClose))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(229, 229, 229)
                        .addComponent(btnUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(76, 76, 76)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel3)
                            .addComponent(jLabel2)
                            .addComponent(jLabel4))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(aNames, javax.swing.GroupLayout.PREFERRED_SIZE, 194, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(aConf, javax.swing.GroupLayout.PREFERRED_SIZE, 194, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(showPass))
                            .addComponent(aPass, javax.swing.GroupLayout.PREFERRED_SIZE, 194, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(aCurrentPass, javax.swing.GroupLayout.PREFERRED_SIZE, 194, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(59, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnClose, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addComponent(lblTItle3))
                    .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(59, 59, 59)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(aNames, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(aCurrentPass, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 16, Short.MAX_VALUE)
                        .addComponent(jLabel1)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel3)
                        .addGap(65, 65, 65)
                        .addComponent(btnUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(39, 39, 39))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(aPass, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addComponent(aConf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(showPass)
                                .addGap(148, 148, 148))))))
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

    private void onFocusSelectAll(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_onFocusSelectAll
        javax.swing.JTextField txt = (javax.swing.JTextField)evt.getSource();
        txt.selectAll();
    }//GEN-LAST:event_onFocusSelectAll

    private void btnCloseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCloseActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnCloseActionPerformed

    private void btnCloseMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnCloseMouseExited
        javax.swing.JButton b = (javax.swing.JButton)evt.getSource();
        b.setBackground(new java.awt.Color(131, 151, 188));
    }//GEN-LAST:event_btnCloseMouseExited

    private void btnCloseMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnCloseMouseEntered
        javax.swing.JButton b = (javax.swing.JButton)evt.getSource();
        b.setBackground(java.awt.Color.red);
    }//GEN-LAST:event_btnCloseMouseEntered

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        if(Lib.checkForNull(this, new JTextField[]{aPass, aConf}, new String[]{"admin password", "confirm password"})==false) {
            return;
        }
        else if(aPass.getText().length()<4 || aPass.getText().length()>10) {
            JOptionPane.showMessageDialog(this, "Length of password should be greater than 3 and less than 11!", "Market managment", JOptionPane.WARNING_MESSAGE);
            aPass.requestFocus();
        }
        else if(!aPass.getText().equals(aConf.getText())) {
            JOptionPane.showMessageDialog(this, "Confirm password doesn't match!", "Market managment", JOptionPane.WARNING_MESSAGE);
            aConf.requestFocus();
        }
        else {
            try {
                con = Lib.getConnection(this);
                if(con==null || con.isClosed()) {
                    JOptionPane.showMessageDialog(this, "Failed to connect!", "Market managment", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                pre_st = con.prepareCall("update admins set Pass=? where Name=?");
                pre_st.setString(1, aPass.getText());
                pre_st.setString(2, aNames.getSelectedItem()+"");
                int n = pre_st.executeUpdate();
                if(n>0) {
                    JOptionPane.showMessageDialog(this, "Password updated susccessfully.", "Market managment", JOptionPane.INFORMATION_MESSAGE);
                    fetchAdminPassword();
                }
                else {
                    JOptionPane.showMessageDialog(this, "Failed to update password!", "Market managment", JOptionPane.WARNING_MESSAGE);
                }
            }
            catch(Exception e) {
                JOptionPane.showMessageDialog(this, "btnUpdateActionPerformed : "+e, "Market managment", JOptionPane.WARNING_MESSAGE);
            }
            finally {
                Lib.closeConnection(this, con, pre_st);
                aPass.setText("");
                aConf.setText("");
            }
        }
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnBackMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnBackMouseEntered
        javax.swing.JButton b = (javax.swing.JButton)evt.getSource();
        b.setBackground(new java.awt.Color(156, 174, 209));
    }//GEN-LAST:event_btnBackMouseEntered

    private void btnBackMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnBackMouseExited
        javax.swing.JButton b = (javax.swing.JButton)evt.getSource();
        b.setBackground(new java.awt.Color(131, 151, 188));
    }//GEN-LAST:event_btnBackMouseExited

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        if(parentFrame != null)
            parentFrame.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnBackActionPerformed

    private void aNamesItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_aNamesItemStateChanged
        fetchAdminPassword();
    }//GEN-LAST:event_aNamesItemStateChanged

    private void showPassItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_showPassItemStateChanged
        Lib.changePasswordVisibility(this, showPass, aPass);
        Lib.changePasswordVisibility(this, showPass, aConf);
    }//GEN-LAST:event_showPassItemStateChanged

    public static void main(String args[]) {
        new ChangePass(null, null).setVisible(true);
    }
    
    private void fetchAdminPassword() {
        try {
            con = Lib.getConnection(this);
            if(con==null || con.isClosed()) {
                JOptionPane.showMessageDialog(this, "Failed to connect!", "Market managment", JOptionPane.WARNING_MESSAGE);
                return;
            }
            call_st = con.prepareCall("{call get_admin_pass(?,?)}");
            call_st.setString(1, aNames.getSelectedItem().toString());
            call_st.registerOutParameter(2, java.sql.Types.VARCHAR);
            call_st.execute();
            if(call_st.getString(2)!=null) {
                aCurrentPass.setText(call_st.getString(2));
            }
            else {
                JOptionPane.showMessageDialog(this, "Failed to fetch password for this admin!", "Market managment", JOptionPane.WARNING_MESSAGE);
                aCurrentPass.setText("!");
            }
        }
        catch(Exception e) {
            JOptionPane.showMessageDialog(this, "fetchAdminPassword : "+e, "Market managment", JOptionPane.WARNING_MESSAGE);
        }
        finally {
            Lib.closeConnection(this, con, call_st);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPasswordField aConf;
    private javax.swing.JTextField aCurrentPass;
    private javax.swing.JComboBox<String> aNames;
    private javax.swing.JPasswordField aPass;
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnClose;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblTItle3;
    private javax.swing.JCheckBox showPass;
    // End of variables declaration//GEN-END:variables
}
