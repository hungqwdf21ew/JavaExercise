package Testing;

import java.util.Scanner;

import Class.QLHS;

public class Test {

	public static void main(String[] args) {
		Scanner sc_106=new Scanner(System.in);
		
		QLHS list=new QLHS();
		
		list.nhapDanhSachHS(sc_106);
		
		System.out.print("Nhung hoc sinh sinh nam 1985 va que Thai Nguyen la:");
		list.timKiemThongTin(1985, "Thai Nguyen");
		
		System.out.println("Nhung hoc sinh hoc lop 10A1 la:");
		list.timKiemThongTin("10A1");

		sc_106.close();
	}

}
