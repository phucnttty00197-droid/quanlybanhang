/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vn.ptit.datn.view;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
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
import vn.ptit.datn.exception.InvalidInputException;
import vn.ptit.datn.helper.NumberFormatHelper;
import vn.ptit.datn.model.BillDetailDataset;
import vn.ptit.datn.model.ChiTietHoaDon;
import vn.ptit.datn.model.HoaDon;
/**
 *
 * @author ADMIN
 */
public class LSHD extends javax.swing.JFrame {
    private LSHD _this;
    private List<ChiTietHoaDon> billDetailList;
    private HoaDon selectedBill;
    
    /**
     * Creates new form QLHD
     */
    public LSHD() {
        _this = this;
        initComponents();
        initTables();
        fillBillListTable(HoaDonDAO.getAllBills());
        handleSelectRowOnBillTable();
        initCombobox();
        this.selectedBill = null;
        this.billDetailList = null;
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
    
     private void initTables() {
        DefaultTableModel billListModel = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        billListModel.setColumnIdentifiers(new String[]{"Mã hoá đơn", "Tổng tiền", "Tiền khách đưa", "Tiền thừa", "Thời điểm tạo", "Tình trạng", "Nhân viên tạo"});
        this.JTBill.setModel(billListModel);
        
        DefaultTableModel billDetailModel = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        billDetailModel.setColumnIdentifiers(new String[]{"Mã sản phẩm", "Tên sản phẩm", "Số lượng", "Ưu đãi được áp dụng", "Giá gốc", "Số tiền giảm", "Tổng tiền"});
        this.JTBillDetail.setModel(billDetailModel);
    }
     
    private void fillBillListTable(List<HoaDon> billList) {
        if (!AppContext.taikhoan.getQuyen().equals("admin")) {
            billList = billList.stream().filter(bill -> bill.getMaNhanVienTao().getMaNV() == AppContext.taikhoan.getMaNV().getMaNV()).toList();
        }
        DefaultTableModel model = (DefaultTableModel) this.JTBill.getModel();
        model.setRowCount(0);
        if (billList != null) {
            billList.forEach((bill) -> {
                model.addRow(new Object[] {
                    bill.getMaHD().toString(),
                    NumberFormatHelper.formatWithComma(String.valueOf(bill.getTongTien())),
                    bill.getTienKhachDua() != null ? NumberFormatHelper.formatWithComma(String.valueOf(bill.getTienKhachDua())) : null,
                    bill.getTienThua() != null ? NumberFormatHelper.formatWithComma(String.valueOf(bill.getTienThua())) : null,
                    new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(bill.getThoiDiemTao()),
                    bill.getDaThanhToan() ? "Đã thanh toán" : "Chưa thanh toán",
                    bill.getMaNhanVienTao().getTenNV()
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
    
    private void handleSelectRowOnBillTable() {
        this.JTBill.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); // chỉ chọn 1 dòng
        this.JTBill.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = this.JTBill.getSelectedRow();
                if (selectedRow != -1) {
                    this.selectedBill = HoaDonDAO.getBillByMaHD(Integer.parseInt(this.JTBill.getValueAt(selectedRow, 0).toString()));
                    this.fillBillDetailListTable(this.selectedBill.getMaHD());
                    this.JBExportBill.setEnabled(true);
                }
            }
        });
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

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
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
        jLabel3 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        JTBill = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        JTBillDetail = new javax.swing.JTable();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        JCBFromDate = new javax.swing.JComboBox<>();
        JCBFromMonth = new javax.swing.JComboBox<>();
        JCBFromYear = new javax.swing.JComboBox<>();
        JBFilter = new javax.swing.JButton();
        JBRefresh = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        JCBToDate = new javax.swing.JComboBox<>();
        JCBToMonth = new javax.swing.JComboBox<>();
        JCBToYear = new javax.swing.JComboBox<>();
        JBExportBill = new javax.swing.JButton();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(jTable1);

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
                .addGap(23, 23, 23))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnqlnv, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnlshd, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnqltk, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnqlsp, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnbanhang, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnqlud, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(JBStatistic, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel7)
                .addGap(33, 33, 33)
                .addComponent(btnbanhang, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(41, 41, 41)
                .addComponent(btnqlsp)
                .addGap(42, 42, 42)
                .addComponent(btnqlnv, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31)
                .addComponent(btnlshd, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(btnqltk, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(40, 40, 40)
                .addComponent(btnqlud, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(JBStatistic)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel2.setBackground(new java.awt.Color(255, 204, 204));

        jLabel3.setFont(new java.awt.Font("Segoe UI Black", 0, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 51, 51));
        jLabel3.setText("LỊCH SỬ HÓA ĐƠN");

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
        jScrollPane3.setViewportView(JTBill);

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
        jScrollPane2.setViewportView(JTBillDetail);

        jLabel5.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 51, 51));
        jLabel5.setText("Chi tiết hoá đơn");

        jLabel6.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 51, 51));
        jLabel6.setText("Danh sách hoá đơn");

        JCBFromDate.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        JCBFromMonth.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        JCBFromMonth.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JCBFromMonthActionPerformed(evt);
            }
        });

        JCBFromYear.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        JBFilter.setBackground(new java.awt.Color(255, 153, 153));
        JBFilter.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        JBFilter.setForeground(new java.awt.Color(255, 255, 255));
        JBFilter.setText("Lọc");
        JBFilter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBFilterActionPerformed(evt);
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

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("Từ ngày:");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("Đến hết ngày:");

        JCBToDate.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        JCBToMonth.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        JCBToMonth.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JCBToMonthActionPerformed(evt);
            }
        });

        JCBToYear.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        JBExportBill.setBackground(new java.awt.Color(255, 153, 153));
        JBExportBill.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        JBExportBill.setForeground(new java.awt.Color(255, 255, 255));
        JBExportBill.setText("Xuất hoá đơn");
        JBExportBill.setEnabled(false);
        JBExportBill.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBExportBillActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(384, 384, 384)
                .addComponent(jLabel3)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane2)
                            .addComponent(jLabel5))
                        .addContainerGap())
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel6)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 340, Short.MAX_VALUE)
                                .addComponent(JBRefresh, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(JBExportBill))
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 732, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 36, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                .addComponent(JCBFromDate, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(JCBFromMonth, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(JCBFromYear, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 256, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 256, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                .addComponent(JCBToDate, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(JBFilter, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(81, 81, 81))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                        .addComponent(JCBToMonth, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(JCBToYear, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                        .addGap(30, 30, 30))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(JBRefresh, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(JBExportBill, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(JCBFromMonth, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(JCBFromDate, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(JCBFromYear))
                        .addGap(18, 18, 18)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(JCBToMonth, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(JCBToDate, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(JCBToYear))
                        .addGap(18, 18, 18)
                        .addComponent(JBFilter, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(55, 55, 55))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 229, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 18, Short.MAX_VALUE)))
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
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

        jPanel1.getAccessibleContext().setAccessibleName("Lịch Sử Hóa Đơn");

        getAccessibleContext().setAccessibleName("Lịch Sử Hóa Đơn");

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnbanhangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnbanhangActionPerformed
        this.dispose();
        java.awt.EventQueue.invokeLater(() -> new Banhang().setVisible(true));
    }//GEN-LAST:event_btnbanhangActionPerformed

    private void btnqltkActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnqltkActionPerformed
        this.dispose();
        java.awt.EventQueue.invokeLater(() -> new QLTK().setVisible(true));
    }//GEN-LAST:event_btnqltkActionPerformed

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
        
    }//GEN-LAST:event_btnlshdActionPerformed

    private void JBFilterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBFilterActionPerformed
        try {
            this.validateFilterForm();
            ((DefaultTableModel) this.JTBillDetail.getModel()).setRowCount(0);
            this.JBExportBill.setEnabled(false);
            LocalDate from = LocalDate.of(Integer.parseInt(this.JCBFromYear.getSelectedItem().toString()), Integer.parseInt(this.JCBFromMonth.getSelectedItem().toString()), Integer.parseInt(this.JCBFromDate.getSelectedItem().toString()));
            LocalDate to = LocalDate.of(Integer.parseInt(this.JCBToYear.getSelectedItem().toString()), Integer.parseInt(this.JCBToMonth.getSelectedItem().toString()), Integer.parseInt(this.JCBToDate.getSelectedItem().toString()));
            this.fillBillListTable(HoaDonDAO.getInvoiceBetween(java.sql.Date.valueOf(from), java.sql.Date.valueOf(to)));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), ex.getClass().getSimpleName(), JOptionPane.ERROR_MESSAGE);
        }
        
    }//GEN-LAST:event_JBFilterActionPerformed

    private void JBRefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBRefreshActionPerformed
        this.fillBillListTable(HoaDonDAO.getAllBills());
        ((DefaultTableModel) this.JTBillDetail.getModel()).setRowCount(0);
        this.initCombobox();
        this.JBExportBill.setEnabled(false);
    }//GEN-LAST:event_JBRefreshActionPerformed

    private void JCBFromMonthActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JCBFromMonthActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_JCBFromMonthActionPerformed

    private void JCBToMonthActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JCBToMonthActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_JCBToMonthActionPerformed

    private void JBExportBillActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBExportBillActionPerformed
        try {
            if (!this.selectedBill.getDaThanhToan()) {
                throw new Exception("Hoá đơn chưa thanh toán không thể xuất hoá đơn");
            }
            JasperReport report = JasperCompileManager.compileReport(getClass().getResource("/reports/HoaDon.jrxml").getFile());
            Map<String, Object> parameters = new HashMap<>();
            parameters.put("soHD", this.selectedBill.getMaHD());
            parameters.put("thoiDiemTao", new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(this.selectedBill.getThoiDiemTao()));
            parameters.put("maNVTao", this.selectedBill.getMaNhanVienTao().getMaNV());
            parameters.put("tenNVTao", this.selectedBill.getMaNhanVienTao().getTenNV());
            parameters.put("tongThanhToan", NumberFormatHelper.formatWithComma(String.valueOf(this.selectedBill.getTongTien())) + "đ");
            parameters.put("tienKhachDua", NumberFormatHelper.formatWithComma(String.valueOf(this.selectedBill.getTienKhachDua())) + "đ");
            parameters.put("tienThua", NumberFormatHelper.formatWithComma(String.valueOf(this.selectedBill.getTienThua())) + "đ");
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
    private javax.swing.JButton JBExportBill;
    private javax.swing.JButton JBFilter;
    private javax.swing.JButton JBRefresh;
    private javax.swing.JButton JBStatistic;
    private javax.swing.JComboBox<String> JCBFromDate;
    private javax.swing.JComboBox<String> JCBFromMonth;
    private javax.swing.JComboBox<String> JCBFromYear;
    private javax.swing.JComboBox<String> JCBToDate;
    private javax.swing.JComboBox<String> JCBToMonth;
    private javax.swing.JComboBox<String> JCBToYear;
    private javax.swing.JTable JTBill;
    private javax.swing.JTable JTBillDetail;
    private javax.swing.JButton btnbanhang;
    private javax.swing.JButton btnlshd;
    private javax.swing.JButton btnqlnv;
    private javax.swing.JButton btnqlsp;
    private javax.swing.JButton btnqltk;
    private javax.swing.JButton btnqlud;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables
}
