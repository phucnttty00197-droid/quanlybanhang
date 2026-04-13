/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vn.ptit.datn.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import java.util.List;
import vn.ptit.datn.helper.EntityManagerHelper;
import vn.ptit.datn.model.UuDai;

/**
 *
 * @author ADMIN
 */
public class UuDaiDAO {
    private static EntityManager em;
    
    static {
        em = EntityManagerHelper.getEntityManager();
    }
    
    public static List<UuDai> getPromotionListOfProduct(int maSP) {
        return em.createQuery("SELECT ud FROM UuDai ud", UuDai.class)
                .getResultList()
                .stream()
                .filter((promotion) -> {
                    try {
                        ChiTietUuDaiDAO.getPromotionDetailByMaSPAndMaUD(maSP,promotion.getMaUuDai());
                        return true;
                    } catch (NoResultException ex) {
                        return false;
                    }
                })
                .toList();
    }
    
    public static List<UuDai> getAllPromotions() {
        return em.createQuery("SELECT ud FROM UuDai ud", UuDai.class)
                .getResultList();
    }
    
    public static UuDai getPromotionByMaUD(int maUD) {
        return em.createQuery("SELECT ud FROM UuDai ud WHERE ud.maUuDai = :maUD", UuDai.class)
                .setParameter("maUD", maUD)
                .getSingleResult();
    }
    
    public static void addPromotion(UuDai ud) {
        try {
            em.getTransaction().begin();
            em.persist(ud);
            em.getTransaction().commit();
        } catch (Exception ex) {
            em.getTransaction().rollback();
            throw ex;
        }
    }
    
    public static void updatePromotion(UuDai ud) {
        try {
            em.getTransaction().begin();
            em.merge(ud);
            em.getTransaction().commit();
        } catch (Exception ex) {
            em.getTransaction().rollback();
            throw ex;
        }
    }
    
    public static void deletePromotion(int maUD) {
        try {
            UuDai ud = em.find(UuDai.class, maUD);
            em.getTransaction().begin();
            if (ud.getChiTietHoaDonCollection().isEmpty()) {
                em.remove(ud);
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
