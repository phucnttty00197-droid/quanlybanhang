/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vn.ptit.datn.model;

import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;
import java.io.Serializable;
import java.util.Collection;
import java.util.Date;

/**
 *
 * @author ADMIN
 */
@Entity
@Table(name = "HoaDon")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "HoaDon.findAll", query = "SELECT h FROM HoaDon h"),
    @NamedQuery(name = "HoaDon.findByMaHD", query = "SELECT h FROM HoaDon h WHERE h.maHD = :maHD"),
    @NamedQuery(name = "HoaDon.findByTongTien", query = "SELECT h FROM HoaDon h WHERE h.tongTien = :tongTien"),
    @NamedQuery(name = "HoaDon.findByDaThanhToan", query = "SELECT h FROM HoaDon h WHERE h.daThanhToan = :daThanhToan"),
    @NamedQuery(name = "HoaDon.findByThoiDiemTao", query = "SELECT h FROM HoaDon h WHERE h.thoiDiemTao = :thoiDiemTao"),
    @NamedQuery(name = "HoaDon.findByTienKhachDua", query = "SELECT h FROM HoaDon h WHERE h.tienKhachDua = :tienKhachDua"),
    @NamedQuery(name = "HoaDon.findByTienThua", query = "SELECT h FROM HoaDon h WHERE h.tienThua = :tienThua")})
public class HoaDon implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "MaHD")
    private Integer maHD;
    @Basic(optional = false)
    @Column(name = "TongTien")
    private long tongTien;
    @Basic(optional = false)
    @Column(name = "DaThanhToan")
    private boolean daThanhToan;
    @Basic(optional = false)
    @Column(name = "ThoiDiemTao")
    @Temporal(TemporalType.TIMESTAMP)
    private Date thoiDiemTao;
    @Column(name = "TienKhachDua")
    private Long tienKhachDua;
    @Column(name = "TienThua")
    private Long tienThua;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "hoaDon")
    private Collection<ChiTietHoaDon> chiTietHoaDonCollection;
    @JoinColumn(name = "MaNhanVienTao", referencedColumnName = "MaNV")
    @ManyToOne(optional = false)
    private NhanVien maNhanVienTao;

    public HoaDon() {
    }

    public HoaDon(Integer maHD) {
        this.maHD = maHD;
    }

    public HoaDon(Integer maHD, long tongTien, boolean daThanhToan, Date thoiDiemTao) {
        this.maHD = maHD;
        this.tongTien = tongTien;
        this.daThanhToan = daThanhToan;
        this.thoiDiemTao = thoiDiemTao;
    }

    public Integer getMaHD() {
        return maHD;
    }

    public void setMaHD(Integer maHD) {
        this.maHD = maHD;
    }

    public long getTongTien() {
        return tongTien;
    }

    public void setTongTien(long tongTien) {
        this.tongTien = tongTien;
    }

    public boolean getDaThanhToan() {
        return daThanhToan;
    }

    public void setDaThanhToan(boolean daThanhToan) {
        this.daThanhToan = daThanhToan;
    }

    public Date getThoiDiemTao() {
        return thoiDiemTao;
    }

    public void setThoiDiemTao(Date thoiDiemTao) {
        this.thoiDiemTao = thoiDiemTao;
    }

    public Long getTienKhachDua() {
        return tienKhachDua;
    }

    public void setTienKhachDua(Long tienKhachDua) {
        this.tienKhachDua = tienKhachDua;
    }

    public Long getTienThua() {
        return tienThua;
    }

    public void setTienThua(Long tienThua) {
        this.tienThua = tienThua;
    }

    @XmlTransient
    public Collection<ChiTietHoaDon> getChiTietHoaDonCollection() {
        return chiTietHoaDonCollection;
    }

    public void setChiTietHoaDonCollection(Collection<ChiTietHoaDon> chiTietHoaDonCollection) {
        this.chiTietHoaDonCollection = chiTietHoaDonCollection;
    }

    public NhanVien getMaNhanVienTao() {
        return maNhanVienTao;
    }

    public void setMaNhanVienTao(NhanVien maNhanVienTao) {
        this.maNhanVienTao = maNhanVienTao;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (maHD != null ? maHD.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof HoaDon)) {
            return false;
        }
        HoaDon other = (HoaDon) object;
        if ((this.maHD == null && other.maHD != null) || (this.maHD != null && !this.maHD.equals(other.maHD))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "vn.ptit.datn.model.HoaDon[ maHD=" + maHD + " ]";
    }
    
}
