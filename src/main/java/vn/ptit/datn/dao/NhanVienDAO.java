/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vn.ptit.datn.dao;

import jakarta.persistence.EntityManager;
import java.util.List;
import vn.ptit.datn.helper.EntityManagerHelper;
import vn.ptit.datn.model.NhanVien;

/**
 *
 * @author ADMIN
 */
public class NhanVienDAO {
    private static EntityManager em;
    
    static {
        em = EntityManagerHelper.getEntityManager();
    }
    
    public static List<NhanVien> getAllEmployees() {
        return em.createQuery("SELECT e FROM NhanVien e", NhanVien.class).getResultList();
    }
    
    public static List<NhanVien> getEmployeesByPosition(String position) {
        return em.createQuery("SELECT e FROM NhanVien e WHERE e.chucVu = :position", NhanVien.class)
                .setParameter("position", position)
                .getResultList();
    }
    
    public static NhanVien getEmployeeByMaNV(int maNV) {
        return em.createQuery("SELECT em FROM NhanVien em WHERE em.maNV = :maNV", NhanVien.class)
                .setParameter("maNV", maNV)
                .getSingleResult();
    }
    
    public static void addEmployee(NhanVien nv) {
        try {
            em.getTransaction().begin();
            em.persist(nv);
            em.getTransaction().commit();
        } catch (Exception ex) {
            em.getTransaction().rollback();
            throw ex;
        }
    }
    
    public static void updateEmployee(NhanVien nv) {
        try {
            em.getTransaction().begin();
            em.merge(nv);
            em.getTransaction().commit();
        } catch (Exception ex) {
            em.getTransaction().rollback();
            throw ex;
        }
    }
    
    public static void deleteEmployee(int maNV) {
        try {
            NhanVien nv = em.find(NhanVien.class, maNV);
            em.getTransaction().begin();
            if (nv.getHoaDonCollection().isEmpty()) {
                em.remove(nv);
            } else {
                throw new IllegalStateException("Không thể xóa: đã có dữ liệu liên quan");
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            em.getTransaction().rollback();
            throw ex;
        }
    }
}
