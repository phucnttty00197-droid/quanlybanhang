/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vn.ptit.datn.view;

//import DAO.SanPhamDAO;
//import Model.SanPham;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;
import vn.ptit.datn.context.AppContext;
import vn.ptit.datn.dao.SanPhamDAO;
import vn.ptit.datn.exception.InvalidInputException;
import vn.ptit.datn.helper.Base64Helper;
import vn.ptit.datn.helper.NumberFormatHelper;
import vn.ptit.datn.model.SanPham;

/**
 *
 * @author ADMIN
 */
public class QLSP extends javax.swing.JFrame {
    private QLSP _this;
    private String imageBase64; 
    
    /**
     * Creates new form QLSP
     */
    public QLSP() {
        _this = this;
        initComponents();
        initTable();
        fillTable(SanPhamDAO.getAllProducts());
        ButtonGroup groupTinhTrang = new ButtonGroup();
        groupTinhTrang.add(this.JRBConHang);        
        groupTinhTrang.add(this.JRBHetHang);
        this.txtMaSP.setEditable(false);
        this.imageBase64 = null;
        this.JRBConHang.setSelected(true);
        if (AppContext.taikhoan.getQuyen().equals("sale")) {
            this.btnqlsp.setVisible(false);
            this.btnqlnv.setVisible(false);
            this.btnqltk.setVisible(false);
            this.btnqlud.setVisible(false);
            this.JBStatistic.setVisible(false);
        }
        this.txtDonGia.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                if (_this.txtDonGia.getText().isBlank()) {
                    return;
                }
                if (!_this.txtDonGia.getText().replaceAll(",", "").matches("^\\d+$")) {
                    JOptionPane.showMessageDialog(null, "Chỉ nhập được chữ số. Vui lòng nhập lại", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
                    _this.txtDonGia.setText("");
                    return;
                }
                _this.txtDonGia.setText(NumberFormatHelper.formatWithComma(_this.txtDonGia.getText().replaceAll(",", "")));
                if (!_this.txtDonGia.getText().matches("^^\\d{1,3}(,\\d{3})*$")) {
                    JOptionPane.showMessageDialog(null, "Chỉ nhập được chữ số. Vui lòng nhập lại", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
                    _this.txtDonGia.setText("");
                    return;
                }
            }
        });
    }
    
    private void initTable() {
      String[] cols = new String[]{"Mã sản phẩm", "Tên sản phẩm", "Đơn giá", "Tình trạng"};
      DefaultTableModel model = new DefaultTableModel() {
          @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
      };
      model.setColumnIdentifiers(cols);
      this.JTProductList.setModel(model);
      handleSelectRow();
    }
    
    private void fillTable(List<SanPham> productList) {
        DefaultTableModel model = (DefaultTableModel) this.JTProductList.getModel();
        model.setRowCount(0);
        productList.forEach((product) -> {
            model.addRow(new Object[] {
                product.getMaSP(),
                product.getTenSP(),
                NumberFormatHelper.formatWithComma(String.valueOf(product.getDonGia())),
                product.getTinhtrang()
            });
        });
        this.JTProductList.setModel(model);
    }

    private void handleSelectRow() {
        this.JTProductList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); // chỉ chọn 1 dòng
        this.JTProductList.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = this.JTProductList.getSelectedRow();
                if (selectedRow != -1) {
                    try {
                        int maSP = Integer.parseInt(this.JTProductList.getValueAt(selectedRow, 0).toString());
                        SanPham selectedProduct = SanPhamDAO.getProductByMaSP(maSP);
                        this.txtMaSP.setText(selectedProduct.getMaSP().toString());
                        this.txtTenSP.setText(selectedProduct.getTenSP());
                        this.txtDonGia.setText(NumberFormatHelper.formatWithComma(String.valueOf(selectedProduct.getDonGia())));
                        if (selectedProduct.getTinhtrang().equals("Còn hàng")) {
                            this.JRBConHang.setSelected(true);
                        } else {
                            this.JRBHetHang.setSelected(true);
                        }
                        this.imageBase64 = selectedProduct.getAnh();
                        this.JLImagePreview.setIcon(new ImageIcon(Base64Helper.decodeBase64ToImage(selectedProduct.getAnh())));
                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(null, ex.getMessage(), ex.getClass().getSimpleName(), JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });
    }
    
    private void resetForm() {
        this.txtMaSP.setText("");
        this.txtTenSP.setText("");
        this.txtDonGia.setText("");
        this.JRBConHang.setSelected(true);
        this.JLImagePreview.setIcon(new ImageIcon(getClass().getResource("/img/image-slash.png").getFile()));
        this.imageBase64 = null;
    }
    
    private void validateForm(String[] excludedFieldNames) throws InvalidInputException {
        if (!Arrays.asList(excludedFieldNames).contains("TenSP") && this.txtTenSP.getText().isBlank()) {
            throw new InvalidInputException("Tên sản phẩm không được bỏ trống");
        }
        
        if (!Arrays.asList(excludedFieldNames).contains("DonGia") && this.txtDonGia.getText().replaceAll(",", "").isBlank()) {
            throw new InvalidInputException("Đơn giá không được bỏ trống");
        }
        
        if (!Arrays.asList(excludedFieldNames).contains("DonGia") && !this.txtDonGia.getText().replaceAll(",", "").matches("^-?\\d+$")) {
            throw new InvalidInputException("Đơn giá phải là một con số");
        }
        
        if (Integer.parseInt(this.txtDonGia.getText().replaceAll(",", "")) < 0) {
            throw new InvalidInputException("Đơn giá phải là một con số không âm");
        }
        
        if (!Arrays.asList(excludedFieldNames).contains("Anh") && this.imageBase64 == null) {
            throw new InvalidInputException("Bạn chưa chọn ảnh cho sản phẩm");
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

        btgtrangthai = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        btnbanhang = new javax.swing.JButton();
        btnqlsp = new javax.swing.JButton();
        btnqlnv = new javax.swing.JButton();
        btnqlud = new javax.swing.JButton();
        btnqltk = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        btnlshd = new javax.swing.JButton();
        JBStatistic = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        lblMaSP = new javax.swing.JLabel();
        lblTenSP = new javax.swing.JLabel();
        lblDonGia = new javax.swing.JLabel();
        lblTinhTrang = new javax.swing.JLabel();
        txtMaSP = new javax.swing.JTextField();
        txtTenSP = new javax.swing.JTextField();
        txtDonGia = new javax.swing.JTextField();
        JRBConHang = new javax.swing.JRadioButton();
        JRBHetHang = new javax.swing.JRadioButton();
        JBAddProduct = new javax.swing.JButton();
        JBUpdateProduct = new javax.swing.JButton();
        JBRefresh = new javax.swing.JButton();
        lblMaSP1 = new javax.swing.JLabel();
        JBChooseImage = new javax.swing.JButton();
        JLImagePreview = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        JTProductList = new javax.swing.JTable();
        jLabel4 = new javax.swing.JLabel();
        JTFSearch = new javax.swing.JTextField();
        JBSearch = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 204, 204));
        jPanel1.setForeground(new java.awt.Color(51, 51, 255));
        jPanel1.setAutoscrolls(true);

        btnbanhang.setBackground(new java.awt.Color(255, 153, 153));
        btnbanhang.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        btnbanhang.setForeground(new java.awt.Color(255, 255, 255));
        btnbanhang.setText("Bán Hàng");
        btnbanhang.setPreferredSize(new java.awt.Dimension(50, 50));
        btnbanhang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnbanhangActionPerformed(evt);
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

        btnqlud.setBackground(new java.awt.Color(255, 153, 153));
        btnqlud.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        btnqlud.setForeground(new java.awt.Color(255, 255, 255));
        btnqlud.setText("Quản Lý Ưu Đãi");
        btnqlud.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnqludActionPerformed(evt);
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

        btnlshd.setBackground(new java.awt.Color(255, 153, 153));
        btnlshd.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        btnlshd.setForeground(new java.awt.Color(255, 255, 255));
        btnlshd.setText("Lịch Sử Hóa Đơn");
        btnlshd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnlshdActionPerformed(evt);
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
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnqlnv, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnqlud, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnqlsp, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnbanhang, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnqltk, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(jLabel7)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnlshd, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(JBStatistic))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel7)
                .addGap(35, 35, 35)
                .addComponent(btnbanhang, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(39, 39, 39)
                .addComponent(btnqlsp)
                .addGap(38, 38, 38)
                .addComponent(btnqlnv, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(38, 38, 38)
                .addComponent(btnlshd, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(36, 36, 36)
                .addComponent(btnqltk, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addComponent(btnqlud, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(38, 38, 38)
                .addComponent(JBStatistic)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel2.setBackground(new java.awt.Color(255, 204, 204));

        jLabel3.setFont(new java.awt.Font("Segoe UI Black", 0, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 51, 51));
        jLabel3.setText("QUẢN LÝ SẢN PHẨM");

        lblMaSP.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        lblMaSP.setText("Mã Sản Phẩm:");

        lblTenSP.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        lblTenSP.setText("Tên Sản Phẩm:");

        lblDonGia.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        lblDonGia.setText("Đơn giá:");

        lblTinhTrang.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        lblTinhTrang.setText("Tình trạng:");

        txtMaSP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtMaSPActionPerformed(evt);
            }
        });

        btgtrangthai.add(JRBConHang);
        JRBConHang.setText("Còn hàng");

        btgtrangthai.add(JRBHetHang);
        JRBHetHang.setText("Hết hàng");

        JBAddProduct.setBackground(new java.awt.Color(255, 153, 153));
        JBAddProduct.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        JBAddProduct.setForeground(new java.awt.Color(255, 255, 255));
        JBAddProduct.setText("Thêm Sản Phẩm");
        JBAddProduct.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBAddProductActionPerformed(evt);
            }
        });

        JBUpdateProduct.setBackground(new java.awt.Color(255, 153, 153));
        JBUpdateProduct.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        JBUpdateProduct.setForeground(new java.awt.Color(255, 255, 255));
        JBUpdateProduct.setText("Sửa  Sản Phẩm");
        JBUpdateProduct.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBUpdateProductActionPerformed(evt);
            }
        });

        JBRefresh.setBackground(new java.awt.Color(255, 153, 153));
        JBRefresh.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        JBRefresh.setForeground(new java.awt.Color(255, 255, 255));
        JBRefresh.setText("Làm mới");
        JBRefresh.setAutoscrolls(true);
        JBRefresh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBRefreshActionPerformed(evt);
            }
        });

        lblMaSP1.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        lblMaSP1.setText("Ảnh:");

        JBChooseImage.setText("Chọn ảnh");
        JBChooseImage.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBChooseImageActionPerformed(evt);
            }
        });

        JLImagePreview.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        JLImagePreview.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/image-slash.png"))); // NOI18N
        JLImagePreview.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        JLImagePreview.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        JTProductList.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(JTProductList);

        jLabel4.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 51, 51));
        jLabel4.setText("Danh sách sản phẩm");

        JBSearch.setBackground(new java.awt.Color(255, 153, 153));
        JBSearch.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        JBSearch.setForeground(new java.awt.Color(255, 255, 255));
        JBSearch.setText("Tìm kiếm");
        JBSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBSearchActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(47, 47, 47)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblMaSP)
                            .addComponent(lblTenSP)
                            .addComponent(lblDonGia)
                            .addComponent(lblTinhTrang))
                        .addGap(50, 50, 50)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(JRBConHang)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(lblMaSP1)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(JLImagePreview, javax.swing.GroupLayout.PREFERRED_SIZE, 271, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(19, 19, 19))
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addGap(40, 40, 40)
                                        .addComponent(JRBHetHang, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(JBChooseImage, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(110, 110, 110))))
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtTenSP)
                                    .addComponent(txtDonGia, javax.swing.GroupLayout.DEFAULT_SIZE, 222, Short.MAX_VALUE))
                                .addComponent(txtMaSP, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(22, 22, 22)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(JBRefresh, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(JBUpdateProduct, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(JBAddProduct, javax.swing.GroupLayout.Alignment.TRAILING)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(283, 283, 283)
                        .addComponent(jLabel3))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel4)
                        .addGap(444, 444, 444)
                        .addComponent(JTFSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(JBSearch))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane2)))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(jLabel3)
                .addGap(46, 46, 46)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(43, 43, 43)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(lblMaSP)
                                    .addComponent(txtMaSP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblMaSP1))
                                .addGap(24, 24, 24)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(lblTenSP)
                                    .addComponent(txtTenSP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(39, 39, 39)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(lblDonGia)
                                    .addComponent(txtDonGia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(4, 4, 4)
                                .addComponent(JBAddProduct)
                                .addGap(18, 18, 18)
                                .addComponent(JBUpdateProduct)
                                .addGap(18, 18, 18)
                                .addComponent(JBRefresh)))
                        .addGap(47, 47, 47)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblTinhTrang)
                            .addComponent(JRBConHang)
                            .addComponent(JRBHetHang)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(JLImagePreview, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(11, 11, 11)
                        .addComponent(JBChooseImage)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(JBSearch)
                    .addComponent(JTFSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE)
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
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnbanhangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnbanhangActionPerformed
        this.dispose();
        java.awt.EventQueue.invokeLater(() -> new Banhang().setVisible(true));
    }//GEN-LAST:event_btnbanhangActionPerformed

    private void btnqludActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnqludActionPerformed
        this.dispose();
        java.awt.EventQueue.invokeLater(() -> new QLUD().setVisible(true));
    }//GEN-LAST:event_btnqludActionPerformed

    private void btnqltkActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnqltkActionPerformed
        this.dispose();
        java.awt.EventQueue.invokeLater(() -> new QLTK().setVisible(true));
    }//GEN-LAST:event_btnqltkActionPerformed

    private void txtMaSPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMaSPActionPerformed
        
    }//GEN-LAST:event_txtMaSPActionPerformed

    private void JBUpdateProductActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBUpdateProductActionPerformed
        try {
            this.validateForm(new String[]{});
            SanPham sp = new SanPham();
            sp.setMaSP(Integer.parseInt(this.txtMaSP.getText()));      
            sp.setTenSP(this.txtTenSP.getText());
            sp.setDonGia(Long.parseLong(this.txtDonGia.getText().replaceAll(",", "")));
            sp.setAnh(this.imageBase64);
            if (this.JRBConHang.isSelected()) {
                sp.setTinhtrang("Còn hàng");
            } else {
                sp.setTinhtrang("Hết hàng");
            }
            SanPhamDAO.updateProduct(sp);
            fillTable(SanPhamDAO.getAllProducts());
            resetForm();
            JOptionPane.showMessageDialog(null, "Cập nhật thông tin sản phẩm thành công", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
        } catch (InvalidInputException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), ex.getClass().getSimpleName(), JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_JBUpdateProductActionPerformed

    private void JBAddProductActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBAddProductActionPerformed
         try {
            this.validateForm(new String[]{});
            SanPham sp = new SanPham();
            sp.setTenSP(this.txtTenSP.getText());
            sp.setDonGia(Long.parseLong(this.txtDonGia.getText().replaceAll(",", "")));
            sp.setAnh(this.imageBase64);
            if (this.JRBConHang.isSelected()) {
                sp.setTinhtrang("Còn hàng");
            } else {
                sp.setTinhtrang("Hết hàng");
            }
            SanPhamDAO.addProduct(sp);
            fillTable(SanPhamDAO.getAllProducts());
            resetForm();
            JOptionPane.showMessageDialog(null, "Thêm thông tin sản phẩm thành công", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), ex.getClass().getSimpleName(), JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_JBAddProductActionPerformed

    private void btnlshdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnlshdActionPerformed
        this.dispose();
        java.awt.EventQueue.invokeLater(() -> new LSHD().setVisible(true));
    }//GEN-LAST:event_btnlshdActionPerformed

    private void JBRefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBRefreshActionPerformed
        fillTable(SanPhamDAO.getAllProducts());
        resetForm();
    }//GEN-LAST:event_JBRefreshActionPerformed

    private void JBChooseImageActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBChooseImageActionPerformed
        JFileChooser fileChooser = new JFileChooser();
        FileNameExtensionFilter imageFilter = new FileNameExtensionFilter(
                "Chỉ chọn ảnh (jpg, png, jpeg, gif)", "jpg", "png", "jpeg", "gif");
        fileChooser.setFileFilter(imageFilter);
        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            try {
                File selectedFile = fileChooser.getSelectedFile();
                this.imageBase64 = Base64Helper.encodeFileToBase64(selectedFile);
                this.JLImagePreview.setIcon(new ImageIcon(Base64Helper.decodeBase64ToImage(this.imageBase64)));
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage(), ex.getClass().getSimpleName(), JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_JBChooseImageActionPerformed

    private void btnqlnvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnqlnvActionPerformed
        this.dispose();
        java.awt.EventQueue.invokeLater(() -> new QLNV().setVisible(true));
    }//GEN-LAST:event_btnqlnvActionPerformed

    private void btnqlspActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnqlspActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnqlspActionPerformed

    private void JBSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBSearchActionPerformed
        this.resetForm();
        if (this.JTFSearch.getText().isBlank()) {
            this.fillTable(SanPhamDAO.getAllProducts());
        } else {
            this.fillTable(SanPhamDAO.search(this.JTFSearch.getText()));
        }
    }//GEN-LAST:event_JBSearchActionPerformed

    private void JBStatisticActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBStatisticActionPerformed
        this.dispose();
        java.awt.EventQueue.invokeLater(() -> new TKDT().setVisible(true));        
    }//GEN-LAST:event_JBStatisticActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton JBAddProduct;
    private javax.swing.JButton JBChooseImage;
    private javax.swing.JButton JBRefresh;
    private javax.swing.JButton JBSearch;
    private javax.swing.JButton JBStatistic;
    private javax.swing.JButton JBUpdateProduct;
    private javax.swing.JLabel JLImagePreview;
    private javax.swing.JRadioButton JRBConHang;
    private javax.swing.JRadioButton JRBHetHang;
    private javax.swing.JTextField JTFSearch;
    private javax.swing.JTable JTProductList;
    private javax.swing.ButtonGroup btgtrangthai;
    private javax.swing.JButton btnbanhang;
    private javax.swing.JButton btnlshd;
    private javax.swing.JButton btnqlnv;
    private javax.swing.JButton btnqlsp;
    private javax.swing.JButton btnqltk;
    private javax.swing.JButton btnqlud;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblDonGia;
    private javax.swing.JLabel lblMaSP;
    private javax.swing.JLabel lblMaSP1;
    private javax.swing.JLabel lblTenSP;
    private javax.swing.JLabel lblTinhTrang;
    private javax.swing.JTextField txtDonGia;
    private javax.swing.JTextField txtMaSP;
    private javax.swing.JTextField txtTenSP;
    // End of variables declaration//GEN-END:variables
}
