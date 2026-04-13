/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vn.ptit.datn.view;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.event.TableModelEvent;
import javax.swing.table.DefaultTableModel;
import net.sf.jasperreports.engine.JREmptyDataSource;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.view.JasperViewer;
import vn.ptit.datn.context.AppContext;
import vn.ptit.datn.dao.ChiTietHoaDonDAO;
import vn.ptit.datn.dao.ChiTietUuDaiDAO;
import vn.ptit.datn.dao.HoaDonDAO;
import vn.ptit.datn.dao.SanPhamDAO;
import vn.ptit.datn.dao.UuDaiDAO;
import vn.ptit.datn.helper.DateHelper;
import vn.ptit.datn.helper.NumberFormatHelper;
import vn.ptit.datn.model.BillDetailDataset;
import vn.ptit.datn.model.ChiTietHoaDon;
import vn.ptit.datn.model.ChiTietHoaDonPK;
import vn.ptit.datn.model.HoaDon;
import vn.ptit.datn.model.SanPham;
import vn.ptit.datn.model.UuDai;

/**
 *
 * @author ADMIN
 */
public class Banhang extends javax.swing.JFrame {
    private Date createDate;
    private SanPham selectedProduct;
    private List<ChiTietHoaDon> billDetailList;
    private ChiTietHoaDon selectedBillDetail;
    private Long tongTien;
    private HoaDon selectedBill;
    private Banhang _this;

    /**
     * Creates new form QLSP
     */
    public  Banhang() {
        _this = this;
        initComponents();
        initTables();
        fillProductListTable();
        fillBillListTable();
        handleSelectRowOnProductTable();
        handleSelectRowOnBillDetailTable();
        handleSelectRowOnBillTable();
        this.createDate = null;
        this.selectedProduct = null;
        this.billDetailList = null;
        this.selectedBillDetail = null;
        this.tongTien = null;
        this.selectedBill = null;
        if (AppContext.taikhoan.getQuyen().equals("sale")) {
            this.btnqlsp.setVisible(false);
            this.btnqlnv.setVisible(false);
            this.btnqltk.setVisible(false);
            this.btnqlud.setVisible(false);
            this.JBStatistic.setVisible(false);
        }
        this.JTFTienKhachDua.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                if (_this.JTFTienKhachDua.getText().isBlank()) {
                    _this.JTFConThieu.setText("");
                    _this.JTFTienThua.setText("");
                    return;
                }
                if (!_this.JTFTienKhachDua.getText().replaceAll(",", "").matches("^\\d+$")) {
                    JOptionPane.showMessageDialog(null, "Chỉ nhập được chữ số. Vui lòng nhập lại", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
                    _this.JTFTienKhachDua.setText("");
                    _this.JTFConThieu.setText("");
                    _this.JTFTienThua.setText("");
                    return;
                }
                
                _this.JTFTienKhachDua.setText(NumberFormatHelper.formatWithComma(_this.JTFTienKhachDua.getText().replaceAll(",", "")));
                if (!_this.JTFTienKhachDua.getText().matches("^\\d{1,3}(,\\d{3})*$")) {
                    JOptionPane.showMessageDialog(null, "Chỉ nhập được chữ số. Vuòng nhập lại", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
                    _this.JTFTienKhachDua.setText("");
                    _this.JTFConThieu.setText("");
                    _this.JTFTienThua.setText("");
                    return;
                }
                long tienKhachDua = Long.parseLong(JTFTienKhachDua.getText().replaceAll(",", ""));
                long conThieu = _this.selectedBill.getTongTien() - tienKhachDua > 0 ? _this.selectedBill.getTongTien() - tienKhachDua : 0l;
                long tienThua = _this.selectedBill.getTongTien() - tienKhachDua < 0 ? -(_this.selectedBill.getTongTien() - tienKhachDua) : 0l;
                _this.JTFConThieu.setText(NumberFormatHelper.formatWithComma(String.valueOf(conThieu)));
                _this.JTFTienThua.setText(NumberFormatHelper.formatWithComma(String.valueOf(tienThua)));
            }
        });
    }          
    
    private void initTables() {
        DefaultTableModel productListmodel = new DefaultTableModel() {
          @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
      };
        productListmodel.setColumnIdentifiers(new String[]{"Mã sản phẩm", "Tên sản phẩm", "Đơn giá"});
        this.JTProductList.setModel(productListmodel);

        DefaultTableModel billListModel = new DefaultTableModel() {
          @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
      };
        billListModel.setColumnIdentifiers(new String[]{"Mã hoá đơn", "Tổng tiền", "Nhân viên tạo", "Thời điểm tạo"});
        this.JTBill.setModel(billListModel);

        
        DefaultTableModel billDetailModel = new DefaultTableModel() {
          @Override
            public boolean isCellEditable(int row, int column) {
                return column == 2;
            }
      };
        
        billDetailModel.setColumnIdentifiers(new String[]{"Mã sản phẩm", "Tên sản phẩm", "Số lượng", "Ưu đãi được áp dụng", "Giá gốc", "Số tiền giảm", "Tổng tiền"});
        billDetailModel.addTableModelListener(e -> {
            if (e.getType() == TableModelEvent.UPDATE) {
                int quantity =  Integer.parseInt(billDetailModel.getValueAt(e.getFirstRow(), e.getColumn()).toString());
                Optional<ChiTietHoaDon> cthd = this.billDetailList.stream().filter((billDetail) -> billDetail.getChiTietHoaDonPK().getMaSP() == Integer.parseInt(billDetailModel.getValueAt(e.getFirstRow(), 0).toString())).findFirst();
                if (cthd.isPresent()) {
                    cthd.get().setSoLuong(quantity);
                }
                this.fillBillDetailListTable();
            }
        });
        this.JTBillDetail.setModel(billDetailModel);
    }
    
    private void fillProductListTable() {
        List<SanPham> productList = SanPhamDAO.getAvailableProductList();
        DefaultTableModel model = (DefaultTableModel) this.JTProductList.getModel();
        model.setRowCount(0);
        if (productList != null) {
            productList.forEach((product) -> {
                model.addRow(new Object[] {
                    product.getMaSP(),
                    product.getTenSP(),
                    NumberFormatHelper.formatWithComma(String.valueOf(product.getDonGia())),
                });
            });
        }
        this.JTProductList.setModel(model);
    }
    
    private void fillBillListTable() {
        List<HoaDon> billList = HoaDonDAO.getAllBills().stream().filter(bill -> bill.getMaNhanVienTao().getMaNV() == AppContext.taikhoan.getMaNV().getMaNV() && !bill.getDaThanhToan()).toList();
        DefaultTableModel model = (DefaultTableModel) this.JTBill.getModel();
        model.setRowCount(0);
        if (billList != null) {
            billList.forEach((bill) -> {
                model.addRow(new Object[] {
                    bill.getMaHD().toString(),
                    NumberFormatHelper.formatWithComma(String.valueOf(bill.getTongTien())),
                    bill.getMaNhanVienTao().getTenNV(),
                    new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(bill.getThoiDiemTao())
                });
            });
        }
        this.JTBill.setModel(model);
    }
    
    private void fillBillDetailListTable(int maHD) {
        this.billDetailList = ChiTietHoaDonDAO.getBillDetailByBillCode(maHD);
        DefaultTableModel model = (DefaultTableModel) this.JTBillDetail.getModel();
        model.setRowCount(0);
        if (billDetailList != null) {
            billDetailList.forEach((billDetail) -> {
                long soTienGiam = 0l;
                if (billDetail.getMaUD() != null) {
                    soTienGiam = Math.round((float) Math.min(100, ChiTietUuDaiDAO.getPromotionDetailByMaSPAndMaUD(billDetail.getChiTietHoaDonPK().getMaSP(), billDetail.getMaUD().getMaUuDai()).getPhanTramGiam()) * billDetail.getDonGia() * billDetail.getSoLuong() / 100);
                }
                long tamTinh = Math.round((billDetail.getDonGia() * billDetail.getSoLuong() - soTienGiam));
                model.addRow(new Object[] {
                    String.valueOf(billDetail.getChiTietHoaDonPK().getMaSP()),
                    billDetail.getSanPham().getTenSP(),
                    String.valueOf(billDetail.getSoLuong()),
                    billDetail.getMaUD() != null ? billDetail.getMaUD().getTenUuDai() : null,
                    NumberFormatHelper.formatWithComma(String.valueOf(billDetail.getDonGia() * billDetail.getSoLuong())),
                    NumberFormatHelper.formatWithComma(String.valueOf(soTienGiam)),
                    NumberFormatHelper.formatWithComma(String.valueOf(tamTinh))
                });
            });
        }
        
        this.JTBillDetail.setModel(model);
    }
    
    private void fillBillDetailListTable() {
        DefaultTableModel model = (DefaultTableModel) this.JTBillDetail.getModel();
        model.setRowCount(0);
        if (billDetailList != null) {
            this.tongTien = 0l;
            billDetailList.forEach((billDetail) -> {
                long soTienGiam = 0l;
                if (billDetail.getMaUD() != null) {
                    soTienGiam = Math.round((float) Math.min(100, ChiTietUuDaiDAO.getPromotionDetailByMaSPAndMaUD(billDetail.getChiTietHoaDonPK().getMaSP(), billDetail.getMaUD().getMaUuDai()).getPhanTramGiam()) * billDetail.getDonGia() * billDetail.getSoLuong() / 100);
                }
                long tamTinh = Math.round((billDetail.getDonGia() * billDetail.getSoLuong() - soTienGiam));
                this.tongTien += tamTinh;
                model.addRow(new Object[] {
                    String.valueOf(billDetail.getChiTietHoaDonPK().getMaSP()),
                    SanPhamDAO.getProductByMaSP(billDetail.getChiTietHoaDonPK().getMaSP()).getTenSP(),
                    String.valueOf(billDetail.getSoLuong()),
                    billDetail.getMaUD() != null ? billDetail.getMaUD().getTenUuDai() : null,
                    NumberFormatHelper.formatWithComma(String.valueOf(billDetail.getDonGia() * billDetail.getSoLuong())),
                    NumberFormatHelper.formatWithComma(String.valueOf(soTienGiam)),
                    NumberFormatHelper.formatWithComma(String.valueOf(tamTinh))
                });
            });
        }
        this.JTBillDetail.setModel(model);
    }

    private void handleSelectRowOnProductTable() {
        this.JTProductList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); // chỉ chọn 1 dòng
        this.JTProductList.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = this.JTProductList.getSelectedRow();
                if (this.selectedBill == null && selectedRow != -1) {
                    this.selectedProduct = SanPhamDAO.getProductByMaSP((int) this.JTProductList.getValueAt(selectedRow, 0));
                    this.JBAddProductToBill.setEnabled(true);
                }
            }
        });
    }
    
    private void handleSelectRowOnBillDetailTable() {
        this.JTBillDetail.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); // chỉ chọn 1 dòng
        this.JTBillDetail.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = this.JTBillDetail.getSelectedRow();
                if (this.selectedBill == null && selectedRow != -1) {
                    this.selectedBillDetail =  this.billDetailList.get(selectedRow);
                    this.JBDeleteProductFromBill.setEnabled(true);
                }
            }
        });
    }
    
    private void handleSelectRowOnBillTable() {
        this.JTBill.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); // chỉ chọn 1 dòng
        this.JTBill.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = this.JTBill.getSelectedRow();
                if (selectedRow != -1) {
                    this.createDate = null;
                    this.tongTien = null;
                    this.selectedProduct = null;
                    this.billDetailList = null;
                    this.selectedBillDetail = null;
                    this.JBAddBill.setEnabled(false);   
                    this.JBAddProductToBill.setEnabled(false);
                    this.JBDeleteProductFromBill.setEnabled(false);
                    this.JBExportBill.setEnabled(true);
                    this.fillBillDetailListTable();
                    this.fillProductListTable();
                    this.selectedBill = HoaDonDAO.getBillByMaHD(Integer.parseInt(this.JTBill.getValueAt(selectedRow, 0).toString()));
                    this.fillBillDetailListTable(this.selectedBill.getMaHD());
                    this.JBPayment.setEnabled(true);
                    this.JTFTienKhachDua.setEnabled(true);
                    this.JTFConThieu.setEnabled(true);
                    this.JTFTienThua.setEnabled(true);
                }
            }
        });
    }
    
    private void refresh() {
        this.createDate = null;
        this.tongTien = null;
        this.selectedProduct = null;
        this.billDetailList = null;
        this.selectedBillDetail = null;
        this.JBAddBill.setEnabled(false);   
        this.JBAddProductToBill.setEnabled(false);
        this.JBDeleteProductFromBill.setEnabled(false);
        this.JBPayment.setEnabled(false);
        this.fillBillDetailListTable();
        this.fillBillListTable();
        this.fillProductListTable();
        this.selectedBill = null;
        this.JBExportBill.setEnabled(false);
        this.JTFTienKhachDua.setEnabled(false);
        this.JTFConThieu.setEnabled(false);
        this.JTFTienThua.setEnabled(false);
        this.JTFTienKhachDua.setText("");
        this.JTFConThieu.setText("");
        this.JTFTienThua.setText("");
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
        btnbanhang = new javax.swing.JButton();
        btnqlsp = new javax.swing.JButton();
        btnqlnv = new javax.swing.JButton();
        btnlshd = new javax.swing.JButton();
        btnqltk = new javax.swing.JButton();
        btnqlud = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        JBStatistic = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        JBDeleteProductFromBill = new javax.swing.JButton();
        JBPayment = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        JBAddProductToBill = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        JTProductList = new javax.swing.JTable();
        jScrollPane5 = new javax.swing.JScrollPane();
        JTBill = new javax.swing.JTable();
        jLabel6 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        JTBillDetail = new javax.swing.JTable();
        JBAddBill = new javax.swing.JButton();
        JBRefresh = new javax.swing.JButton();
        JBExportBill = new javax.swing.JButton();
        JTFTienKhachDua = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        JTFTienThua = new javax.swing.JTextField();
        JTFConThieu = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();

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

        btnqlud.setBackground(new java.awt.Color(255, 153, 153));
        btnqlud.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        btnqlud.setForeground(new java.awt.Color(255, 255, 255));
        btnqlud.setText("Quản Lý Ưu Đãi");
        btnqlud.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnqludActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Segoe UI Black", 0, 30)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(51, 51, 255));
        jLabel7.setText("BE COFFEE");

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
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel7)
                .addGap(39, 39, 39))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnqlnv, javax.swing.GroupLayout.DEFAULT_SIZE, 227, Short.MAX_VALUE)
                    .addComponent(btnlshd, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnqltk, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnqlsp, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnbanhang, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnqlud, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(JBStatistic, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel7)
                .addGap(26, 26, 26)
                .addComponent(btnbanhang, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(38, 38, 38)
                .addComponent(btnqlsp)
                .addGap(31, 31, 31)
                .addComponent(btnqlnv, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31)
                .addComponent(btnlshd, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(btnqltk, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(37, 37, 37)
                .addComponent(btnqlud, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(39, 39, 39)
                .addComponent(JBStatistic, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(304, Short.MAX_VALUE))
        );

        jPanel2.setBackground(new java.awt.Color(255, 204, 204));

        JBDeleteProductFromBill.setBackground(new java.awt.Color(255, 153, 153));
        JBDeleteProductFromBill.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        JBDeleteProductFromBill.setForeground(new java.awt.Color(255, 255, 255));
        JBDeleteProductFromBill.setText("Xoá khỏi hoá đơn");
        JBDeleteProductFromBill.setEnabled(false);
        JBDeleteProductFromBill.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBDeleteProductFromBillActionPerformed(evt);
            }
        });

        JBPayment.setBackground(new java.awt.Color(255, 153, 153));
        JBPayment.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        JBPayment.setForeground(new java.awt.Color(255, 255, 255));
        JBPayment.setText("Thanh Toán");
        JBPayment.setEnabled(false);
        JBPayment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBPaymentActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Segoe UI Black", 0, 26)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 51, 51));
        jLabel3.setText("BÁN HÀNG");

        jLabel4.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 51, 51));
        jLabel4.setText("Sản phẩm đang bán");

        JBAddProductToBill.setBackground(new java.awt.Color(255, 153, 153));
        JBAddProductToBill.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        JBAddProductToBill.setForeground(new java.awt.Color(255, 255, 255));
        JBAddProductToBill.setText("Thêm vào hoá đơn");
        JBAddProductToBill.setEnabled(false);
        JBAddProductToBill.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBAddProductToBillActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 51, 51));
        jLabel5.setText("Hoá đơn chờ");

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
        jScrollPane3.setViewportView(JTProductList);

        JTBill.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane5.setViewportView(JTBill);

        jLabel6.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 51, 51));
        jLabel6.setText("Chi tiết hoá đơn");

        JTBillDetail.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(JTBillDetail);

        JBAddBill.setBackground(new java.awt.Color(255, 153, 153));
        JBAddBill.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        JBAddBill.setForeground(new java.awt.Color(255, 255, 255));
        JBAddBill.setText("Thêm hóa đơn");
        JBAddBill.setEnabled(false);
        JBAddBill.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBAddBillActionPerformed(evt);
            }
        });

        JBRefresh.setBackground(new java.awt.Color(255, 153, 153));
        JBRefresh.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        JBRefresh.setForeground(new java.awt.Color(255, 255, 255));
        JBRefresh.setText("Làm mới");
        JBRefresh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBRefreshActionPerformed(evt);
            }
        });

        JBExportBill.setBackground(new java.awt.Color(255, 153, 153));
        JBExportBill.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        JBExportBill.setForeground(new java.awt.Color(255, 255, 255));
        JBExportBill.setText("Xem trước hoá đơn");
        JBExportBill.setEnabled(false);
        JBExportBill.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBExportBillActionPerformed(evt);
            }
        });

        JTFTienKhachDua.setEnabled(false);

        jLabel1.setText("Tiền khách đưa:");

        jLabel2.setText("Tiền thừa:");

        JTFTienThua.setEditable(false);
        JTFTienThua.setEnabled(false);

        JTFConThieu.setEditable(false);
        JTFConThieu.setEnabled(false);

        jLabel8.setText("Còn thiếu:");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel6, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel4)
                                        .addGroup(jPanel2Layout.createSequentialGroup()
                                            .addComponent(JBAddProductToBill)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(JBDeleteProductFromBill)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(JBRefresh))
                                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 436, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(JBAddBill, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                            .addGap(18, 18, 18)
                                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                .addGroup(jPanel2Layout.createSequentialGroup()
                                                    .addComponent(jLabel5)
                                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                    .addComponent(JBExportBill)
                                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                    .addComponent(JBPayment, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addComponent(jScrollPane5, javax.swing.GroupLayout.DEFAULT_SIZE, 529, Short.MAX_VALUE)
                                                .addGroup(jPanel2Layout.createSequentialGroup()
                                                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING)
                                                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                                        .addComponent(JTFTienThua, javax.swing.GroupLayout.DEFAULT_SIZE, 173, Short.MAX_VALUE)
                                                        .addComponent(JTFTienKhachDua))
                                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                    .addComponent(JTFConThieu)))))))))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(348, 348, 348)
                        .addComponent(jLabel3)))
                .addContainerGap(26, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(JBPayment)
                        .addComponent(jLabel5)
                        .addComponent(JBExportBill)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(JTFConThieu, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(JTFTienKhachDua, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(JTFTienThua, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 257, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(JBDeleteProductFromBill)
                        .addComponent(JBRefresh))
                    .addComponent(JBAddProductToBill))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(JBAddBill))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 394, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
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
        
    }//GEN-LAST:event_btnbanhangActionPerformed

    private void btnqltkActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnqltkActionPerformed
        this.dispose();
        java.awt.EventQueue.invokeLater(() -> new QLTK().setVisible(true));
    }//GEN-LAST:event_btnqltkActionPerformed

    private void JBPaymentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBPaymentActionPerformed
        try {
            if (this.JTFConThieu.getText().isBlank()|| Long.parseLong(this.JTFConThieu.getText().replaceAll(",", "")) > 0) {
                JOptionPane.showMessageDialog(null, String.format("Khách còn thiếu %s. Vui lòng yêu cầu khách trả tiền đủ", this.JTFConThieu.getText()), "Thông báo", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            this.selectedBill.setTienKhachDua(Long.parseLong(this.JTFTienKhachDua.getText().replaceAll(",", "")));
            this.selectedBill.setTienThua(Long.parseLong(this.JTFTienThua.getText().replaceAll(",", "")));
            HoaDonDAO.payment(this.selectedBill);
            this.refresh();
            JOptionPane.showMessageDialog(null, "Thanh toán hoá đơn thành công", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), ex.getClass().getSimpleName(), JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_JBPaymentActionPerformed

    private void JBDeleteProductFromBillActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBDeleteProductFromBillActionPerformed
        this.billDetailList.remove(this.selectedBillDetail);
        this.selectedBillDetail = null;
        this.JBDeleteProductFromBill.setEnabled(false);
        this.fillBillDetailListTable();
    }//GEN-LAST:event_JBDeleteProductFromBillActionPerformed

    private void btnqludActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnqludActionPerformed
        this.dispose();
        java.awt.EventQueue.invokeLater(() -> new QLUD().setVisible(true));
    }//GEN-LAST:event_btnqludActionPerformed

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

    private void JBAddBillActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBAddBillActionPerformed
        try {
            HoaDon hd = new HoaDon();
            hd.setTongTien(this.tongTien);
            hd.setThoiDiemTao(this.createDate);
            hd.setMaNhanVienTao(AppContext.taikhoan.getMaNV());
            HoaDonDAO.addBill(hd, this.billDetailList);
            this.refresh();
            JOptionPane.showMessageDialog(null, "Tạo hoá đơn thành công", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), ex.getClass().getSimpleName(), JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_JBAddBillActionPerformed

    private void JBRefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBRefreshActionPerformed
        this.refresh();

    }//GEN-LAST:event_JBRefreshActionPerformed

    private void JBAddProductToBillActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBAddProductToBillActionPerformed
        if (this.createDate == null) {
            this.createDate = new Date();
        }
        if (this.billDetailList == null) {
            this.billDetailList = new ArrayList();
        }
        
        Optional<ChiTietHoaDon> existedBillDetail = this.billDetailList.stream().filter((billDetail) -> billDetail.getChiTietHoaDonPK().getMaSP() == this.selectedProduct.getMaSP()).findFirst();
        if (existedBillDetail.isPresent()) {
            existedBillDetail.get().setSoLuong(existedBillDetail.get().getSoLuong() + 1);
        } else {
            // Đầu tiên tìm ra tất cả ưu đãi của sản phẩm đó
            List<UuDai> promotions = UuDaiDAO.getPromotionListOfProduct(this.selectedProduct.getMaSP());
            // Lọc ra những ưu đãi mà thời điểm hiện tại nằm trong khoảng thời gian bắt đầu và kết thúc của ưu đãi
            // Thời điểm hiện tại
            Calendar target = Calendar.getInstance();
            target.setTime(new Date());
            List<UuDai> activePromotions = promotions.stream()
                    .filter((promotion) -> {
                        // Thời điểm bắt đầu
                        Calendar start = Calendar.getInstance();
                        start.setTime(promotion.getNgayBatDau());
                            
                        // Thời điểm kết thúc
                        Calendar end = Calendar.getInstance();
                        end.setTime(promotion.getNgayKetThuc());
                        return DateHelper.isWithinRange(target, start, end);
                    })
                    .toList();
            Optional<UuDai> uuDaiLonNhat = activePromotions.stream()
                    .max(Comparator.comparing((ud) -> ChiTietUuDaiDAO.getPromotionDetailByMaSPAndMaUD(this.selectedProduct.getMaSP(), ud.getMaUuDai()).getPhanTramGiam()));
                
            ChiTietHoaDon cthd = new ChiTietHoaDon();
            ChiTietHoaDonPK cthdPK = new ChiTietHoaDonPK();
            cthdPK.setMaSP(this.selectedProduct.getMaSP());
            cthd.setChiTietHoaDonPK(cthdPK);
            cthd.setDonGia(this.selectedProduct.getDonGia());
            cthd.setSoLuong(1);
            if (uuDaiLonNhat.isPresent()) {
                cthd.setMaUD(uuDaiLonNhat.get());
            }
            this.billDetailList.add(cthd);
        }
        
        fillBillDetailListTable();
        this.JBAddBill.setEnabled(true);
    }//GEN-LAST:event_JBAddProductToBillActionPerformed

    private void JBExportBillActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBExportBillActionPerformed
        try {
            if (this.JTFTienKhachDua.getText().replaceAll(",", "").isBlank()) {
                throw new Exception("Vui lòng nhập số tiền khách đưa trước khi sử dụng tính năng này");
            }
            if (Long.parseLong(this.JTFConThieu.getText().replaceAll(",", "")) != 0) {
                throw new Exception("Chỉ có thể xem trước hoá đơn khi số tiền khách đưa đủ");
            }
            JasperReport report = JasperCompileManager.compileReport(getClass().getResource("/reports/HoaDon.jrxml").getFile());
            Map<String, Object> parameters = new HashMap<>();
            parameters.put("soHD", this.selectedBill.getMaHD());
            parameters.put("thoiDiemTao", new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(this.selectedBill.getThoiDiemTao()));
            parameters.put("maNVTao", this.selectedBill.getMaNhanVienTao().getMaNV());
            parameters.put("tenNVTao", this.selectedBill.getMaNhanVienTao().getTenNV());
            parameters.put("tongThanhToan", NumberFormatHelper.formatWithComma(String.valueOf(this.selectedBill.getTongTien())) + "đ");
            parameters.put("tienKhachDua", this.JTFTienKhachDua.getText() + "đ");
            parameters.put("tienThua", this.JTFTienThua.getText() + "đ");
            List<BillDetailDataset> billDetailDataset = new ArrayList();
            ChiTietHoaDonDAO.getBillDetailByBillCode(this.selectedBill.getMaHD())
                    .forEach((cthd) -> {
                        long soTienGiam = 0l;
                        if (cthd.getMaUD() != null) {
                            soTienGiam = Math.round((float) Math.min(100, ChiTietUuDaiDAO.getPromotionDetailByMaSPAndMaUD(cthd.getChiTietHoaDonPK().getMaSP(), cthd.getMaUD().getMaUuDai()).getPhanTramGiam()) * cthd.getDonGia() * cthd.getSoLuong() / 100);
                        }
                        long tamTinh = Math.round((cthd.getDonGia() * cthd.getSoLuong() - soTienGiam));
                        BillDetailDataset billDetailDS = new BillDetailDataset();
                        billDetailDS.setMaSP(cthd.getChiTietHoaDonPK().getMaSP());
                        billDetailDS.setTenSP(cthd.getSanPham().getTenSP());
                        billDetailDS.setSoLuong(cthd.getSoLuong());
                        billDetailDS.setTenUD(cthd.getMaUD() != null ? cthd.getMaUD().getTenUuDai() : "");
                        billDetailDS.setGiaGoc(NumberFormatHelper.formatWithComma(String.valueOf(cthd.getDonGia() * cthd.getSoLuong())) + "đ");
                        billDetailDS.setSoTienGiam(NumberFormatHelper.formatWithComma(String.valueOf(soTienGiam)) + "đ");
                        billDetailDS.setTongTien(NumberFormatHelper.formatWithComma(String.valueOf(tamTinh)) + "đ");
                        billDetailDataset.add(billDetailDS);
                    });
            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(billDetailDataset);
            parameters.put("ChiTietHoaDonDS", dataSource);
            JasperPrint print = JasperFillManager.fillReport(report, parameters, new JREmptyDataSource());
            JasperViewer.viewReport(print, false);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), ex.getClass().getSimpleName(), JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_JBExportBillActionPerformed

    private void JBStatisticActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBStatisticActionPerformed
        this.dispose();
        java.awt.EventQueue.invokeLater(() -> new TKDT().setVisible(true));        
    }//GEN-LAST:event_JBStatisticActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton JBAddBill;
    private javax.swing.JButton JBAddProductToBill;
    private javax.swing.JButton JBDeleteProductFromBill;
    private javax.swing.JButton JBExportBill;
    private javax.swing.JButton JBPayment;
    private javax.swing.JButton JBRefresh;
    private javax.swing.JButton JBStatistic;
    private javax.swing.JTable JTBill;
    private javax.swing.JTable JTBillDetail;
    private javax.swing.JTextField JTFConThieu;
    private javax.swing.JTextField JTFTienKhachDua;
    private javax.swing.JTextField JTFTienThua;
    private javax.swing.JTable JTProductList;
    private javax.swing.JButton btnbanhang;
    private javax.swing.JButton btnlshd;
    private javax.swing.JButton btnqlnv;
    private javax.swing.JButton btnqlsp;
    private javax.swing.JButton btnqltk;
    private javax.swing.JButton btnqlud;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane5;
    // End of variables declaration//GEN-END:variables
}
