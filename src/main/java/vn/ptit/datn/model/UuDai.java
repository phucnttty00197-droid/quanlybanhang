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
@Table(name = "UuDai")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "UuDai.findAll", query = "SELECT u FROM UuDai u"),
    @NamedQuery(name = "UuDai.findByMaUuDai", query = "SELECT u FROM UuDai u WHERE u.maUuDai = :maUuDai"),
    @NamedQuery(name = "UuDai.findByTenUuDai", query = "SELECT u FROM UuDai u WHERE u.tenUuDai = :tenUuDai"),
    @NamedQuery(name = "UuDai.findByNgayBatDau", query = "SELECT u FROM UuDai u WHERE u.ngayBatDau = :ngayBatDau"),
    @NamedQuery(name = "UuDai.findByNgayKetThuc", query = "SELECT u FROM UuDai u WHERE u.ngayKetThuc = :ngayKetThuc"),
    @NamedQuery(name = "UuDai.findByMota", query = "SELECT u FROM UuDai u WHERE u.mota = :mota")})
public class UuDai implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "MaUuDai")
    private Integer maUuDai;
    @Basic(optional = false)
    @Column(name = "TenUuDai")
    private String tenUuDai;
    @Basic(optional = false)
    @Column(name = "NgayBatDau")
    @Temporal(TemporalType.DATE)
    private Date ngayBatDau;
    @Basic(optional = false)
    @Column(name = "NgayKetThuc")
    @Temporal(TemporalType.DATE)
    private Date ngayKetThuc;
    @Column(name = "Mota")
    private String mota;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "uuDai")
    private Collection<ChiTietUuDai> chiTietUuDaiCollection;
    @OneToMany(mappedBy = "maUD")
    private Collection<ChiTietHoaDon> chiTietHoaDonCollection;

    public UuDai() {
    }

    public UuDai(Integer maUuDai) {
        this.maUuDai = maUuDai;
    }

    public UuDai(Integer maUuDai, String tenUuDai, Date ngayBatDau, Date ngayKetThuc) {
        this.maUuDai = maUuDai;
        this.tenUuDai = tenUuDai;
        this.ngayBatDau = ngayBatDau;
        this.ngayKetThuc = ngayKetThuc;
    }

    public Integer getMaUuDai() {
        return maUuDai;
    }

    public void setMaUuDai(Integer maUuDai) {
        this.maUuDai = maUuDai;
    }

    public String getTenUuDai() {
        return tenUuDai;
    }

    public void setTenUuDai(String tenUuDai) {
        this.tenUuDai = tenUuDai;
    }

    public Date getNgayBatDau() {
        return ngayBatDau;
    }

    public void setNgayBatDau(Date ngayBatDau) {
        this.ngayBatDau = ngayBatDau;
    }

    public Date getNgayKetThuc() {
        return ngayKetThuc;
    }

    public void setNgayKetThuc(Date ngayKetThuc) {
        this.ngayKetThuc = ngayKetThuc;
    }

    public String getMota() {
        return mota;
    }

    public void setMota(String mota) {
        this.mota = mota;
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
        hash += (maUuDai != null ? maUuDai.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof UuDai)) {
            return false;
        }
        UuDai other = (UuDai) object;
        if ((this.maUuDai == null && other.maUuDai != null) || (this.maUuDai != null && !this.maUuDai.equals(other.maUuDai))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "vn.ptit.datn.model.UuDai[ maUuDai=" + maUuDai + " ]";
    }
    
}
