/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vn.ptit.datn.helper;

import java.text.NumberFormat;
import java.util.Locale;
import javax.swing.JTextField;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

/**
 *
 * @author ADMIN
 */
public class NumberFormatHelper {
    public static String formatWithComma(String numberStr) {
        try {
            long number = Long.parseLong(numberStr);
            NumberFormat formatter = NumberFormat.getInstance(Locale.US);
            return formatter.format(number);
        } catch (NumberFormatException e) {
            throw e;
        }
    }
}
