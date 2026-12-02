package word;

import java.util.InputMismatchException;
import java.util.Scanner;

public class WordMain {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		
		WordController wc = new WordController();
		
		int menu = 0;
		do {
			System.out.println("1.단어등록|2.단어검색|3.단어수정|4.전체단어출력|5.단어삭제|6.파일로 내보내기|7.종료");
			System.out.println("선택>");
			try {
				menu = scan.nextInt();
				
				switch(menu) {
				case 1: wc.insertWord(scan); break;
				case 2: wc.searchWord(scan); break;
				case 3: wc.modifyWord(scan); break;
				case 4: wc.printWord(); break;
				case 5: wc.removeWord(scan); break;
				case 6: wc.makeFile(); break;
				case 7: System.out.println("종료"); break;
				default: System.out.println("잘못된 메뉴"); break;
				}
				
			} catch (InputMismatchException e) {
				// TODO: handle exception
				System.out.println("입력값이 잘못되었습니다.");
				scan.nextLine(); // 입력버퍼 지우기
			}catch (Exception e) {
				System.out.println("다시입력해주세요.");
				scan.nextLine();
			}	
			
		}while(menu != 7);
		
		scan.close();
	}

}
