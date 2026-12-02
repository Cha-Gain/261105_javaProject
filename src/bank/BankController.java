package bank;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BankController {
	// 전체 구성 처리
	// bank => List<Customer> 
	
	private List<Bank> bankList = new ArrayList<>(); // 전체 계좌
	private Customer myBank;  // 내 계좌 저장

	public void addBank() {
		// 은행추가
		bankList.add(new Bank("우리은행"));
		bankList.add(new Bank("신한은행"));
		
	}

	public void addCustomer() {
		// 계좌추가
		// bankList.get(0) = 우리은행 / bankList.get(1) = 신한은행

		bankList.get(0).addCustomer(new Customer("우리은행", "홍길동", "1001",100000));
		bankList.get(0).addCustomer(new Customer("우리은행", "김미선", "1002",200000));
		bankList.get(0).addCustomer(new Customer("우리은행", "이순신", "1003",100000));
		bankList.get(1).addCustomer(new Customer("신한은행", "홍길동", "2001",50000));
		bankList.get(1).addCustomer(new Customer("신한은행", "김미선", "2002",100000));
		bankList.get(1).addCustomer(new Customer("신한은행", "짱구", "2003",6000));
	}

	public void myBank(Scanner scan) {
		// 내 계좌 설정
		System.out.println("--내 계좌 설정--");
				
		Customer c = searchAccount(scan);
		if(c == null) {
			System.out.println("해당 계좌가 존재하지 않습니다.");
			return;
		}
		myBank = c;
		//System.out.println(myBank);
		
	}
	
	public Customer searchAccount(Scanner scan) {
		// 계좌찾기
		System.out.println("은행 > (1.우리은행 2.신한은행)");
		int num = scan.nextInt();
		if(num < 1 || num > 2) {
			System.out.println("은행선택오류!!");
			return null;
		}
		String bank = (num == 1) ? "우리은행" : "신한은행";
		System.out.println("계좌번호 > ");
		String account = scan.next();
		
		Customer c = bankList.get(num-1).findCustomer(account);
		
		return c;
		
	}
	
	public void deposit(Scanner scan) {
		// 입금
		System.out.println("금액>");
		int amount = scan.nextInt();
		// myBank의 입금 메서드 호출 => 처리
		myBank.deposit(amount);
	}
	
	public void withdraw(Scanner scan) {
		// 출금
		System.out.println("현재잔액 : " + myBank.getBalance());
		System.out.println("금액>");
		int amount = scan.nextInt();
		// myBank의 입금 메서드 호출 => 처리
		myBank.withdraw(amount);
	}
	
	public void transfer(Scanner scan) {
		// 송금(이체)
		System.out.println("송금할 계좌번호 / 은행 입력 >");
		Customer to = searchAccount(scan);
		
		if(to == null) {
			System.out.println("계좌가 존재하지 않습니다.");
		}
		
		System.out.println("현재잔액 : " + myBank.getBalance());
		System.out.println("금액>");
		int amount = scan.nextInt();
		myBank.transfer(to, amount);
	}
	
	public void accountPrint() {
		// 내 계좌 내역 확인
		myBank.showAccountInfo();
	}
	
	
}
