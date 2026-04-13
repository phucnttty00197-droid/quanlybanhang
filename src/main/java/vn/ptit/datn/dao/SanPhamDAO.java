/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vn.ptit.datn.dao;

import jakarta.persistence.EntityManager;
import java.util.List;
import vn.ptit.datn.helper.EntityManagerHelper;
import vn.ptit.datn.model.SanPham;

/**
 *
 * @author ADMIN
 */
public class SanPhamDAO {
    private static EntityManager em;
    
    static {
        em = EntityManagerHelper.getEntityManager();
    }
    
    public static List<SanPham> search(String keyword) {
        return em.createQuery("SELECT sp FROM SanPham sp WHERE sp.tenSP LIKE :pattern", SanPham.class)
                .setParameter("pattern", String.format("%%%s%%", keyword))
                .getResultList();
    }
            
    public static List<SanPham> getAllProducts() {
        return em.createQuery("SELECT sp FROM SanPham sp", SanPham.class).getResultList();
    }
    
    public static SanPham getProductByMaSP(int maSP) {
        return em.createQuery("SELECT sp FROM SanPham sp WHERE sp.maSP = :maSP", SanPham.class)
                .setParameter("maSP", maSP)
                .getSingleResult();
    }
    
    public static List<SanPham> getAvailableProductList() {
        return em.createQuery("SELECT sp FROM SanPham sp WHERE sp.tinhtrang = 'Còn hàng'", SanPham.class)
                .getResultList();
    }
    
    public static void addProduct(SanPham sp) {
        try {
            em.getTransaction().begin();
            em.persist(sp);
            em.getTransaction().commit();
        } catch (Exception ex) {
            em.getTransaction().rollback();
            throw ex;
        }
    }
    
    public static void updateProduct(SanPham sp) {
        try {
            em.getTransaction().begin();
            em.merge(sp);
            em.getTransaction().commit();
        } catch (Exception ex) {
            em.getTransaction().rollback();
            throw ex;
        }
    }
}
