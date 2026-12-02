package day19;

import java.util.ArrayList;
import java.util.List;

public class EnumCoffeeMain {

	public static void main(String[] args) {
		// 커피 메뉴(가격)을 enum 클래스를 완성.
		// 주문 클래스 커피에 대한 메뉴, 수량, 가격 => 출력 (Order Class)

		List<Order> orderList = new ArrayList<>();
		
		// 메뉴 추가 => 출력
		// 총금액 출력
		
		orderList.add(new Order(Coffee.AMERICANO, 2));
		orderList.add(new Order(Coffee.CAPPUCCINO, 2));
		orderList.add(new Order(Coffee.LATTE, 2));
		orderList.add(new Order(Coffee.MOCHA, 2));
		
		orderList.stream().forEach(System.out::println);
		
		int total = orderList.stream()
				.mapToInt(Order::getTotalPrice)
				.sum();
		System.out.println("총금액 :" + total + "원");
		
	}

}

class Order {
	private Coffee coffee;
	private int count;
	
	public Order(Coffee coffee, int count) {
		this.coffee = coffee;
		this.count = count;
	}
	
	// 가격 계산 메서드
	public int getTotalPrice() {
		return coffee.getPrice() * count;
	}

	public Coffee getCoffee() {
		return coffee;
	}

	public void setCoffee(Coffee coffee) {
		this.coffee = coffee;
	}

	public int getCount() {
		return count;
	}

	public void setCount(int count) {
		this.count = count;
	}

	@Override
	public String toString() {
		return coffee + " * " + count + "=>" + getTotalPrice();
	}
}
