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
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;
import java.io.Serializable;
import java.util.Collection;

/**
 *
 * @author ADMIN
 */
@Entity
@Table(name = "SanPham")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "SanPham.findAll", query = "SELECT s FROM SanPham s"),
    @NamedQuery(name = "SanPham.findByMaSP", query = "SELECT s FROM SanPham s WHERE s.maSP = :maSP"),
    @NamedQuery(name = "SanPham.findByTenSP", query = "SELECT s FROM SanPham s WHERE s.tenSP = :tenSP"),
    @NamedQuery(name = "SanPham.findByDonGia", query = "SELECT s FROM SanPham s WHERE s.donGia = :donGia"),
    @NamedQuery(name = "SanPham.findByTinhtrang", query = "SELECT s FROM SanPham s WHERE s.tinhtrang = :tinhtrang"),
    @NamedQuery(name = "SanPham.findByAnh", query = "SELECT s FROM SanPham s WHERE s.anh = :anh")})
public class SanPham implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "MaSP")
    private Integer maSP;
    @Basic(optional = false)
    @Column(name = "TenSP")
    private String tenSP;
    @Basic(optional = false)
    @Column(name = "DonGia")
    private long donGia;
    @Basic(optional = false)
    @Column(name = "Tinhtrang")
    private String tinhtrang;
    @Basic(optional = false)
    @Column(name = "Anh")
    private String anh;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "sanPham")
    private Collection<ChiTietUuDai> chiTietUuDaiCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "sanPham")
    private Collection<ChiTietHoaDon> chiTietHoaDonCollection;

    public SanPham() {
    }

    public SanPham(Integer maSP) {
        this.maSP = maSP;
    }

    public SanPham(Integer maSP, String tenSP, long donGia, String tinhtrang, String anh) {
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.donGia = donGia;
        this.tinhtrang = tinhtrang;
        this.anh = anh;
    }

    public Integer getMaSP() {
        return maSP;
    }

    public void setMaSP(Integer maSP) {
        this.maSP = maSP;
    }

    public String getTenSP() {
        return tenSP;
    }

    public void setTenSP(String tenSP) {
        this.tenSP = tenSP;
    }

    public long getDonGia() {
        return donGia;
    }

    public void setDonGia(long donGia) {
        this.donGia = donGia;
    }

    public String getTinhtrang() {
        return tinhtrang;
    }

    public void setTinhtrang(String tinhtrang) {
        this.tinhtrang = tinhtrang;
    }

    public String getAnh() {
        return anh;
    }

    public void setAnh(String anh) {
        this.anh = anh;
    }

    @XmlTransient
    public Collection<ChiTietUuDai> getChiTietUuDaiCollection() {
        return chiTietUuDaiCollection;
    }

    public void setChiTietUuDaiCollection(Collection<ChiTietUuDai> chiTietUuDaiCollection) {
        this.chiTietUuDaiCollection = chiTietUuDaiCollection;
    }

    @XmlTransient
    public Collection<ChiTietHoaDon> getChiTietHoaDonCollection() {
        return chiTietHoaDonCollection;
    }

    public void setChiTietHoaDonCollection(Collection<ChiTietHoaDon> chiTietHoaDonCollection) {
        this.chiTietHoaDonCollection = chiTietHoaDonCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (maSP != null ? maSP.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof SanPham)) {
            return false;
        }
        SanPham other = (SanPham) object;
        if ((this.maSP == null && other.maSP != null) || (this.maSP != null && !this.maSP.equals(other.maSP))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "vn.ptit.datn.model.SanPham[ maSP=" + maSP + " ]";
    }
    
}
