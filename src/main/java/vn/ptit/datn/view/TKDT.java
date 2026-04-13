/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vn.ptit.datn.view;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.Month;
import java.util.Calendar;
import javax.swing.JOptionPane;
import vn.ptit.datn.context.AppContext;
import vn.ptit.datn.dao.HoaDonDAO;
import vn.ptit.datn.exception.InvalidInputException;
import vn.ptit.datn.helper.NumberFormatHelper;

/**
 *
 * @author ADMIN
 */
public class TKDT extends javax.swing.JFrame {
    private TKDT _this;
    /**
     * Creates new form ADMIN
     */
    public TKDT() {
        _this = this;
        initComponents();
        initCombobox();
        if (AppContext.taikhoan.getQuyen().equals("sale")) {
            this.btnqlsp.setVisible(false);
            this.btnqlnv.setVisible(false);
            this.btnqltk.setVisible(false);
            this.btnqlud.setVisible(false);
            this.JBStatistic.setVisible(false);
        }
        this.JCBFromMonth.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                NgayThangNam nt = new NgayThangNam(Integer.parseInt(_this.JCBFromDate.getSelectedItem().toString()), Integer.parseInt(_this.JCBFromMonth.getSelectedItem().toString()), Integer.parseInt(_this.JCBFromYear.getSelectedItem().toString()));
                _this.JCBFromDate.setModel(nt.getNgay());    
                _this.JCBFromMonth.setModel(nt.getThang());
                _this.JCBFromYear.setModel(nt.getNam());
            }
        });
        this.JCBFromYear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                NgayThangNam nt = new NgayThangNam(Integer.parseInt(_this.JCBFromDate.getSelectedItem().toString()), Integer.parseInt(_this.JCBFromMonth.getSelectedItem().toString()), Integer.parseInt(_this.JCBFromYear.getSelectedItem().toString()));
                _this.JCBFromDate.setModel(nt.getNgay());    
                _this.JCBFromMonth.setModel(nt.getThang());
                _this.JCBFromYear.setModel(nt.getNam());
            }
        });
        this.JCBToMonth.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                NgayThangNam nt = new NgayThangNam(Integer.parseInt(_this.JCBToDate.getSelectedItem().toString()), Integer.parseInt(_this.JCBToMonth.getSelectedItem().toString()), Integer.parseInt(_this.JCBToYear.getSelectedItem().toString()));
                _this.JCBToDate.setModel(nt.getNgay());    
                _this.JCBToMonth.setModel(nt.getThang());
                _this.JCBToYear.setModel(nt.getNam());
            }
        });
        this.JCBToYear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                NgayThangNam nt = new NgayThangNam(Integer.parseInt(_this.JCBToDate.getSelectedItem().toString()), Integer.parseInt(_this.JCBToMonth.getSelectedItem().toString()), Integer.parseInt(_this.JCBToYear.getSelectedItem().toString()));
                _this.JCBToDate.setModel(nt.getNgay());    
                _this.JCBToMonth.setModel(nt.getThang());
                _this.JCBToYear.setModel(nt.getNam());
            }
        });
        LocalDate from = LocalDate.of(2000, 1, 1);
        Calendar now = Calendar.getInstance();
        
        LocalDate to = LocalDate.of(now.get(Calendar.YEAR), now.get(Calendar.MONTH) + 1, now.get(Calendar.DAY_OF_MONTH));
        this.JLTongDoanhThu.setText(String.format("%s VND", NumberFormatHelper.formatWithComma(String.valueOf(HoaDonDAO.getRevenueBetween(java.sql.Date.valueOf(from), java.sql.Date.valueOf(to))))));
    }
    
    private void initCombobox() {
        NgayThangNam nt = new NgayThangNam(1, 1, 2000);
        this.JCBFromDate.setModel(nt.getNgay());    
        this.JCBFromMonth.setModel(nt.getThang());
        this.JCBFromYear.setModel(nt.getNam());
        
        Calendar cal1 = Calendar.getInstance();
        NgayThangNam nt1 = new NgayThangNam(cal1.get(Calendar.DAY_OF_MONTH), cal1.get(Calendar.MONTH) + 1, cal1.get(Calendar.YEAR));
        this.JCBToDate.setModel(nt1.getNgay());    
        this.JCBToMonth.setModel(nt1.getThang());
        this.JCBToYear.setModel(nt1.getNam());
    }
    
    private void validateFilterForm() throws InvalidInputException {
        Calendar fromDate = Calendar.getInstance();
        fromDate.set(Integer.parseInt(this.JCBFromYear.getSelectedItem().toString()), Integer.parseInt(this.JCBFromMonth.getSelectedItem().toString()), Integer.parseInt(this.JCBFromDate.getSelectedItem().toString()));
        Calendar toDate = Calendar.getInstance();
        toDate.set(Integer.parseInt(this.JCBToYear.getSelectedItem().toString()), Integer.parseInt(this.JCBToMonth.getSelectedItem().toString()), Integer.parseInt(this.JCBToDate.getSelectedItem().toString()));
        if (toDate.before(fromDate)) {
            throw new InvalidInputException("Mốc thời gian của trường \"Đến hết ngày\" phải lớn hơn hoặc bằng mốc thời gian của trường \"Từ ngày\"");
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        btnbh = new javax.swing.JButton();
        btnqlsp = new javax.swing.JButton();
        btnqlnv = new javax.swing.JButton();
        btnlshd = new javax.swing.JButton();
        btnqltk = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        jButton6 = new javax.swing.JButton();
        btnqlud = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        JCBFromDate = new javax.swing.JComboBox<>();
        JCBFromMonth = new javax.swing.JComboBox<>();
        JCBFromYear = new javax.swing.JComboBox<>();
        JCBToDate = new javax.swing.JComboBox<>();
        JCBToMonth = new javax.swing.JComboBox<>();
        JCBToYear = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        JBStatistic = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        JLTongDoanhThu = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(255, 204, 204));
        jPanel1.setForeground(new java.awt.Color(51, 51, 255));
        jPanel1.setAutoscrolls(true);

        btnbh.setBackground(new java.awt.Color(255, 153, 153));
        btnbh.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        btnbh.setForeground(new java.awt.Color(255, 255, 255));
        btnbh.setText("Bán Hàng");
        btnbh.setPreferredSize(new java.awt.Dimension(50, 50));
        btnbh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnbhActionPerformed(evt);
            }
        });

        btnqlsp.setBackground(new java.awt.Color(255, 153, 153));
        btnqlsp.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        btnqlsp.setForeground(new java.awt.Color(255, 255, 255));
        btnqlsp.setText("Quản Lý Sản Phẩm");
        btnqlsp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnqlspActionPerformed(evt);
            }
        });

        btnqlnv.setBackground(new java.awt.Color(255, 153, 153));
        btnqlnv.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        btnqlnv.setForeground(new java.awt.Color(255, 255, 255));
        btnqlnv.setText("Quản Lý Nhân Viên");
        btnqlnv.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnqlnvActionPerformed(evt);
            }
        });

        btnlshd.setBackground(new java.awt.Color(255, 153, 153));
        btnlshd.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        btnlshd.setForeground(new java.awt.Color(255, 255, 255));
        btnlshd.setText("Lịch Sử Hóa Đơn");
        btnlshd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnlshdActionPerformed(evt);
            }
        });

        btnqltk.setBackground(new java.awt.Color(255, 153, 153));
        btnqltk.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        btnqltk.setForeground(new java.awt.Color(255, 255, 255));
        btnqltk.setText("Quản Lý Tài Khoản");
        btnqltk.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnqltkActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Segoe UI Black", 0, 30)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(51, 51, 255));
        jLabel7.setText("BE COFFEE");

        jButton6.setBackground(new java.awt.Color(255, 153, 153));
        jButton6.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        jButton6.setForeground(new java.awt.Color(255, 255, 255));
        jButton6.setText("Thống Kê Doanh Thu");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        btnqlud.setBackground(new java.awt.Color(255, 153, 153));
        btnqlud.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        btnqlud.setForeground(new java.awt.Color(255, 255, 255));
        btnqlud.setText("Quản Lý Ưu Đãi");
        btnqlud.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnqludActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addComponent(jLabel7)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnbh, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnqlsp, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton6, javax.swing.GroupLayout.DEFAULT_SIZE, 230, Short.MAX_VALUE)
                    .addComponent(btnqlud, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnqltk, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnlshd, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnqlnv, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel7)
                .addGap(18, 18, 18)
                .addComponent(btnbh, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(btnqlsp)
                .addGap(31, 31, 31)
                .addComponent(btnqlnv, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31)
                .addComponent(btnlshd, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(btnqltk, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(btnqlud, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(jButton6, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 836));

        jLabel3.setFont(new java.awt.Font("Segoe UI Black", 0, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 51, 51));
        jLabel3.setText("THỐNG KÊ DOANH THU");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 15, -1, -1));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("Từ ngày:");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(267, 66, 256, 18));

        JCBFromDate.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        getContentPane().add(JCBFromDate, new org.netbeans.lib.awtextra.AbsoluteConstraints(267, 90, 80, 32));

        JCBFromMonth.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        JCBFromMonth.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JCBFromMonthActionPerformed(evt);
            }
        });
        getContentPane().add(JCBFromMonth, new org.netbeans.lib.awtextra.AbsoluteConstraints(353, 90, 84, 32));

        JCBFromYear.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        getContentPane().add(JCBFromYear, new org.netbeans.lib.awtextra.AbsoluteConstraints(443, 90, 80, 32));

        JCBToDate.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        getContentPane().add(JCBToDate, new org.netbeans.lib.awtextra.AbsoluteConstraints(556, 90, 86, 32));

        JCBToMonth.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        JCBToMonth.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JCBToMonthActionPerformed(evt);
            }
        });
        getContentPane().add(JCBToMonth, new org.netbeans.lib.awtextra.AbsoluteConstraints(648, 90, 78, 32));

        JCBToYear.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        getContentPane().add(JCBToYear, new org.netbeans.lib.awtextra.AbsoluteConstraints(732, 90, 80, 32));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("Đến hết ngày:");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(556, 66, 256, 18));

        JBStatistic.setBackground(new java.awt.Color(255, 153, 153));
        JBStatistic.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        JBStatistic.setForeground(new java.awt.Color(255, 255, 255));
        JBStatistic.setText("Thống kê");
        JBStatistic.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBStatisticActionPerformed(evt);
            }
        });
        getContentPane().add(JBStatistic, new org.netbeans.lib.awtextra.AbsoluteConstraints(844, 90, 109, 32));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/money.png"))); // NOI18N
        jLabel4.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jLabel4.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setText("Tổng doanh thu:");

        JLTongDoanhThu.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        JLTongDoanhThu.setForeground(new java.awt.Color(255, 0, 0));
        JLTongDoanhThu.setText("--- VND");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 176, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(JLTongDoanhThu, javax.swing.GroupLayout.PREFERRED_SIZE, 176, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(JLTongDoanhThu, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 9, Short.MAX_VALUE)))
                .addContainerGap())
        );

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(267, 146, 256, -1));

        jPanel3.setBackground(new java.awt.Color(255, 204, 204));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1040, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 840, Short.MAX_VALUE)
        );

        getContentPane().add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 0, 1040, 840));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnbhActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnbhActionPerformed
        this.dispose();
        java.awt.EventQueue.invokeLater(() -> new Banhang().setVisible(true));
    }//GEN-LAST:event_btnbhActionPerformed

    private void btnqltkActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnqltkActionPerformed
        this.dispose();
        java.awt.EventQueue.invokeLater(() -> new QLTK().setVisible(true));
    }//GEN-LAST:event_btnqltkActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        
    }//GEN-LAST:event_jButton6ActionPerformed

    private void btnqlspActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnqlspActionPerformed
        this.dispose();
        java.awt.EventQueue.invokeLater(() -> new QLSP().setVisible(true));
    }//GEN-LAST:event_btnqlspActionPerformed

    private void btnqlnvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnqlnvActionPerformed
        this.dispose();
        java.awt.EventQueue.invokeLater(() -> new QLNV().setVisible(true));
    }//GEN-LAST:event_btnqlnvActionPerformed

    private void btnlshdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnlshdActionPerformed
        this.dispose();
        java.awt.EventQueue.invokeLater(() -> new LSHD().setVisible(true));
    }//GEN-LAST:event_btnlshdActionPerformed

    private void JCBFromMonthActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JCBFromMonthActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_JCBFromMonthActionPerformed

    private void JCBToMonthActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JCBToMonthActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_JCBToMonthActionPerformed

    private void JBStatisticActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBStatisticActionPerformed
        try {
            this.validateFilterForm();
            LocalDate from = LocalDate.of(Integer.parseInt(this.JCBFromYear.getSelectedItem().toString()), Integer.parseInt(this.JCBFromMonth.getSelectedItem().toString()), Integer.parseInt(this.JCBFromDate.getSelectedItem().toString()));
            LocalDate to = LocalDate.of(Integer.parseInt(this.JCBToYear.getSelectedItem().toString()), Integer.parseInt(this.JCBToMonth.getSelectedItem().toString()), Integer.parseInt(this.JCBToDate.getSelectedItem().toString()));
            this.JLTongDoanhThu.setText(String.format("%s VND", NumberFormatHelper.formatWithComma(String.valueOf(HoaDonDAO.getRevenueBetween(java.sql.Date.valueOf(from), java.sql.Date.valueOf(to))))));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), ex.getClass().getSimpleName(), JOptionPane.ERROR_MESSAGE);
        }

    }//GEN-LAST:event_JBStatisticActionPerformed

    private void btnqludActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnqludActionPerformed
        this.dispose();
        java.awt.EventQueue.invokeLater(() -> new QLUD().setVisible(true));
    }//GEN-LAST:event_btnqludActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton JBStatistic;
    private javax.swing.JComboBox<String> JCBFromDate;
    private javax.swing.JComboBox<String> JCBFromMonth;
    private javax.swing.JComboBox<String> JCBFromYear;
    private javax.swing.JComboBox<String> JCBToDate;
    private javax.swing.JComboBox<String> JCBToMonth;
    private javax.swing.JComboBox<String> JCBToYear;
    private javax.swing.JLabel JLTongDoanhThu;
    private javax.swing.JButton btnbh;
    private javax.swing.JButton btnlshd;
    private javax.swing.JButton btnqlnv;
    private javax.swing.JButton btnqlsp;
    private javax.swing.JButton btnqltk;
    private javax.swing.JButton btnqlud;
    private javax.swing.JButton jButton6;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    // End of variables declaration//GEN-END:variables
}
