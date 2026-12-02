package day19;

import java.util.Arrays;

enum Company {
	SK, LG, KT, 알뜰폰 
}

public class Enum01 {
	

	public static void main(String[] args) {
		// enum(Emnumeration) : 열거형
		/* 프로그램에서 서로 관련있는 상수들의 집합을 나타내는 객체
		 * 코드의 가독성을 높이고 , 안정성을 높이기 위해 사용
		 * - 특정 값을 명명된 형태로 정의하여 해당 값만 사용할 수 있게 변수를 제한
		 */
		
		Enum01 e = new Enum01();
		e.testCompany(Company.SK);
		e.testCompany(Company.KT);
		
		// values() : 상수 값을 배열로 리턴
		Company[] com = Company.values();
		System.out.println(Arrays.toString(com));
		
		// ordinal() : 상수값의 위치를 리턴 (index)
		int i = Company.SK.ordinal();
		System.out.println(i);
		
		// compareTo() : 열거값 순으로 순서가 앞에 있는지 뒤에 있는지 확인할 때
		Company c1 = Company.SK; // Company 객체로 반환이 됨
		Company c2 = Company.KT;
		
		System.out.println(c1.compareTo(c2));
		
	}
	
	public void testCompany(Company company) {
		switch(company) {
		case SK: System.out.println("통신사 : " + company + "혜택 : 1개월 무료 넷플릭스 사용권"); break;
		case LG: System.out.println("통신사 : " + company + "혜택 : 1개월 무료 넷플릭스 사용권"); break;
		case KT: System.out.println("통신사 : " + company + "혜택 : 1개월 무료 넷플릭스 사용권"); break;
		case 알뜰폰: System.out.println("통신사 : " + company); break;
		// default는 없다.
		}
	}

}
