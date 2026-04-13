/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vn.ptit.datn.dao;

import jakarta.persistence.EntityManager;
import java.sql.Date;
import java.util.List;
import vn.ptit.datn.helper.EntityManagerHelper;
import vn.ptit.datn.model.ChiTietHoaDon;
import vn.ptit.datn.model.HoaDon;

/**
 *
 * @author ADMIN
 */
public class HoaDonDAO {
    private static EntityManager em;
    
    static {
        em = EntityManagerHelper.getEntityManager();
    }
    
    public static List<HoaDon> getAllBills() {
        return em.createQuery("SELECT hd FROM HoaDon hd", HoaDon.class)
                .getResultList();
    }
    
    public static List<HoaDon> getInvoiceBetween(Date from, Date to) {
        return em.createQuery("SELECT hd FROM HoaDon hd WHERE hd.thoiDiemTao BETWEEN :from AND :to", HoaDon.class)
                .setParameter("from", from)
                .setParameter("to", to)
                .getResultList();
    }
    
    public static Long getRevenueBetween(Date from, Date to) {
        return em.createQuery("SELECT hd FROM HoaDon hd WHERE hd.daThanhToan = true AND hd.thoiDiemTao BETWEEN :from AND :to", HoaDon.class)
                .setParameter("from", from)
                .setParameter("to", to)
                .getResultList()
                .stream()
                .map((item) -> item.getTongTien())
                .reduce(0l, (a, b) -> a + b);
    }
    
    public static void addBill(HoaDon hd, List<ChiTietHoaDon> cthds) {
         try {
            em.getTransaction().begin();
            em.persist(hd);
            cthds.stream()
                    .map((cthd) -> {
                        cthd.getChiTietHoaDonPK().setMaHD(hd.getMaHD());
                        return cthd;
                    })
                    .toList()
                    .forEach((cthd) -> em.persist(cthd));
            em.getTransaction().commit();
        } catch (Exception ex) {
            em.getTransaction().rollback();
            throw ex;
        }
    }
    
    public static HoaDon getBillByMaHD(int maHD) {
        return em.createQuery("SELECT hd FROM HoaDon hd WHERE hd.maHD = :maHD", HoaDon.class)
                .setParameter("maHD", maHD)
                .getSingleResult();
    }
    
    public static void payment(HoaDon hd) {
        try {
            em.getTransaction().begin();
            hd.setDaThanhToan(true);
            em.persist(hd);
            em.getTransaction().commit();
        } catch (Exception ex) {
            em.getTransaction().rollback();
            throw ex;
        }
    }
}
