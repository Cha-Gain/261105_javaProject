package bicycle;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Bicycle {
	private int bicycleNo;
	private int seats;
	private int price;
	private int extraCharge;
	private boolean rentYn; // 대여 여부 boolean

	public Bicycle() {}
	
	public Bicycle(int bicycleNo) {
		this.bicycleNo = bicycleNo;
	}
	
	public boolean isRentYn() {
		return rentYn;
	}

	public void setRentYn(boolean rentYn) {
		this.rentYn = rentYn;
	}

	public Bicycle(int bicycleNo, int seats) {
		this.bicycleNo = bicycleNo;
		this.seats = seats;
		priceCalc();
		extraCalc();
	}
	
	public void priceCalc() {
		if(this.seats == 1) {
			this.price = 2000;
		} if(this.seats == 2) {
			this.price = 5000;
		} else {
			this.price = 10000;
		}
	}
	
 	public void extraCalc() {
		if(this.seats == 1) {
			this.extraCharge = 500;
		} if(this.seats == 2) {
			this.extraCharge = 1000;
		} else {
			this.extraCharge = 2000;
		}
	}

	public int getBicycleNo() {
		return bicycleNo;
	}

	public void setBicycleNo(int bicycleNo) {
		this.bicycleNo = bicycleNo;
	}

	public int getSeats() {
		return seats;
	}

	public void setSeats(int seats) {
		this.seats = seats;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public int getExtraCharge() {
		return extraCharge;
	}

	public void setExtraCharge(int extraCharge) {
		this.extraCharge = extraCharge;
	}

	@Override
	public String toString() {
		return " 자전거번호:" + bicycleNo + ", " + seats + "인용, 이용금액:" + price + ", 추가금액:"
				+ extraCharge + "원";
	}

	@Override
	public int hashCode() {
		return Objects.hash(Integer.valueOf(bicycleNo));
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Bicycle other = (Bicycle) obj;
		return bicycleNo == other.bicycleNo;
	}
}
