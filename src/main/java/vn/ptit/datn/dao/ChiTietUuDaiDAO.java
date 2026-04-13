/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vn.ptit.datn.dao;

import jakarta.persistence.EntityManager;
import java.util.List;
import vn.ptit.datn.helper.EntityManagerHelper;
import vn.ptit.datn.model.ChiTietUuDai;
import vn.ptit.datn.model.ChiTietUuDaiPK;

/**
 *
 * @author ADMIN
 */
public class ChiTietUuDaiDAO {
    private static EntityManager em;
    
    static {
        em = EntityManagerHelper.getEntityManager();
    }
    
    public static ChiTietUuDai getPromotionDetailByMaSPAndMaUD(int maSP, int maUuDai) {
        return em.createQuery("SELECT ctud FROM ChiTietUuDai ctud WHERE ctud.chiTietUuDaiPK.maSP = :maSP AND ctud.chiTietUuDaiPK.maUuDai = :maUuDai", ChiTietUuDai.class)
                .setParameter("maSP", maSP)
                .setParameter("maUuDai", maUuDai)
                .getSingleResult();
    }
    
    public static List<ChiTietUuDai> getPromotionsDetailByMaUD(int maUuDai) {
        return em.createQuery("SELECT ctud FROM ChiTietUuDai ctud WHERE ctud.chiTietUuDaiPK.maUuDai = :maUuDai", ChiTietUuDai.class)
                .setParameter("maUuDai", maUuDai)
                .getResultList();
    }
    
    public static void addPromotionDetail(ChiTietUuDai ctud) {
        try {
            em.getTransaction().begin();
            em.persist(ctud);
            em.getTransaction().commit();
        } catch (Exception ex) {
            em.getTransaction().rollback();
            throw ex;
        }
    }
    
    public static void deletePromotionDetail(ChiTietUuDaiPK ctudPK) {
        try {
            ChiTietUuDai ctud = em.find(ChiTietUuDai.class, ctudPK);
            em.getTransaction().begin();
            if (ctud.getUuDai().getChiTietHoaDonCollection().isEmpty()) {
                em.remove(ctud);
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
