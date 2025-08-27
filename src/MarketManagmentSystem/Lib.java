package MarketManagmentSystem;

import java.awt.Color;
import java.awt.Point;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class Lib {
    private static Statement st = null;
    private static ResultSet rs = null;
    private static Connection con = null;
    
    public static String userName="";
    public static String userPassword="";
    
    public static void alert(JFrame f){
        JOptionPane.showMessageDialog(f, "Message");
    }
    
    private static int px, py;
    public static void makeMoving(javax.swing.JPanel p, javax.swing.JFrame f) {
        p.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent me) {
                px = me.getX();
                py = me.getY();
            }
        });
        p.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent me) {
                f.setLocation(f.getLocation().x+me.getX()-px, f.getLocation().y+me.getY()-py);
            }
        });
    }
    
    private static void onFocusSelectAll(JPasswordField p){
        p.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e){
                p.selectAll();
            }
        });
    }
    
    private static void onFocusSelectAll(JTextField t){
        t.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e){
                t.selectAll();
            }
        });
    }
    
    public static Connection getConnection(JFrame f) {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            return DriverManager.getConnection("jdbc:mysql://localhost/market_mgt", "root", "");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(f, "openConnection : "+ex, "Market managment", JOptionPane.WARNING_MESSAGE);
        }
        return null;
    }
    
    public static void closeConnection(JFrame f, Connection con, Statement st, ResultSet rs) {
        closeConnection(f, con, st, rs, null, null);
    }
    
    public static void closeConnection(JFrame f, Connection con, Statement st, ResultSet rs, PreparedStatement pre_st) {
        closeConnection(f, con, st, rs, pre_st, null);
    }
    
    public static void closeConnection(JFrame f, Connection con, Statement st, ResultSet rs, CallableStatement call_st) {
        closeConnection(f, con, st, rs, null, call_st);
    }
    
    public static void closeConnection(JFrame f, Connection con, PreparedStatement pre_st, CallableStatement call_st) {
        closeConnection(f, con, null, null, pre_st, call_st);
    }
    
    public static void closeConnection(JFrame f, Connection con, PreparedStatement pre_st) {
        closeConnection(f, con, null, null, pre_st, null);
    }
    
    public static void closeConnection(JFrame f, Connection con, CallableStatement call_st) {
        closeConnection(f, con, null, null, null, call_st);
    }
    
    public static void closeConnection(JFrame f, Connection con, Statement st, ResultSet rs, PreparedStatement pre_st, CallableStatement call_st) {
        try {
            if(con!=null)
                con.close();
            if(st!=null)
                st.close();
            if(rs!=null)
                rs.close();
            if(pre_st!=null)
                pre_st.close();
            if(call_st!=null)
                call_st.close();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(f, "closeConnection : "+ex, "Market managment", JOptionPane.WARNING_MESSAGE);
        }        
        finally {
        }
    }
    
    public static void fillDataInComboBox(JFrame f, JComboBox comboBox, String table, String item) {
        comboBox.removeAllItems();
        if(!item.equals(""))
            comboBox.addItem(item);
        try {
            // create connection
            con = getConnection(f);
            if(con==null || con.isClosed()) {
                JOptionPane.showMessageDialog(f, "Failed to connect!", "Market managment", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            // fetch records
            st = con.createStatement();
            rs = st.executeQuery("select Name from "+table);
            while(rs.next()) {
                comboBox.addItem(rs.getString(1));
            }
        } catch(Exception e) {
            JOptionPane.showMessageDialog(f, "fillDataInComboBox : "+e, "Market managment", JOptionPane.WARNING_MESSAGE);
        } finally {
            closeConnection(f, con, st, rs);
        }
    }
    
    public static void doLogout(JFrame f, Point p) {
        new Login(p).setVisible(true);
        f.dispose();
        userName="";
        userPassword="";
    }
    
    public static void clearTextFields(JTextField tFields[], JPasswordField pField, JTextArea tArea) {
        for(JTextField t : tFields) {
            t.setText("");
        }
        if(pField != null)
            pField.setText("");
        if(tArea != null)
            tArea.setText("");
    }
    
    private static Object[][] getArrayFromResultSet(JFrame f, ResultSet rs) {
        Object data[][] = null;
        int row, col=0, i=1, j=0;
        
        try {
            // count row
            rs.last();
            row = rs.getRow();
            if(row==0)
                return null;
            rs.first();
            
            // count column - method 2
            col = rs.getMetaData().getColumnCount();
            
            // JOptionPane.showMessageDialog(f, "Total rows : "+row+", columns : "+col);
            
            // create array
            data = new Object[row][col];
            while(j<col){
                data[0][j] = rs.getObject(++j);
            }
            while(rs.next()) {
                j=0;
                while(j<col){
                    data[i][j] = rs.getObject(++j);
                }
                i++;
            }
        }
        catch(Exception e) {
            JOptionPane.showMessageDialog(f, "getArrayFromResultSet : "+e, "Market managment", JOptionPane.WARNING_MESSAGE);
        }
        
        return data;
    }
    
    public static void fillTable(JFrame f, JTable table, int tableIndex,Object data[][]) {
        String tableTitles[][] = new String[][]{
            {"Id", "Name", "Category", "Quntity", "Price"},
            {"Id", "Name", "Detail"},
            {"Id", "Name", "Mobile", "Password", "Gender"},
            {"Id", "Seller Name", "Total Products", "Amount", "Date", "Time"},
            {"Id", "Seller_Name", "Total_Products", "Total_Amount", "Date", "Time"}
        };
        boolean cellEditable[][] = new boolean[][]{
            {false, false, false, false, false},
            {false, false, false},
            {false, false, false, false, false},
            {false, false, false, false, false, false},
            {false, false, false, false, false, false}
        };
        table.setModel(
            new DefaultTableModel(data, tableTitles[tableIndex])
            {
                @Override
                public boolean isCellEditable(int rowIndex, int columnIndex) {
                    return cellEditable[tableIndex][columnIndex];
                }
            }
        );
    }
    
    public static void updateTable(JFrame f, JTable table, String t, String condition) {
        String tableNames[] = new String[]{"products", "categories", "sellers", "transactions"};
        int i;
        for(i=0; (!tableNames[i].equals(t))&&++i<tableNames.length; );
        if(i==tableNames.length){
            JOptionPane.showMessageDialog(f, "fillJTable : Please enter valid table name!", "Market managment", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int tableIndex=i;
        
        try {
            // create connection
            con = getConnection(f);
            if(con==null || con.isClosed()) {
                JOptionPane.showMessageDialog(f, "Failed to connect!", "Market managment", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            // fetch records
            st = con.createStatement();
            rs = st.executeQuery("SELECT * FROM "+tableNames[tableIndex]+condition);
            
            // fill table with records
            fillTable(f, table, tableIndex, getArrayFromResultSet(f, rs));
        }
        catch(Exception e) {
            JOptionPane.showMessageDialog(f, "fetchRecords : "+e, "Market managment", JOptionPane.WARNING_MESSAGE);
        }
        finally {
            closeConnection(f, con, st, null);
        }
    }
    
    public static char isRecordExist(JFrame f, String column, String table, String condition) {
        try {
            // create connection
            con = getConnection(f);
            if(con==null || con.isClosed()) {
                JOptionPane.showMessageDialog(f, "Failed to connect!", "Market managment", JOptionPane.WARNING_MESSAGE);
                return ' ';
            }
            
            // fetch records
            st = con.createStatement();
            rs = st.executeQuery("select "+column+" from "+table+condition);
            if(rs.next())
                return 't';
            else
                return 'f';
        } catch(Exception e) {
            JOptionPane.showMessageDialog(f, "checkForRecord : "+e, "Market managment", JOptionPane.WARNING_MESSAGE);
        } finally {
            closeConnection(f, con, st, rs);
        }
        return ' ';
    }
    
    public static void enableDisableAddSaveButton(JButton add, JButton save, boolean saveBtnStatus) {
        add.setEnabled(!saveBtnStatus);
        save.setEnabled(saveBtnStatus);
    }
    
    public static void setNumberOnlyValidation(JFrame f, JTextField t) {
        t.addKeyListener(new KeyAdapter(){
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                boolean validKey = (c<=57&&c>=48) || c==KeyEvent.VK_DELETE || c==KeyEvent.VK_BACK_SPACE || (e.isControlDown());
                if(!validKey){
                    f.getToolkit().beep();
                    e.consume();
                }
            }
        });
    }
    
    public static void setDecimalNumberOnlyValidation(JFrame f, JTextField t) {
        t.addKeyListener(new KeyAdapter(){
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                boolean validKey = (c<=57&&c>=48) || c==46 || c==KeyEvent.VK_DELETE || c==KeyEvent.VK_BACK_SPACE || (e.isControlDown());
                if(!validKey){
                    f.getToolkit().beep();
                    e.consume();
                }
            }
        });
    }
    
    public static boolean checkForNull(JFrame f, JTextField t[], String msg[]) {
        for(int i=0; i<msg.length; i++) {
            if(t[i].getText().equals("")) {
                JOptionPane.showMessageDialog(f, "Please enter the "+msg[i]+"!", "Market managment", JOptionPane.WARNING_MESSAGE);
                t[i].requestFocus();
                return false;
            }
        }
        return true;
    }
    
    public static void changePasswordVisibility(JFrame f, JCheckBox chk, JPasswordField p) {
        if(chk.isSelected())
            p.setEchoChar((char)0);
        else
            p.setEchoChar('*');
    }
}
