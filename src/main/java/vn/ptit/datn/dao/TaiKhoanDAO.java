/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vn.ptit.datn.dao;

import jakarta.persistence.EntityManager;
import java.util.List;
import vn.ptit.datn.helper.EntityManagerHelper;
import vn.ptit.datn.model.TaiKhoan;

/**
 *
 * @author ADMIN
 */
public class TaiKhoanDAO {
    private static EntityManager em;
    
    static {
        em = EntityManagerHelper.getEntityManager();
    }
    
    public static TaiKhoan getTaiKhoanBangTenDangNhapVaMatKhau(String tenDangNhap, String matKhau) {
        return em.createQuery("SELECT tk FROM TaiKhoan tk WHERE tk.tenDangNhap = :tenDangNhap AND tk.matKhau = :matKhau", TaiKhoan.class)
                .setParameter("tenDangNhap", tenDangNhap)                
                .setParameter("matKhau", matKhau)
                .getSingleResult();
    }
    
    public static List<TaiKhoan> searchByTenNV(String keyword) {
        return em.createQuery("SELECT tk FROM TaiKhoan tk INNER JOIN tk.maNV nv WHERE nv.tenNV LIKE :pattern", TaiKhoan.class)
                .setParameter("pattern", String.format("%%%s%%", keyword))
                .getResultList();
    }
    
    public static List<TaiKhoan> getAllAccounts() {
        return em.createQuery("SELECT e FROM TaiKhoan e", TaiKhoan.class).getResultList();
    }
    
    public static TaiKhoan getAccountByTenDangNhap(String tenDN ) {
        return em.createQuery("SELECT acc FROM TaiKhoan acc WHERE acc.tenDangNhap = :tenDN", TaiKhoan.class)
                .setParameter("tenDN", tenDN)
                .getSingleResult();
    }
    
    public static void addAccount(TaiKhoan tk) {
        try {
            em.getTransaction().begin();
            em.persist(tk);
            em.getTransaction().commit();
        } catch (Exception ex) {
            em.getTransaction().rollback();
            throw ex;
        }
    }
   public static TaiKhoan getAccountByMaNhanVien(int maNV) {
    try {
        return em.createQuery("SELECT t FROM TaiKhoan t WHERE t.maNV.maNV = :maNV", TaiKhoan.class)
                 .setParameter("maNV", maNV)
                 .getSingleResult();
    } catch (jakarta.persistence.NoResultException e) {
        return null;
    }
}
   
    
    public static void updateAccount(TaiKhoan tk) {
        try {
            em.getTransaction().begin();
            em.merge(tk);
            em.getTransaction().commit();
        } catch (Exception ex) {
            em.getTransaction().rollback();
            throw ex;
        }
    }
    
    public static void deleteAccount(String tenDN) {
        try {
            TaiKhoan tk = em.find(TaiKhoan.class, tenDN);
            em.getTransaction().begin();
            em.remove(tk);
            em.getTransaction().commit();
        } catch (Exception ex) {
            em.getTransaction().rollback();
            throw ex;
        }
    }
}
