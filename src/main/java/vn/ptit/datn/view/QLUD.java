/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vn.ptit.datn.view;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import vn.ptit.datn.context.AppContext;
import vn.ptit.datn.dao.ChiTietUuDaiDAO;
import vn.ptit.datn.dao.SanPhamDAO;
import vn.ptit.datn.dao.UuDaiDAO;
import vn.ptit.datn.exception.InvalidInputException;
import vn.ptit.datn.model.ChiTietUuDai;
import vn.ptit.datn.model.ChiTietUuDaiPK;
import vn.ptit.datn.model.UuDai;

/**
 *
 * @author ASUS
 */
public class QLUD extends javax.swing.JFrame {
    private QLUD _this;
    private UuDai selectedPromotion;
    private ChiTietUuDai selectedPromotionDetail;
    
    /**
     * Creates new form QLUD
     */
    public QLUD() {
        _this = this;
        initComponents();
        initTables();
        Calendar cal = Calendar.getInstance();
        fillComboboxs(cal.get(Calendar.DAY_OF_MONTH), cal.get(Calendar.MONTH) + 1, cal.get(Calendar.YEAR));
        fillPromotionTable();
        handleSelectRowOnPromotionTable();
        handleSelectRowOnPromotionDetailTable();
        if (AppContext.taikhoan.getQuyen().equals("sale")) {
            this.btnqlsp.setVisible(false);
            this.btnqlnv.setVisible(false);
            this.btnqltk.setVisible(false);
            this.btnqlud.setVisible(false);
            this.JBStatistic.setVisible(false);
        }
        this.JCBStartMonth.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                NgayThangNam nt = new NgayThangNam(Integer.parseInt(_this.JCBStartDate.getSelectedItem().toString()), Integer.parseInt(_this.JCBStartMonth.getSelectedItem().toString()), Integer.parseInt(_this.JCBStartYear.getSelectedItem().toString()));
                _this.JCBStartDate.setModel(nt.getNgay());    
                _this.JCBStartMonth.setModel(nt.getThang());
                _this.JCBStartYear.setModel(nt.getNam());
            }
        });
        this.JCBStartYear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                NgayThangNam nt = new NgayThangNam(Integer.parseInt(_this.JCBStartDate.getSelectedItem().toString()), Integer.parseInt(_this.JCBStartMonth.getSelectedItem().toString()), Integer.parseInt(_this.JCBStartYear.getSelectedItem().toString()));
                _this.JCBStartDate.setModel(nt.getNgay());    
                _this.JCBStartMonth.setModel(nt.getThang());
                _this.JCBStartYear.setModel(nt.getNam());
            }
        });
        this.JCBEndMonth.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                NgayThangNam nt = new NgayThangNam(Integer.parseInt(_this.JCBEndDate.getSelectedItem().toString()), Integer.parseInt(_this.JCBEndMonth.getSelectedItem().toString()), Integer.parseInt(_this.JCBEndYear.getSelectedItem().toString()));
                _this.JCBEndDate.setModel(nt.getNgay());    
                _this.JCBEndMonth.setModel(nt.getThang());
                _this.JCBEndYear.setModel(nt.getNam());
            }
        });
        this.JCBEndYear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                NgayThangNam nt = new NgayThangNam(Integer.parseInt(_this.JCBEndDate.getSelectedItem().toString()), Integer.parseInt(_this.JCBEndMonth.getSelectedItem().toString()), Integer.parseInt(_this.JCBEndYear.getSelectedItem().toString()));
                _this.JCBEndDate.setModel(nt.getNgay());    
                _this.JCBEndMonth.setModel(nt.getThang());
                _this.JCBEndYear.setModel(nt.getNam());
            }
        });
        this.selectedPromotion = null;
    }
    
    private void fillComboboxs(int ngay, int thang, int nam) {
        NgayThangNam nt = new NgayThangNam(ngay, thang, nam);
        // Ngày bắt đầu
        this.JCBStartDate.setModel(nt.getNgay());    
        this.JCBStartMonth.setModel(nt.getThang());
        this.JCBStartYear.setModel(nt.getNam());
        
        //Ngày kết thúc
        NgayThangNam nt1 = new NgayThangNam(ngay + 1, thang, nam);
        this.JCBEndDate.setModel(nt1.getNgay());        
        this.JCBEndMonth.setModel(nt1.getThang());
        this.JCBEndYear.setModel(nt1.getNam());
        
        // Combobox sản phẩm
        this.JCBSPAD.removeAllItems();
        SanPhamDAO.getAllProducts().forEach((prod) -> {
            this.JCBSPAD.addItem(prod.getMaSP() + " - " + prod.getTenSP());
        });
        
    }
    
    private void initTables() {
        DefaultTableModel promotionListModel = new DefaultTableModel() {
            @Override
              public boolean isCellEditable(int row, int column) {
                  return false;
              }
        };
        promotionListModel.setColumnIdentifiers(new String[]{"Mã ưu đãi", "Tên ưu đãi", "Ngày bắt đầu", "Ngày kết thúc"});
        this.JTUuDai.setModel(promotionListModel);

        
        DefaultTableModel prmotionDetailModel = new DefaultTableModel() {
          @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
      };
        prmotionDetailModel.setColumnIdentifiers(new String[]{"Mã sản phẩm", "Tên sản phẩm", "Phần trăm giảm"});
        this.JTCTUD.setModel(prmotionDetailModel);
    }
    
    private void fillPromotionTable() {
        List<UuDai> productList = UuDaiDAO.getAllPromotions();
        DefaultTableModel model = (DefaultTableModel) this.JTUuDai.getModel();
        model.setRowCount(0);
        productList.forEach((prmt) -> {
            model.addRow(new Object[] {
                prmt.getMaUuDai(),
                prmt.getTenUuDai(),
                new SimpleDateFormat("dd/MM/yyyy").format(prmt.getNgayBatDau()),
                new SimpleDateFormat("dd/MM/yyyy").format(prmt.getNgayKetThuc()),
            });
        });
        this.JTUuDai.setModel(model);
    }
    
    private void fillPromotionDetailTable(int maUD) {
        List<ChiTietUuDai> promotionDetailList = ChiTietUuDaiDAO.getPromotionsDetailByMaUD(maUD);
        DefaultTableModel model = (DefaultTableModel) this.JTCTUD.getModel();
        model.setRowCount(0);
        promotionDetailList.forEach((ctud) -> {
            model.addRow(new Object[] {
                ctud.getChiTietUuDaiPK().getMaSP(),
                SanPhamDAO.getProductByMaSP(ctud.getChiTietUuDaiPK().getMaSP()).getTenSP(),
                ctud.getPhanTramGiam()
            });
        });
        this.JTCTUD.setModel(model);
    }
    
    private void handleSelectRowOnPromotionTable() {
        this.JTUuDai.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); // chỉ chọn 1 dòng
        this.JTUuDai.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = this.JTUuDai.getSelectedRow();
                if (selectedRow != -1) {
                    int maUD = Integer.parseInt(this.JTUuDai.getValueAt(selectedRow, 0).toString());
                    UuDai selectedPromotion = UuDaiDAO.getPromotionByMaUD(maUD);
                    this.JTFMaUD.setText(selectedPromotion.getMaUuDai().toString());
                    this.JTFTenUD.setText(selectedPromotion.getTenUuDai());
                    this.JTAMoTa.setText(selectedPromotion.getMota());
                    this.setValueForStartDatePicker(selectedPromotion.getNgayBatDau());
                    this.setValueForEndDatePicker(selectedPromotion.getNgayKetThuc());
                    this.JBUpdateUD.setEnabled(true);
                    this.JBXoaUD.setEnabled(true);
                    this.selectedPromotion = selectedPromotion;
                    this.JBThemUD.setEnabled(false);
                    this.JCBStartDate.setEnabled(false);
                    this.JCBStartMonth.setEnabled(false);
                    this.JCBStartYear.setEnabled(false);
                    this.JCBEndDate.setEnabled(false);
                    this.JCBEndMonth.setEnabled(false);
                    this.JCBEndYear.setEnabled(false);
                    this.JBThemCTUD.setEnabled(true);
                    this.JBRefreshPromotionDetail.setEnabled(true);
                    this.JBXoaCTUD.setEnabled(false);
                    this.JCBSPAD.setSelectedIndex(0);
                    this.JTFPhanTramGiam.setText("");
                    // Hiẻn thị chi tiết ưu đãi
                    this.fillPromotionDetailTable(maUD);
                }
            }
        });
    }
    
    private void handleSelectRowOnPromotionDetailTable() {
        this.JTCTUD.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); // chỉ chọn 1 dòng
        this.JTCTUD.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = this.JTCTUD.getSelectedRow();
                if (selectedRow != -1) {
                    int maSP = Integer.parseInt(this.JTCTUD.getValueAt(selectedRow, 0).toString());
                    ChiTietUuDai selectedPromotionDetail = ChiTietUuDaiDAO.getPromotionDetailByMaSPAndMaUD(maSP, this.selectedPromotion.getMaUuDai());
                    this.selectedPromotionDetail = selectedPromotionDetail;
                    this.JCBSPAD.setSelectedItem(selectedPromotionDetail.getChiTietUuDaiPK().getMaSP()+ " - " + SanPhamDAO.getProductByMaSP(selectedPromotionDetail.getChiTietUuDaiPK().getMaSP()).getTenSP());
                    this.JTFPhanTramGiam.setText(String.valueOf(selectedPromotionDetail.getPhanTramGiam()));
                    this.JBXoaCTUD.setEnabled(true);
                    this.JBThemCTUD.setEnabled(false);
                }
            }
        });
    }
    
    private void resetPromotionForm() {
        this.JTFMaUD.setText("");        
        this.JTFTenUD.setText("");
        this.JTAMoTa.setText("");
        Calendar cal = Calendar.getInstance();
        fillComboboxs(cal.get(Calendar.DAY_OF_MONTH), cal.get(Calendar.MONTH) + 1, cal.get(Calendar.YEAR));

    }
    
    private void validatePromotionForm(String[] excludes) throws InvalidInputException {
        if (!Arrays.asList(excludes).contains("tenUD") && this.JTFTenUD.getText().isBlank()) {
            throw new InvalidInputException("Tên ưu đãi không được để trống");
        } 
        
        if (!Arrays.asList(excludes).contains("date")) {
            Calendar now = Calendar.getInstance();
            Calendar startDate = Calendar.getInstance();
            startDate.set(Integer.parseInt(_this.JCBStartYear.getSelectedItem().toString()), Integer.parseInt(_this.JCBStartMonth.getSelectedItem().toString()), Integer.parseInt(_this.JCBStartDate.getSelectedItem().toString()));
            if (startDate.before(now)) {
                throw new InvalidInputException("Ngày bắt đầu ưu đãi phải là mốc thời gian tính từ ngày hiện tại");
            }

            Calendar endDate = Calendar.getInstance();
            endDate.set(Integer.parseInt(_this.JCBEndYear.getSelectedItem().toString()), Integer.parseInt(_this.JCBEndMonth.getSelectedItem().toString()), Integer.parseInt(_this.JCBEndDate.getSelectedItem().toString()));
            if (!endDate.after(startDate)) {
                throw new InvalidInputException("Ngày kết thúc ưu đãi phải lớn hơn ngày bắt đầu ưu đãi");
            }
        }
    }
    
    private void validatePromotionDetailForm() throws InvalidInputException {
        if (this.JTFPhanTramGiam.getText().isBlank()) {
            throw new InvalidInputException("Phần trăm giảm không được để trống");
        } 
        
       if (!this.JTFPhanTramGiam.getText().matches("^(100|[1-9]?[0-9])$")) {
            throw new InvalidInputException("Phần trăm giảm phải là một con số từ 0 đến 100");
        } 
    }
    
    private void refresh() {
        this.resetPromotionForm();
        this.fillPromotionTable();
        ((DefaultTableModel) this.JTCTUD.getModel()).setRowCount(0);
        this.JTFPhanTramGiam.setText("");
        this.JBRefreshPromotionDetail.setEnabled(false);
        this.JCBSPAD.setSelectedIndex(0);
        this.selectedPromotionDetail = null;
        this.selectedPromotion = null;
        this.JBThemCTUD.setEnabled(false);
        this.JBXoaCTUD.setEnabled(false);
        this.JBUpdateUD.setEnabled(false);
        this.JBXoaUD.setEnabled(false);
        this.JBThemUD.setEnabled(true);
        this.JCBStartDate.setEnabled(true);
        this.JCBStartMonth.setEnabled(true);
        this.JCBStartYear.setEnabled(true);
        this.JCBEndDate.setEnabled(true);
        this.JCBEndMonth.setEnabled(true);
        this.JCBEndYear.setEnabled(true);
    }
    
    private void setValueForStartDatePicker(Date startDate) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(startDate);
        this.JCBStartDate.setSelectedItem(String.valueOf(cal.get(Calendar.DAY_OF_MONTH)));
        this.JCBStartMonth.setSelectedItem(String.valueOf(cal.get(Calendar.MONTH) + 1));
        this.JCBStartYear.setSelectedItem(String.valueOf(cal.get(Calendar.YEAR)));
    }
    
    private void setValueForEndDatePicker(Date endDate) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(endDate);
        this.JCBEndDate.setSelectedItem(String.valueOf(cal.get(Calendar.DAY_OF_MONTH)));
        this.JCBEndMonth.setSelectedItem(String.valueOf(cal.get(Calendar.MONTH) + 1));
        this.JCBEndYear.setSelectedItem(String.valueOf(cal.get(Calendar.YEAR)));
    }
    
    private Date getValueOfStartDatePicker() {
        Calendar cal = Calendar.getInstance();
        cal.set(Integer.parseInt(this.JCBStartYear.getSelectedItem().toString()), Integer.parseInt(this.JCBStartMonth.getSelectedItem().toString()) - 1, Integer.parseInt(this.JCBStartDate.getSelectedItem().toString()));
        return cal.getTime();
    }
    
    private Date getValueOfEndDatePicker() {
        Calendar cal = Calendar.getInstance();
        cal.set(Integer.parseInt(this.JCBEndYear.getSelectedItem().toString()), Integer.parseInt(this.JCBEndMonth.getSelectedItem().toString()) - 1, Integer.parseInt(this.JCBEndDate.getSelectedItem().toString()));
        return cal.getTime();
    }
    
    private void refreshPromotionDetailSection(int maUD) {
        this.selectedPromotionDetail = null;
        this.JTFPhanTramGiam.setText("");
        this.JCBSPAD.setSelectedIndex(0);
        this.JBThemCTUD.setEnabled(true);
        this.JBXoaCTUD.setEnabled(false);
        this.fillPromotionDetailTable(maUD);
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
        btnqlud = new javax.swing.JButton();
        btnqltk = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        JBStatistic = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        JSC = new javax.swing.JScrollPane();
        JTUuDai = new javax.swing.JTable();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        JTCTUD = new javax.swing.JTable();
        jLabel5 = new javax.swing.JLabel();
        JBThemUD = new javax.swing.JButton();
        JBThemCTUD = new javax.swing.JButton();
        JBXoaCTUD = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        JCBSPAD = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        JTFPhanTramGiam = new javax.swing.JTextField();
        JBUpdateUD = new javax.swing.JButton();
        JBXoaUD = new javax.swing.JButton();
        JBRefresh = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        JTFMaUD = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        JTFTenUD = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        JTAMoTa = new javax.swing.JTextArea();
        JCBStartDate = new javax.swing.JComboBox<>();
        JCBStartYear = new javax.swing.JComboBox<>();
        JCBStartMonth = new javax.swing.JComboBox<>();
        JCBEndDate = new javax.swing.JComboBox<>();
        JCBEndMonth = new javax.swing.JComboBox<>();
        JCBEndYear = new javax.swing.JComboBox<>();
        JBRefreshPromotionDetail = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 153, 153));
        setPreferredSize(new java.awt.Dimension(1348, 634));

        jPanel1.setBackground(new java.awt.Color(255, 204, 204));

        btnbanhang.setBackground(new java.awt.Color(255, 153, 153));
        btnbanhang.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        btnbanhang.setForeground(new java.awt.Color(255, 255, 255));
        btnbanhang.setText("Bán Hàng");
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

        jLabel2.setFont(new java.awt.Font("Segoe UI Black", 0, 30)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(51, 55, 255));
        jLabel2.setText("BE COFFEE");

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
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(19, 19, 19))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnqlnv, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnlshd, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnqlud, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnqlsp, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnbanhang, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(JBStatistic, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnqltk, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addComponent(btnbanhang, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35)
                .addComponent(btnqlsp, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(btnqlnv, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addComponent(btnlshd, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(36, 36, 36)
                .addComponent(btnqltk, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31)
                .addComponent(btnqlud, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addComponent(JBStatistic, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(114, Short.MAX_VALUE))
        );

        jPanel2.setBackground(new java.awt.Color(255, 204, 204));

        jLabel3.setFont(new java.awt.Font("Segoe UI Black", 0, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 51, 51));
        jLabel3.setText("QUẢN LÝ ƯU ĐÃI");

        JTUuDai.setModel(new javax.swing.table.DefaultTableModel(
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
        JSC.setViewportView(JTUuDai);

        jLabel4.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 51, 51));
        jLabel4.setText("Danh sách ưu đãi");

        jScrollPane2.setPreferredSize(new java.awt.Dimension(480, 402));

        JTCTUD.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(JTCTUD);

        jLabel5.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 51, 51));
        jLabel5.setText("Chi tiết ưu đãi");

        JBThemUD.setBackground(new java.awt.Color(255, 153, 153));
        JBThemUD.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        JBThemUD.setForeground(new java.awt.Color(255, 255, 255));
        JBThemUD.setText("Thêm ưu đãi");
        JBThemUD.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBThemUDActionPerformed(evt);
            }
        });

        JBThemCTUD.setBackground(new java.awt.Color(255, 153, 153));
        JBThemCTUD.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        JBThemCTUD.setForeground(new java.awt.Color(255, 255, 255));
        JBThemCTUD.setText("Thêm CTUD");
        JBThemCTUD.setEnabled(false);
        JBThemCTUD.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBThemCTUDActionPerformed(evt);
            }
        });

        JBXoaCTUD.setBackground(new java.awt.Color(255, 153, 153));
        JBXoaCTUD.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        JBXoaCTUD.setForeground(new java.awt.Color(255, 255, 255));
        JBXoaCTUD.setText("Xoá CTUD");
        JBXoaCTUD.setEnabled(false);
        JBXoaCTUD.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBXoaCTUDActionPerformed(evt);
            }
        });

        jLabel1.setText("Sản phẩm áp dụng:");

        JCBSPAD.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel6.setText("Phần trăm giảm:");

        JBUpdateUD.setBackground(new java.awt.Color(255, 153, 153));
        JBUpdateUD.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        JBUpdateUD.setForeground(new java.awt.Color(255, 255, 255));
        JBUpdateUD.setText("Sửa ưu đãi");
        JBUpdateUD.setEnabled(false);
        JBUpdateUD.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBUpdateUDActionPerformed(evt);
            }
        });

        JBXoaUD.setBackground(new java.awt.Color(255, 153, 153));
        JBXoaUD.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        JBXoaUD.setForeground(new java.awt.Color(255, 255, 255));
        JBXoaUD.setText("Xoá ưu đãi");
        JBXoaUD.setEnabled(false);
        JBXoaUD.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBXoaUDActionPerformed(evt);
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

        jLabel7.setText("Mã ưu đãi:");

        JTFMaUD.setEditable(false);

        jLabel8.setText("Tên ưu đãi:");

        jLabel9.setText("Ngày kết thúc:");

        jLabel10.setText("Ngày bắt đầu:");

        jLabel11.setText("Mô tả:");

        JTAMoTa.setColumns(20);
        JTAMoTa.setRows(5);
        jScrollPane3.setViewportView(JTAMoTa);

        JCBStartDate.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        JCBStartYear.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        JCBStartMonth.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        JCBEndDate.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        JCBEndMonth.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        JCBEndYear.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        JBRefreshPromotionDetail.setBackground(new java.awt.Color(255, 153, 153));
        JBRefreshPromotionDetail.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        JBRefreshPromotionDetail.setForeground(new java.awt.Color(255, 255, 255));
        JBRefreshPromotionDetail.setText("Làm mới");
        JBRefreshPromotionDetail.setEnabled(false);
        JBRefreshPromotionDetail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBRefreshPromotionDetailActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(460, 460, 460)
                        .addComponent(jLabel3)
                        .addGap(1, 447, Short.MAX_VALUE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(JBThemUD)
                                .addGap(14, 14, 14)
                                .addComponent(JBUpdateUD)
                                .addGap(27, 27, 27)
                                .addComponent(JBXoaUD)
                                .addGap(16, 16, 16)
                                .addComponent(JBRefresh))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel7)
                                .addGap(24, 24, 24)
                                .addComponent(JTFMaUD, javax.swing.GroupLayout.PREFERRED_SIZE, 176, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel8)
                                .addGap(12, 12, 12)
                                .addComponent(JTFTenUD, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel10)
                                .addGap(5, 5, 5)
                                .addComponent(JCBStartDate, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(JCBStartMonth, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(JCBStartYear, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel4)
                            .addComponent(JSC)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel9)
                                .addGap(4, 4, 4)
                                .addComponent(JCBEndDate, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(JCBEndMonth, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(JCBEndYear, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel11)
                                .addGap(18, 18, 18)
                                .addComponent(jScrollPane3)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(4, 4, 4)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel1)
                                    .addComponent(jLabel6))
                                .addGap(6, 6, 6)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(JTFPhanTramGiam)
                                    .addComponent(JCBSPAD, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(JBThemCTUD)
                                .addGap(54, 54, 54)
                                .addComponent(JBXoaCTUD)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(JBRefreshPromotionDetail, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 444, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(JSC, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(JBThemUD)
                            .addComponent(JBUpdateUD)
                            .addComponent(JBXoaUD)
                            .addComponent(JBRefresh))
                        .addGap(14, 14, 14)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(JTFMaUD, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(JTFTenUD, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(12, 12, 12)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(JCBStartDate, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(JCBStartMonth, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(JCBStartYear, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 346, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(JBThemCTUD)
                            .addComponent(JBXoaCTUD)
                            .addComponent(JBRefreshPromotionDetail))))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(16, 16, 16)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(JTFPhanTramGiam, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(JCBSPAD, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(8, 8, 8))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(JCBEndDate, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(JCBEndMonth, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(JCBEndYear, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(37, 37, 37))))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 14, Short.MAX_VALUE)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0))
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
        // TODO add your handling code here:
    }//GEN-LAST:event_btnqludActionPerformed

    private void btnqltkActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnqltkActionPerformed
        this.dispose();
        java.awt.EventQueue.invokeLater(() -> new QLTK().setVisible(true));
    }//GEN-LAST:event_btnqltkActionPerformed

    private void btnlshdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnlshdActionPerformed
        this.dispose();
        java.awt.EventQueue.invokeLater(() -> new LSHD().setVisible(true));
    }//GEN-LAST:event_btnlshdActionPerformed

    private void btnqlspActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnqlspActionPerformed
        this.dispose();
        java.awt.EventQueue.invokeLater(() -> new QLSP().setVisible(true));
    }//GEN-LAST:event_btnqlspActionPerformed

    private void btnqlnvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnqlnvActionPerformed
        this.dispose();
        java.awt.EventQueue.invokeLater(() -> new QLNV().setVisible(true));
    }//GEN-LAST:event_btnqlnvActionPerformed

    private void JBThemUDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBThemUDActionPerformed
        try {
            this.validatePromotionForm(new String[]{});
            UuDai ud = new UuDai();
            ud.setTenUuDai(this.JTFTenUD.getText());
            ud.setMota(this.JTAMoTa.getText());
            ud.setNgayBatDau(this.getValueOfStartDatePicker());
            ud.setNgayKetThuc(this.getValueOfEndDatePicker());
            UuDaiDAO.addPromotion(ud);
            this.refresh();
            JOptionPane.showMessageDialog(null, "Thêm ưu đãi thành công", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), ex.getClass().getSimpleName(), JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_JBThemUDActionPerformed

    private void JBThemCTUDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBThemCTUDActionPerformed
        try {
            this.validatePromotionDetailForm();
            ChiTietUuDai ctud = new ChiTietUuDai();
            ChiTietUuDaiPK ctudPK = new ChiTietUuDaiPK();
            ctudPK.setMaUuDai(this.selectedPromotion.getMaUuDai());
            ctudPK.setMaSP(Integer.parseInt(this.JCBSPAD.getSelectedItem().toString().split(" - ")[0]));
            ctud.setChiTietUuDaiPK(ctudPK);
            ctud.setPhanTramGiam(Integer.parseInt(this.JTFPhanTramGiam.getText()));
            ChiTietUuDaiDAO.addPromotionDetail(ctud);
            this.refreshPromotionDetailSection(this.selectedPromotion.getMaUuDai());
            JOptionPane.showMessageDialog(null, "Thêm sản phẩm vào ưu đãi thành công", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), ex.getClass().getSimpleName(), JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_JBThemCTUDActionPerformed

    private void JBXoaCTUDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBXoaCTUDActionPerformed
        try {
            ChiTietUuDaiDAO.deletePromotionDetail(this.selectedPromotionDetail.getChiTietUuDaiPK());
            this.refreshPromotionDetailSection(this.selectedPromotion.getMaUuDai());
            JOptionPane.showMessageDialog(null, "Xoá sản phẩm ra khỏi ưu đãi thành công", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), ex.getClass().getSimpleName(), JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_JBXoaCTUDActionPerformed

    private void JBUpdateUDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBUpdateUDActionPerformed
        try {
            this.validatePromotionForm(new String[]{"date"});
            UuDai ud = new UuDai();
            ud.setMaUuDai(this.selectedPromotion.getMaUuDai());
            ud.setTenUuDai(this.JTFTenUD.getText());
            ud.setMota(this.JTAMoTa.getText());
            ud.setNgayBatDau(this.getValueOfStartDatePicker());
            ud.setNgayKetThuc(this.getValueOfEndDatePicker());
            UuDaiDAO.updatePromotion(ud);
            this.refresh();
            JOptionPane.showMessageDialog(null, "Cập nhật thông tin ưu đãi thành công", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
        } catch (InvalidInputException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), ex.getClass().getSimpleName(), JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_JBUpdateUDActionPerformed

    private void JBXoaUDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBXoaUDActionPerformed
        try {
            UuDaiDAO.deletePromotion(Integer.parseInt(this.JTFMaUD.getText()));
            this.refresh();
            JOptionPane.showMessageDialog(null, "Xoá ưu đãi thành công", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), ex.getClass().getSimpleName(), JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_JBXoaUDActionPerformed

    private void JBRefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBRefreshActionPerformed
        this.refresh();
    }//GEN-LAST:event_JBRefreshActionPerformed

    private void JBRefreshPromotionDetailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBRefreshPromotionDetailActionPerformed
        this.refreshPromotionDetailSection(this.selectedPromotion.getMaUuDai());
    }//GEN-LAST:event_JBRefreshPromotionDetailActionPerformed

    private void JBStatisticActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBStatisticActionPerformed
        this.dispose();
        java.awt.EventQueue.invokeLater(() -> new TKDT().setVisible(true));        
    }//GEN-LAST:event_JBStatisticActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton JBRefresh;
    private javax.swing.JButton JBRefreshPromotionDetail;
    private javax.swing.JButton JBStatistic;
    private javax.swing.JButton JBThemCTUD;
    private javax.swing.JButton JBThemUD;
    private javax.swing.JButton JBUpdateUD;
    private javax.swing.JButton JBXoaCTUD;
    private javax.swing.JButton JBXoaUD;
    private javax.swing.JComboBox<String> JCBEndDate;
    private javax.swing.JComboBox<String> JCBEndMonth;
    private javax.swing.JComboBox<String> JCBEndYear;
    private javax.swing.JComboBox<String> JCBSPAD;
    private javax.swing.JComboBox<String> JCBStartDate;
    private javax.swing.JComboBox<String> JCBStartMonth;
    private javax.swing.JComboBox<String> JCBStartYear;
    private javax.swing.JScrollPane JSC;
    private javax.swing.JTextArea JTAMoTa;
    private javax.swing.JTable JTCTUD;
    private javax.swing.JTextField JTFMaUD;
    private javax.swing.JTextField JTFPhanTramGiam;
    private javax.swing.JTextField JTFTenUD;
    private javax.swing.JTable JTUuDai;
    private javax.swing.JButton btnbanhang;
    private javax.swing.JButton btnlshd;
    private javax.swing.JButton btnqlnv;
    private javax.swing.JButton btnqlsp;
    private javax.swing.JButton btnqltk;
    private javax.swing.JButton btnqlud;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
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
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    // End of variables declaration//GEN-END:variables
}
