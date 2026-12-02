package bicycle;

import java.util.Scanner;

public class BicycleMain {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		BicycleController bc = new BicycleController();
		
		int menu=0;
		do {
			System.out.println("--------자전거 대여소---------");
			System.out.println("1.요금표보기 | 2.대여하기 | 3.반납하기 | 4.대여내역보기 | 5.인기순위보기 | 6.종료");
			System.out.println("선택>");

			try {
				menu = scan.nextInt();
				
				switch(menu) {
				case 1: bc.printPriceList(); break;
				case 2: bc.rental(scan); break;
				case 3: bc.back(scan); break;
				case 4: bc.statistics(scan); break;
				case 5: bc.ranking(); break;
				case 6: System.out.println("종료합니다"); break;
				}
			} catch (Exception e) {
				System.out.println("다시 입력해주세요");
				//System.out.println(e.getMessage());
				scan.nextLine();
			}
		} while(menu != 6);
		
		scan.close();

	}

}
