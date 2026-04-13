/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vn.ptit.datn.dao;

import jakarta.persistence.EntityManager;
import java.util.List;
import vn.ptit.datn.helper.EntityManagerHelper;
import vn.ptit.datn.model.ChiTietHoaDon;

/**
 *
 * @author ADMIN
 */
public class ChiTietHoaDonDAO {
    private static EntityManager em;
    
    static {
        em = EntityManagerHelper.getEntityManager();
    }
    
    public static List<ChiTietHoaDon> getBillDetailByBillCode(int maHD) {
        return em.createQuery("SELECT cthd FROM ChiTietHoaDon cthd WHERE cthd.chiTietHoaDonPK.maHD = :maHD", ChiTietHoaDon.class)
                .setParameter("maHD", maHD)
                .getResultList();
    }
}
