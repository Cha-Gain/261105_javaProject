package bicycle;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Rent {
	private static int COUNT;
	private int rentNo;
	private Bicycle bicycle;
	private LocalDateTime startTime;
	private LocalDateTime endTime;
	private int totalPrice;
	
	public Rent() {}
	
	public Rent(Bicycle bicycle) {
		this.rentNo = ++COUNT;
		this.bicycle = bicycle;
	}
	
	public void startTime() {
		this.startTime = LocalDateTime.now();
	}
	
	public void endTime() {
		this.endTime = LocalDateTime.now();
	}
	
	// 출력메서드
	// 대여 :  / 반납 :  => 시간 시간분 => 요금(기본 + 추가)
	public void printUse() {
		System.out.println("대여시간" + startTime);
		System.out.println("반납시간" + endTime);
		
		 int time = (int)ChronoUnit.SECONDS.between(startTime, endTime);
			
		 System.out.println(time);
		 
		 if(time > 7) {
			 	int over = (time-6) / 1; // 경과시간 계산
			 	int extraTotal = over * bicycle.getExtraCharge();
			 	
			 	
				totalPrice = bicycle.getPrice() + extraTotal;
				
				System.out.println("이용시간은 " + time 
						+"분 입니다. 추가시간은 " + over + "분 입니다. \n" 
						+ "기본요금" + bicycle.getPrice() + "원 \n"
						+ "추가요금" + bicycle.getExtraCharge() + "원"+ " * " + over + " = " + extraTotal + "원 입니다.\n 총 요금은 "
						+ totalPrice + "원 입니다"
						);
				
				this.bicycle.setExtraCharge(extraTotal);
				return;
		 } 
		System.out.println("이용시간" + time +"분 입니다. 총 요금은" + bicycle.getPrice() + "원 입니다");
 	}

	public int getRentNo() {
		return rentNo;
	}

	public void setRentNo(int rentNo) {
		this.rentNo = rentNo;
	}

	public Bicycle getBicycle() {
		return bicycle;
	}

	public void setBicycle(Bicycle bicycle) {
		this.bicycle = bicycle;
	}

	public LocalDateTime getStartTime() {
		return startTime;
	}

	public void setStartTime(LocalDateTime startTime) {
		this.startTime = startTime;
	}

	public LocalDateTime getEndTime() {
		return endTime;
	}

	public void setEndTime(LocalDateTime endTime) {
		this.endTime = endTime;
	}

	public int getTotalPrice() {
		return totalPrice;
	}

	public void setTotalPrice(int totalPrice) {
		this.totalPrice = totalPrice;
	}


	@Override
	public String toString() {
		return "No." + rentNo + bicycle + " 시작시간 :" + startTime + " 반납시간:" + endTime
				+ " 총금액:" + totalPrice;
	}

	@Override
	public int hashCode() {
		return Objects.hash(bicycle);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Rent other = (Rent) obj;
		return Objects.equals(bicycle, other.bicycle);
	}
	
	
}
