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
public class ChiTietUuDaiPK implements Serializable {

    @Basic(optional = false)
    @Column(name = "MaUuDai")
    private int maUuDai;
    @Basic(optional = false)
    @Column(name = "MaSP")
    private int maSP;

    public ChiTietUuDaiPK() {
    }

    public ChiTietUuDaiPK(int maUuDai, int maSP) {
        this.maUuDai = maUuDai;
        this.maSP = maSP;
    }

    public int getMaUuDai() {
        return maUuDai;
    }

    public void setMaUuDai(int maUuDai) {
        this.maUuDai = maUuDai;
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
        hash += (int) maUuDai;
        hash += (int) maSP;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ChiTietUuDaiPK)) {
            return false;
        }
        ChiTietUuDaiPK other = (ChiTietUuDaiPK) object;
        if (this.maUuDai != other.maUuDai) {
            return false;
        }
        if (this.maSP != other.maSP) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "vn.ptit.datn.model.ChiTietUuDaiPK[ maUuDai=" + maUuDai + ", maSP=" + maSP + " ]";
    }
    
}
