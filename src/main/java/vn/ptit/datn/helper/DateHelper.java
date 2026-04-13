/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vn.ptit.datn.helper;

import java.util.Calendar;

/**
 *
 * @author ADMIN
 */
public class DateHelper {
    public static boolean isWithinRange(Calendar targetDate, Calendar startDate, Calendar endDate) {
        return !targetDate.before(startDate) && !targetDate.after(endDate);
    }
}
