package Testing;

import java.util.Scanner;

import Class.KhachSan;

public class Test {

	public static void main(String[] args) {
		Scanner sc_106 = new Scanner(System.in);

		KhachSan ql = new KhachSan();

		ql.nhapDanhSach(sc_106);

		System.out.print("Nhap vao khach tro can tinh tien: ");
		int cmnd = sc_106.nextInt();

		System.out.println("==> Tong tien la: " + ql.tinhTien(cmnd));

		sc_106.close();
	}

}
