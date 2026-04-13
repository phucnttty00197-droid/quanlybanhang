package vn.ptit.datn.view;

import javax.swing.DefaultComboBoxModel;

public class NgayThangNam {
	private DefaultComboBoxModel<String> ngay, thang, nam;

	public NgayThangNam(int ngay, int thang, int nam) {
		this.ngay = new DefaultComboBoxModel<String>();
		this.thang = new DefaultComboBoxModel<String>();
		this.nam = new DefaultComboBoxModel<String>();
                this.setDateModel(ngay, thang, nam);
                this.setMonthModel(thang);
                this.setYearModel(nam);
	}

	public void setDateModel(int date, int thang, int nam) {
            int n = 31;
            if ((nam % 4 == 0 && nam % 100 != 0) || (nam % 400 == 0)) {
                if (thang == 4 || thang == 6 || thang == 9 || thang == 11) {
                    n = 30;
                } else if (thang == 2) {
                    n = 29;
                }
            } else {
                if (thang == 4 || thang == 6 || thang == 9 || thang == 11) {
                    n = 30;
                } else if (thang == 2) {
                    n = 28;
                }
            }
            for (int i = 1; i <= n; i++) {
                this.ngay.addElement(String.valueOf(i));
            }
            this.ngay.setSelectedItem(String.valueOf(date));
	}

	public void setMonthModel(int month) {
            for (int i = 1; i <= 12; i++) {
                thang.addElement(String.valueOf(i));
            }
            this.thang.setSelectedItem(String.valueOf(month));
	}

	public void setYearModel(int y) {
            for (int i = 2000; i <= 2100; i++) {
                nam.addElement(String.valueOf(i));
            }
            this.nam.setSelectedItem(String.valueOf(y));
	}

	public DefaultComboBoxModel<String> getNgay() {
		return ngay;
	}

	public DefaultComboBoxModel<String> getThang() {
		return thang;
	}

	public DefaultComboBoxModel<String> getNam() {
		return nam;
	}
	
}
