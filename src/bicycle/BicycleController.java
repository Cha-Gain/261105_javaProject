package bicycle;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BicycleController {
	private List<Bicycle> bicycleList = new ArrayList<>();
	private List<Rent> rentList = new ArrayList<>();
	
	public BicycleController() {
		bicycleList.add(new Bicycle(1001,1));
		bicycleList.add(new Bicycle(1002,2));
		bicycleList.add(new Bicycle(1003,3));
		bicycleList.add(new Bicycle(1004,3));
		bicycleList.add(new Bicycle(1005,2));
		bicycleList.add(new Bicycle(1006,3));
	}
	
	public String getFileName() {
		return "이용기록_" + LocalDate.now() + ".txt";
	}
	
	public void saveUse(String rent) {
		try {
			FileWriter fw = new FileWriter(getFileName(), true);
			fw.write(rent +"\n");
			
			fw.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	// 요금보기
	public void printPriceList() {
		System.out.println("-----요금표-----");
		System.out.println("1인용 자전거 : 2000원 \n"
				+ "2인용 자전거 : 5000원 \n"
				+ "3인용 자전거 : 10000원");
		System.out.println("10분 초과후 추가요금");
		System.out.println("1인용 자전거 : 500원 \n"
				+ "2인용 자전거 : 1000원 \n"
				+ "3인용 자전거 : 2000원");
		System.out.println("*17세 미만은 대여가 불가능합니다");
	}
	
	
	// 자전거 개수
	public void printbicycleList(boolean yn) {
		for(Bicycle b : bicycleList) {
			if(b.isRentYn() == yn)
			System.out.println(b);
		}
	}
	
	// 대여하기
	// - 대여자, 나이 => 가능여부 확인  
	// - 랜트 가능 자전거 개수
	// - 요금확인
	public void rental(Scanner scan) {
		System.out.println("이름을 입력해주세요");
		String name = scan.next();
		
		System.out.println("나이를 입력해주세요");
		int age = scan.nextInt();
		
		if(age < 17) {
			System.out.println("17세 미만은 대여가 불가능합니다");
			return;
		}
		
		System.out.println("---대여 가능한 자전거 목록---");
		printbicycleList(false);
		
		System.out.println("대여할 자전거 번호를 입력하세요");
		int num = scan.nextInt();
		
		int index = bicycleList.indexOf(new Bicycle(num));
		
		if(index == -1) {
			System.out.println("없는 번호입니다 다시 확인해주세요");
			return;
		}
		
		bicycleList.get(index).setRentYn(true);
		
		Rent r = new Rent(bicycleList.get(index));
		r.startTime();
		rentList.add(r);

		System.out.println("대여를 완료했습니다");
	}
	
	
	// 반납
	public void back(Scanner scan) {
		System.out.println("---반납 가능한 자전거 목록---");
		printbicycleList(true);
		
		
		System.out.println("반납할 자전거 번호를 입력하세요");
		int num = scan.nextInt();
		
		int index = bicycleList.indexOf(new Bicycle(num));
		
		if(index == -1) {
			System.out.println("없는 번호입니다 다시 확인해주세요");
			return;
		}
		
		bicycleList.get(index).setRentYn(false);
		
		int rIndex = rentList.indexOf(new Rent(bicycleList.get(index)));
		
		rentList.get(rIndex).endTime();
		
		rentList.get(rIndex).printUse();
		
		saveUse(rentList.get(rIndex).toString());
		
		System.out.println("반납을 완료했습니다");
	}
	
	// 일자별 통계
	public void statistics(Scanner scan) {
		System.out.println("이용내역 일자를 입력해주세요 (yyyy/MM/dd 형식)");
		String date = scan.next();

		try {
			for(Rent r : rentList) {
				String rDate = r.getStartTime().getYear() + "/"
						+ r.getStartTime().getMonthValue() + "/"
						+ String.format("%02d", r.getStartTime().getDayOfMonth());
				if(date.trim().equals(rDate) && r.getEndTime() != null) {
					System.out.println(r);
				}
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
	
	public void ranking() {
		File file = new File(getFileName());
		if(!file.exists()) return;
		
		try {
			BufferedReader br = new BufferedReader(new FileReader(file));
			String line = null;
			String lastLine= null;
			
			List<Integer> rList = new ArrayList<>();
			rList.add(0);
			rList.add(0);
			rList.add(0);
			int count1 = 0;
			int count2 = 0;
			int count3 = 0;

			while((line = br.readLine())!= null) {
				lastLine = line;
				if(lastLine.contains("1인용")) {
					count1++;
					rList.set(0, count1);
				}else if(lastLine.contains("2인용")) {
					count2++;
					rList.set(1, count2);
				} else {
					count3++;
					rList.set(2, count3);
				}
			}
			
			System.out.println("1인용 대여수량:" + rList.get(0));
			System.out.println("2인용 대여수량:" + rList.get(1));
			System.out.println("3인용 대여수량:" + rList.get(2));
			
			List<Integer> rankList = new ArrayList<>();
			rankList.add(0);
			rankList.add(0);
			rankList.add(0);

			for(int i=0; i<rankList.size(); i++) {
				// 순위
				int r = 1; 
				
				for(int j=0; j<rankList.size(); j++) {
					if(rankList.get(i) < rankList.get(j)) {
						r++;
					}
				}
				
				rankList.set(i,r);
				
			}
			
		System.out.println("----- 순위 -------");
		 System.out.println("1인용 순위" + rankList.get(0));
		 System.out.println("2인용 순위" + rankList.get(1));
		 System.out.println("3인용 순위" + rankList.get(2));
		 
			
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public List<Bicycle> getBicycleList() {
		return bicycleList;
	}

	public void setBicycleList(List<Bicycle> bicycleList) {
		this.bicycleList = bicycleList;
	}

	public List<Rent> getRentList() {
		return rentList;
	}

	public void setRentList(List<Rent> rentList) {
		this.rentList = rentList;
	}

	@Override
	public String toString() {
		return "BicycleController [bicycleList=" + bicycleList + ", rentList=" + rentList + "]";
	}

}
