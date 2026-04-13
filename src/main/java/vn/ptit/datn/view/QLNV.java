/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

package vn.ptit.datn.view;

import java.util.Arrays;
import java.util.List;
import javax.swing.ButtonGroup;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import vn.ptit.datn.context.AppContext;
import vn.ptit.datn.dao.NhanVienDAO;
import vn.ptit.datn.exception.InvalidInputException;
import vn.ptit.datn.model.NhanVien;

/**
 *
 * @author Admin
 */
public class QLNV extends javax.swing.JFrame {

    /** Creates new form QLNV */
    public QLNV() {
        initComponents();
        initTable();
        fillTable(NhanVienDAO.getAllEmployees());
        handleSelectRow();
        if (AppContext.taikhoan.getQuyen().equals("sale")) {
            this.btnqlsp.setVisible(false);
            this.btnqlnv.setVisible(false);
            this.btnqltk.setVisible(false);
            this.btnqlud.setVisible(false);
            this.JBStatistic.setVisible(false);
        }
        ButtonGroup btnGroupGender = new ButtonGroup();
        btnGroupGender.add(this.JRBNam);
        btnGroupGender.add(this.JRBNu);
        ButtonGroup btnGroupTinhTrang = new ButtonGroup();
        btnGroupTinhTrang.add(this.JRBDangLamViec);
        btnGroupTinhTrang.add(this.JRBDaNghiViec);
    }
    
    private void initTable() {
      String[] cols = new String[]{"Mã nhân viên", "Tên nhân viên", "Giới tính", "Chức vụ", "Tình trạng", "Số điện thoại", "Địa chỉ email"};
      DefaultTableModel model = new DefaultTableModel() {
          @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
      };
      model.setColumnIdentifiers(cols);
      this.JTEmployeeList.setModel(model);
    }
    
    private void fillTable(List<NhanVien> empList) {
        DefaultTableModel model = (DefaultTableModel) this.JTEmployeeList.getModel();
        model.setRowCount(0);
        empList.forEach((employee) -> {
            model.addRow(new Object[] {
                employee.getMaNV(),
                employee.getTenNV(),
                employee.getGioiTinh(),
                employee.getChucVu(),
                employee.getTinhTrang(),
                employee.getSdt(),
                employee.getEmail()
            });
        });
        this.JTEmployeeList.setModel(model);
    }

    private void handleSelectRow() {
        this.JTEmployeeList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); // chỉ chọn 1 dòng
        this.JTEmployeeList.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = this.JTEmployeeList.getSelectedRow();
                if (selectedRow != -1) {
                    int maNV = Integer.parseInt(this.JTEmployeeList.getValueAt(selectedRow, 0).toString());
                    NhanVien selectedEmployee = NhanVienDAO.getEmployeeByMaNV(maNV);
                    this.JTFMaNV.setText(selectedEmployee.getMaNV().toString());
                    this.JTFHoVaTen.setText(selectedEmployee.getTenNV());
                    this.JTFSoDienThoai.setText(selectedEmployee.getSdt());
                    this.JTFEmail.setText(selectedEmployee.getEmail());
                    if (selectedEmployee.getGioiTinh().equals("Nam")) {
                        this.JRBNam.setSelected(true);
                    } else {
                        this.JRBNu.setSelected(true);
                    }
                    this.JCBChucVu.setSelectedItem(selectedEmployee.getChucVu());
              
                }
            }
        });
    }
    
    private void resetForm() {
        this.JTFMaNV.setText("");
        this.JTFHoVaTen.setText("");
        this.JTFSoDienThoai.setText("");
        this.JTFEmail.setText("");
        this.JRBNam.setSelected(true);
    }
    
    private void validateForm(String[] excludedFieldNames) throws InvalidInputException {
        if (!Arrays.asList(excludedFieldNames).contains("TenNV") && this.JTFHoVaTen.getText().isBlank()) {
            throw new InvalidInputException("Tên nhân viên không được bỏ trống");
        }
        
        if (!Arrays.asList(excludedFieldNames).contains("Sdt") && this.JTFSoDienThoai.getText().isBlank()) {
            throw new InvalidInputException("Số điện thoại không được bỏ trống");
        }
        
        if (!Arrays.asList(excludedFieldNames).contains("Sdt") && !this.JTFSoDienThoai.getText().matches("^\\d+$")) {
            throw new InvalidInputException("Số điện thoại chỉ bao gồm các chữ số");
        }
        
        if (!Arrays.asList(excludedFieldNames).contains("Sdt") && this.JTFSoDienThoai.getText().length() != 10) {
            throw new InvalidInputException("Số điện thoại phải có 10 chữ số");
        }
        
        if (!Arrays.asList(excludedFieldNames).contains("email") && this.JTFEmail.getText().isBlank()) {
            throw new InvalidInputException("Địa chỉ email không được bỏ trống");
        }
        
        if (!Arrays.asList(excludedFieldNames).contains("email") && !this.JTFEmail.getText().matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$")) {
            throw new InvalidInputException("Địa chỉ email không hợp lệ");
        }
    }

    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        btnbh = new javax.swing.JButton();
        btnqlsp = new javax.swing.JButton();
        btnqlnv = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        btnqltk = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        btnqlud = new javax.swing.JButton();
        JBStatistic = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        JTFMaNV = new javax.swing.JTextField();
        JTFHoVaTen = new javax.swing.JTextField();
        JTFEmail = new javax.swing.JTextField();
        JTFSoDienThoai = new javax.swing.JTextField();
        JRBNam = new javax.swing.JRadioButton();
        JRBNu = new javax.swing.JRadioButton();
        jLabel2 = new javax.swing.JLabel();
        JBThemNV = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        JBSuaNV = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        JBXoaNV = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        JTEmployeeList = new javax.swing.JTable();
        JBFilter = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        JBLamMoi = new javax.swing.JButton();
        jLabel10 = new javax.swing.JLabel();
        JCBChucVu = new javax.swing.JComboBox<>();
        JCBPositionFilter = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        JRBDangLamViec = new javax.swing.JRadioButton();
        JRBDaNghiViec = new javax.swing.JRadioButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 204, 204));
        jPanel1.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        btnbh.setBackground(new java.awt.Color(255, 153, 153));
        btnbh.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        btnbh.setForeground(new java.awt.Color(255, 255, 255));
        btnbh.setText("Bán Hàng");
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

        jButton4.setBackground(new java.awt.Color(255, 153, 153));
        jButton4.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setText("Lịch Sử Hóa Đơn");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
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

        jLabel1.setBackground(new java.awt.Color(255, 204, 204));
        jLabel1.setFont(new java.awt.Font("Segoe UI Black", 0, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(102, 51, 0));
        jLabel1.setText("BE COFFEE");

        btnqlud.setBackground(new java.awt.Color(255, 153, 153));
        btnqlud.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        btnqlud.setForeground(new java.awt.Color(255, 255, 255));
        btnqlud.setText("Quản Lý Ưu Đãi");
        btnqlud.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnqludActionPerformed(evt);
            }
        });

        JBStatistic.setBackground(new java.awt.Color(255, 153, 153));
        JBStatistic.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        JBStatistic.setForeground(new java.awt.Color(255, 255, 255));
        JBStatistic.setText("Thống Kê Doanh Thu");
        JBStatistic.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBStatisticActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnqlnv, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnqltk, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnqlsp, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnbh, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnqlud, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(JBStatistic, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jLabel1)
                .addGap(27, 27, 27)
                .addComponent(btnbh, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35)
                .addComponent(btnqlsp, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(btnqlnv, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addComponent(btnqltk, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addComponent(btnqlud, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addComponent(JBStatistic, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel2.setBackground(new java.awt.Color(255, 204, 204));
        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel3.setFont(new java.awt.Font("Segoe UI Black", 0, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 51, 51));
        jLabel3.setText("QUẢN LÝ NHÂN VIÊN");

        jLabel7.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        jLabel7.setText("Email:");

        JTFMaNV.setEditable(false);

        JRBNam.setSelected(true);
        JRBNam.setText("Nam");

        JRBNu.setText("Nữ");

        jLabel2.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        jLabel2.setText("Mã NV:");

        JBThemNV.setBackground(new java.awt.Color(255, 153, 153));
        JBThemNV.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        JBThemNV.setForeground(new java.awt.Color(255, 255, 255));
        JBThemNV.setText("Thêm Nhân Viên");
        JBThemNV.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBThemNVActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        jLabel4.setText("Họ và Tên:");

        JBSuaNV.setBackground(new java.awt.Color(255, 153, 153));
        JBSuaNV.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        JBSuaNV.setForeground(new java.awt.Color(255, 255, 255));
        JBSuaNV.setText("Sửa Nhân Viên");
        JBSuaNV.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBSuaNVActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        jLabel5.setText("Giới Tính:");

        JBXoaNV.setBackground(new java.awt.Color(255, 153, 153));
        JBXoaNV.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        JBXoaNV.setForeground(new java.awt.Color(255, 255, 255));
        JBXoaNV.setText("Xóa Nhân Viên");
        JBXoaNV.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBXoaNVActionPerformed(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        jLabel6.setText("SĐT:");

        JTEmployeeList.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(JTEmployeeList);

        JBFilter.setBackground(new java.awt.Color(255, 153, 153));
        JBFilter.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        JBFilter.setForeground(new java.awt.Color(255, 255, 255));
        JBFilter.setText("Lọc");
        JBFilter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBFilterActionPerformed(evt);
            }
        });

        jLabel9.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 51, 51));
        jLabel9.setText("Danh sách nhân viên");

        JBLamMoi.setBackground(new java.awt.Color(255, 153, 153));
        JBLamMoi.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        JBLamMoi.setForeground(new java.awt.Color(255, 255, 255));
        JBLamMoi.setText("Làm mới");
        JBLamMoi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBLamMoiActionPerformed(evt);
            }
        });

        jLabel10.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        jLabel10.setText("Chức vụ:");

        JCBChucVu.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Quản lý", "Nhân viên bán hàng", "Nhân viên phục vụ", "Nhân viên pha chế", "Nhân viên bảo vệ" }));

        JCBPositionFilter.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất cả chức vụ", "Quản lý", "Nhân viên bán hàng", "Nhân viên phục vụ", "Nhân viên pha chế", "Nhân viên bảo vệ" }));

        jLabel8.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        jLabel8.setText("Tình trạng:");

        JRBDangLamViec.setSelected(true);
        JRBDangLamViec.setText("Đang làm việc");
        JRBDangLamViec.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JRBDangLamViecActionPerformed(evt);
            }
        });

        JRBDaNghiViec.setText("Đã nghỉ việc");
        JRBDaNghiViec.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JRBDaNghiViecActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addGroup(jPanel2Layout.createSequentialGroup()
                                            .addGap(162, 162, 162)
                                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(jLabel4)
                                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                                            .addGap(22, 22, 22)
                                                            .addComponent(jLabel2)))
                                                    .addGap(51, 51, 51)
                                                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(JTFMaNV, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(JTFHoVaTen, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                                        .addComponent(jLabel7)
                                                        .addComponent(jLabel6))
                                                    .addGap(51, 51, 51)
                                                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                                        .addComponent(JTFSoDienThoai, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(JTFEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addGroup(jPanel2Layout.createSequentialGroup()
                                                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                    .addComponent(jLabel10))
                                                .addGroup(jPanel2Layout.createSequentialGroup()
                                                    .addGap(160, 160, 160)
                                                    .addComponent(jLabel8)))
                                            .addGap(51, 51, 51)
                                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addGroup(jPanel2Layout.createSequentialGroup()
                                                    .addComponent(JRBDangLamViec, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addGap(18, 18, 18)
                                                    .addComponent(JRBDaNghiViec, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addComponent(JCBChucVu, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addGap(171, 171, 171)
                                        .addComponent(jLabel5)
                                        .addGap(51, 51, 51)
                                        .addComponent(JRBNam, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(JRBNu, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(112, 112, 112)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(JBSuaNV, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(JBThemNV, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(JBXoaNV, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(JBLamMoi, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(0, 70, Short.MAX_VALUE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel9)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(JCBPositionFilter, javax.swing.GroupLayout.PREFERRED_SIZE, 204, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(JBFilter)))
                .addContainerGap())
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(325, 325, 325)
                .addComponent(jLabel3)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(33, 33, 33)
                        .addComponent(JBThemNV)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(JBSuaNV)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(JBXoaNV)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(JBLamMoi)
                        .addGap(96, 96, 96))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(JTFMaNV, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2))
                        .addGap(28, 28, 28)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4)
                            .addComponent(JTFHoVaTen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(JRBNu, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(JRBNam)
                                .addComponent(jLabel5)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(JRBDangLamViec)
                            .addComponent(JRBDaNghiViec)
                            .addComponent(jLabel8))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel10)
                            .addComponent(JCBChucVu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(JTFSoDienThoai, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel7)
                            .addComponent(JTFEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(6, 6, 6)))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(JBFilter)
                        .addComponent(JCBPositionFilter, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(1, 1, 1)
                        .addComponent(jLabel9)))
                .addGap(8, 8, 8)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 286, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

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

    private void JBThemNVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBThemNVActionPerformed
        try {
            this.validateForm(new String[]{});
            NhanVien nv = new NhanVien();
            nv.setTenNV(this.JTFHoVaTen.getText());
            nv.setSdt(this.JTFSoDienThoai.getText());
            if (this.JRBNam.isSelected()) {
                nv.setGioiTinh("Nam");
            } else {
                nv.setGioiTinh("Nữ");
            }
            if (this.JRBDangLamViec.isSelected()) {
                nv.setTinhTrang("Đang làm việc");
            } else {
                nv.setTinhTrang("Đã nghỉ việc");
            }
            nv.setEmail(this.JTFEmail.getText());
            nv.setChucVu(this.JCBChucVu.getSelectedItem().toString());
            NhanVienDAO.addEmployee(nv);
            fillTable(NhanVienDAO.getAllEmployees());
            resetForm();
            JOptionPane.showMessageDialog(null, "Thêm nhân viên thành công", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), ex.getClass().getSimpleName(), JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_JBThemNVActionPerformed

    private void JBFilterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBFilterActionPerformed
        this.resetForm();
        if (this.JCBPositionFilter.getSelectedItem().toString().equals("Tất cả chức vụ")) {
            this.fillTable(NhanVienDAO.getAllEmployees());
        } else {
            this.fillTable(NhanVienDAO.getEmployeesByPosition(this.JCBPositionFilter.getSelectedItem().toString()));
        }
    }//GEN-LAST:event_JBFilterActionPerformed

    private void btnqludActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnqludActionPerformed
        this.dispose();
        java.awt.EventQueue.invokeLater(() -> new QLUD().setVisible(true));
    }//GEN-LAST:event_btnqludActionPerformed

    private void JBLamMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBLamMoiActionPerformed
        fillTable(NhanVienDAO.getAllEmployees());
        resetForm();
    }//GEN-LAST:event_JBLamMoiActionPerformed

    private void JBSuaNVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBSuaNVActionPerformed
        try {
            this.validateForm(new String[]{});
            NhanVien nv = new NhanVien();
            nv.setMaNV(Integer.parseInt(this.JTFMaNV.getText()));
            nv.setTenNV(this.JTFHoVaTen.getText());
            nv.setSdt(this.JTFSoDienThoai.getText());
            if (this.JRBNam.isSelected()) {
                nv.setGioiTinh("Nam");
            } else {
                nv.setGioiTinh("Nữ");
            }
            if (this.JRBDangLamViec.isSelected()) {
                nv.setTinhTrang("Đang làm việc");
            } else {
                nv.setTinhTrang("Đã nghỉ việc");
            }
            nv.setEmail(this.JTFEmail.getText());
            nv.setChucVu(this.JCBChucVu.getSelectedItem().toString());
            NhanVienDAO.updateEmployee(nv);
            fillTable(NhanVienDAO.getAllEmployees());
            resetForm();
            JOptionPane.showMessageDialog(null, "Cập nhật thông tin nhân viên thành công", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
        } catch (InvalidInputException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), ex.getClass().getSimpleName(), JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_JBSuaNVActionPerformed

    private void JBXoaNVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBXoaNVActionPerformed
        try {
            NhanVienDAO.deleteEmployee(Integer.parseInt(this.JTFMaNV.getText()));
            fillTable(NhanVienDAO.getAllEmployees());
            resetForm();
            JOptionPane.showMessageDialog(null, "Xoá nhân viên thành công", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), ex.getClass().getSimpleName(), JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_JBXoaNVActionPerformed

    private void btnqlspActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnqlspActionPerformed
        this.dispose();
        java.awt.EventQueue.invokeLater(() -> new QLSP().setVisible(true));
    }//GEN-LAST:event_btnqlspActionPerformed

    private void btnqlnvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnqlnvActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnqlnvActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        this.dispose();
        java.awt.EventQueue.invokeLater(() -> new LSHD().setVisible(true));
    }//GEN-LAST:event_jButton4ActionPerformed

    private void JBStatisticActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBStatisticActionPerformed
        this.dispose();
        java.awt.EventQueue.invokeLater(() -> new TKDT().setVisible(true));        
    }//GEN-LAST:event_JBStatisticActionPerformed

    private void JRBDangLamViecActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JRBDangLamViecActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_JRBDangLamViecActionPerformed

    private void JRBDaNghiViecActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JRBDaNghiViecActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_JRBDaNghiViecActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton JBFilter;
    private javax.swing.JButton JBLamMoi;
    private javax.swing.JButton JBStatistic;
    private javax.swing.JButton JBSuaNV;
    private javax.swing.JButton JBThemNV;
    private javax.swing.JButton JBXoaNV;
    private javax.swing.JComboBox<String> JCBChucVu;
    private javax.swing.JComboBox<String> JCBPositionFilter;
    private javax.swing.JRadioButton JRBDaNghiViec;
    private javax.swing.JRadioButton JRBDangLamViec;
    private javax.swing.JRadioButton JRBNam;
    private javax.swing.JRadioButton JRBNu;
    private javax.swing.JTable JTEmployeeList;
    private javax.swing.JTextField JTFEmail;
    private javax.swing.JTextField JTFHoVaTen;
    private javax.swing.JTextField JTFMaNV;
    private javax.swing.JTextField JTFSoDienThoai;
    private javax.swing.JButton btnbh;
    private javax.swing.JButton btnqlnv;
    private javax.swing.JButton btnqlsp;
    private javax.swing.JButton btnqltk;
    private javax.swing.JButton btnqlud;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables

}
