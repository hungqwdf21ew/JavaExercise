package Testing;

import java.util.Scanner;

import Class.QuanLySach;

public class Test {

	public static void main(String[] args) {
		Scanner sc_106 = new Scanner(System.in);

		QuanLySach qls = new QuanLySach();

		qls.nhapDanhSachTL(sc_106);

		System.out.print("\n\nNhap vao loai tai lieu can tim: ");
		String loai = sc_106.nextLine();
		qls.timLoaiTL(loai);

		System.out.print("\n\nNhap vao ma tai lieu can tim: ");
		String maTL = sc_106.nextLine();
		qls.timMaTL(maTL);

		sc_106.close();
	}

}
