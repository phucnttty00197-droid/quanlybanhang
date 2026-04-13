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
@Table(name = "ChiTietUuDai")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "ChiTietUuDai.findAll", query = "SELECT c FROM ChiTietUuDai c"),
    @NamedQuery(name = "ChiTietUuDai.findByMaUuDai", query = "SELECT c FROM ChiTietUuDai c WHERE c.chiTietUuDaiPK.maUuDai = :maUuDai"),
    @NamedQuery(name = "ChiTietUuDai.findByMaSP", query = "SELECT c FROM ChiTietUuDai c WHERE c.chiTietUuDaiPK.maSP = :maSP"),
    @NamedQuery(name = "ChiTietUuDai.findByPhanTramGiam", query = "SELECT c FROM ChiTietUuDai c WHERE c.phanTramGiam = :phanTramGiam")})
public class ChiTietUuDai implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected ChiTietUuDaiPK chiTietUuDaiPK;
    @Basic(optional = false)
    @Column(name = "PhanTramGiam")
    private int phanTramGiam;
    @JoinColumn(name = "MaSP", referencedColumnName = "MaSP", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private SanPham sanPham;
    @JoinColumn(name = "MaUuDai", referencedColumnName = "MaUuDai", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private UuDai uuDai;

    public ChiTietUuDai() {
    }

    public ChiTietUuDai(ChiTietUuDaiPK chiTietUuDaiPK) {
        this.chiTietUuDaiPK = chiTietUuDaiPK;
    }

    public ChiTietUuDai(ChiTietUuDaiPK chiTietUuDaiPK, int phanTramGiam) {
        this.chiTietUuDaiPK = chiTietUuDaiPK;
        this.phanTramGiam = phanTramGiam;
    }

    public ChiTietUuDai(int maUuDai, int maSP) {
        this.chiTietUuDaiPK = new ChiTietUuDaiPK(maUuDai, maSP);
    }

    public ChiTietUuDaiPK getChiTietUuDaiPK() {
        return chiTietUuDaiPK;
    }

    public void setChiTietUuDaiPK(ChiTietUuDaiPK chiTietUuDaiPK) {
        this.chiTietUuDaiPK = chiTietUuDaiPK;
    }

    public int getPhanTramGiam() {
        return phanTramGiam;
    }

    public void setPhanTramGiam(int phanTramGiam) {
        this.phanTramGiam = phanTramGiam;
    }

    public SanPham getSanPham() {
        return sanPham;
    }

    public void setSanPham(SanPham sanPham) {
        this.sanPham = sanPham;
    }

    public UuDai getUuDai() {
        return uuDai;
    }

    public void setUuDai(UuDai uuDai) {
        this.uuDai = uuDai;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (chiTietUuDaiPK != null ? chiTietUuDaiPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ChiTietUuDai)) {
            return false;
        }
        ChiTietUuDai other = (ChiTietUuDai) object;
        if ((this.chiTietUuDaiPK == null && other.chiTietUuDaiPK != null) || (this.chiTietUuDaiPK != null && !this.chiTietUuDaiPK.equals(other.chiTietUuDaiPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "vn.ptit.datn.model.ChiTietUuDai[ chiTietUuDaiPK=" + chiTietUuDaiPK + " ]";
    }
    
}
