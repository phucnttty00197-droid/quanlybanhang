/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package vn.ptit.datn;

import javax.swing.JOptionPane;
import vn.ptit.datn.helper.EntityManagerHelper;
import vn.ptit.datn.view.Login;

/**
 *
 * @author ADMIN
 */
public class DATN {
    public static void main(String[] args) {
        
        try {
            // Kết nối đến cơ sở dữ liệu
            EntityManagerHelper.init();
            
            // Hiển thị giao diện đăng nhập
            java.awt.EventQueue.invokeLater(() -> new Login().setVisible(true));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), ex.getClass().getSimpleName(), JOptionPane.ERROR_MESSAGE);
        }
    }
}
