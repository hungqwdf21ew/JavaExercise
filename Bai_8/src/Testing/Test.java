package Testing;

import java.util.Scanner;

import Class.QuanLy;

public class Test {

	public static void main(String[] args) {
		Scanner sc_106 = new Scanner(System.in);

		QuanLy ql = new QuanLy();

		ql.nhapDanhSach(sc_106);

		System.out.println("Danh sach nhung can bo co luong >= 8 trieu la:");
		ql.timKiem(8000000);

		sc_106.close();
	}

}
