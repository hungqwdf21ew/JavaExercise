package Testing;

import java.util.Scanner;

import Class.QLCB;

public class Test {

	public static void main(String[] args) {
		Scanner sc_106 = new Scanner(System.in);

		QLCB qlcb = new QLCB();

		qlcb.nhapDanhSach(sc_106);

		System.out.print("Nhap vao ho ten can tim kiem: ");
		String name = sc_106.nextLine();

		qlcb.timKiemCanBo(name);

		// huy sc
		sc_106.close();
	}

}
