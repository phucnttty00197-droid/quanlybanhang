/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vn.ptit.datn.model;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;

/**
 *
 * @author ADMIN
 */
@Entity
@Table(name = "ChiTietHoaDon")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "ChiTietHoaDon.findAll", query = "SELECT c FROM ChiTietHoaDon c"),
    @NamedQuery(name = "ChiTietHoaDon.findByMaHD", query = "SELECT c FROM ChiTietHoaDon c WHERE c.chiTietHoaDonPK.maHD = :maHD"),
    @NamedQuery(name = "ChiTietHoaDon.findByMaSP", query = "SELECT c FROM ChiTietHoaDon c WHERE c.chiTietHoaDonPK.maSP = :maSP"),
    @NamedQuery(name = "ChiTietHoaDon.findBySoLuong", query = "SELECT c FROM ChiTietHoaDon c WHERE c.soLuong = :soLuong"),
    @NamedQuery(name = "ChiTietHoaDon.findByDonGia", query = "SELECT c FROM ChiTietHoaDon c WHERE c.donGia = :donGia")})
public class ChiTietHoaDon implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected ChiTietHoaDonPK chiTietHoaDonPK;
    @Basic(optional = false)
    @Column(name = "SoLuong")
    private int soLuong;
    @Basic(optional = false)
    @Column(name = "DonGia")
    private long donGia;
    @JoinColumn(name = "MaHD", referencedColumnName = "MaHD", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private HoaDon hoaDon;
    @JoinColumn(name = "MaSP", referencedColumnName = "MaSP", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private SanPham sanPham;
    @JoinColumn(name = "MaUD", referencedColumnName = "MaUuDai")
    @ManyToOne
    private UuDai maUD;

    public ChiTietHoaDon() {
    }

    public ChiTietHoaDon(ChiTietHoaDonPK chiTietHoaDonPK) {
        this.chiTietHoaDonPK = chiTietHoaDonPK;
    }

    public ChiTietHoaDon(ChiTietHoaDonPK chiTietHoaDonPK, int soLuong, long donGia) {
        this.chiTietHoaDonPK = chiTietHoaDonPK;
        this.soLuong = soLuong;
        this.donGia = donGia;
    }

    public ChiTietHoaDon(int maHD, int maSP) {
        this.chiTietHoaDonPK = new ChiTietHoaDonPK(maHD, maSP);
    }

    public ChiTietHoaDonPK getChiTietHoaDonPK() {
        return chiTietHoaDonPK;
    }

    public void setChiTietHoaDonPK(ChiTietHoaDonPK chiTietHoaDonPK) {
        this.chiTietHoaDonPK = chiTietHoaDonPK;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public long getDonGia() {
        return donGia;
    }

    public void setDonGia(long donGia) {
        this.donGia = donGia;
    }

    public HoaDon getHoaDon() {
        return hoaDon;
    }

    public void setHoaDon(HoaDon hoaDon) {
        this.hoaDon = hoaDon;
    }

    public SanPham getSanPham() {
        return sanPham;
    }

    public void setSanPham(SanPham sanPham) {
        this.sanPham = sanPham;
    }

    public UuDai getMaUD() {
        return maUD;
    }

    public void setMaUD(UuDai maUD) {
        this.maUD = maUD;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (chiTietHoaDonPK != null ? chiTietHoaDonPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ChiTietHoaDon)) {
            return false;
        }
        ChiTietHoaDon other = (ChiTietHoaDon) object;
        if ((this.chiTietHoaDonPK == null && other.chiTietHoaDonPK != null) || (this.chiTietHoaDonPK != null && !this.chiTietHoaDonPK.equals(other.chiTietHoaDonPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "vn.ptit.datn.model.ChiTietHoaDon[ chiTietHoaDonPK=" + chiTietHoaDonPK + " ]";
    }
    
}
