/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vn.ptit.datn.model;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;

/**
 *
 * @author ADMIN
 */
@Embeddable
public class ChiTietHoaDonPK implements Serializable {

    @Basic(optional = false)
    @Column(name = "MaHD")
    private int maHD;
    @Basic(optional = false)
    @Column(name = "MaSP")
    private int maSP;

    public ChiTietHoaDonPK() {
    }

    public ChiTietHoaDonPK(int maHD, int maSP) {
        this.maHD = maHD;
        this.maSP = maSP;
    }

    public int getMaHD() {
        return maHD;
    }

    public void setMaHD(int maHD) {
        this.maHD = maHD;
    }

    public int getMaSP() {
        return maSP;
    }

    public void setMaSP(int maSP) {
        this.maSP = maSP;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) maHD;
        hash += (int) maSP;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ChiTietHoaDonPK)) {
            return false;
        }
        ChiTietHoaDonPK other = (ChiTietHoaDonPK) object;
        if (this.maHD != other.maHD) {
            return false;
        }
        if (this.maSP != other.maSP) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "vn.ptit.datn.model.ChiTietHoaDonPK[ maHD=" + maHD + ", maSP=" + maSP + " ]";
    }
    
}
