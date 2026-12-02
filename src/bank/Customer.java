package bank;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Objects;

public class Customer {
	// 개인의 계좌정보
	//은행명, 예금주, 계좌번호, 잔액
	private String bankName;
	private String name;
	private String accountNumber;
	private int balance;
	
	public Customer() {}
	
	public Customer(String accountNumber) {
		this.accountNumber = accountNumber;
	}
	
	public Customer(String bankName, String name, String accountNumber, int balance) {
		this.bankName = bankName;
		this.name = name;
		this.accountNumber = accountNumber;
		this.balance = balance;
		loadFromFile(); // 기존 통장 파일이 있으면 잔액 설정
	}
	// 파일 설정
	public String getFileName() {
		return name+"_"+bankName+"_"+accountNumber+".txt";
	}
	
	// 거래내역 기록
	public void saveTransaction(String action, int amount) {
		// action : 입금, 출금, 송금   amount : 금액
		// 입금 : 1000원, 현재 잔액 = 51000원
		try {
			FileWriter fw = new FileWriter(getFileName(), true);
			
			fw.write(action+" : "+amount+"원, 현재 잔액 = "+balance+"원 \r\n");
			
			fw.close();
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	
	// 잔액 불러오기 (마지막 거래내역의 잔액)
	public void loadFromFile() {
		File file = new File(getFileName());
		if(!file.exists()) return;
		
		try {
			BufferedReader br = new BufferedReader(new FileReader(file));
			String line = null;
			String lastLine= null;
			while((line = br.readLine())!= null) {
//				line = br.readLine();
//				if(line == null) {
//					break;
//				}
				lastLine = line;
			}
			
			if(lastLine != null && lastLine.contains("현재 잔액 = ")) {
				String[] parts = lastLine.split("현재 잔액 = ");
				balance = Integer.parseInt(parts[1].replace("원", "").trim());
			}
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	
	public void deposit(int amount) {
		// 개인별 입금
		balance += amount;
		System.out.println(amount+"원 입금완료. 현재잔액 : "+ balance);
		saveTransaction("입금", amount);
	}
	
	public void withdraw(int amount) {
		// 개인별 출금
		if(balance >= amount) {
			balance -= amount;
			System.out.println(amount+"원 출금완료. 현재잔액 : "+ balance);
			saveTransaction("출금", amount);
		}else {
			System.out.println("잔액부족! 출금실패");
		}
	}
	
	public void transfer(Customer to, int amount) {
		// to : 받는 사람 / amount : 금액
		if(balance >= amount) {
			balance -= amount; // 내계좌
			to.balance += amount; // 받는 사람 계좌
			
			System.out.println(to.name+"님께 "+amount+"원 송금완료. 현재잔액 : "+ balance);
			
			saveTransaction("송금 → "+to.name, amount); // 내 통장에서 적기
			to.saveTransaction("송금 ← "+name, amount); // 받는 사람 통장에 적기
			
		}else {
			System.out.println("잔액부족! 출금실패");
		}
	}

	public void showAccountInfo() {
		// 내 통장 내역 가져오기
		System.out.println("은행명 : "+bankName);
		System.out.println("계좌번호 : "+ accountNumber + " / 이름 : "+name);
		System.out.println("--거래내역--");
		try {
			BufferedReader br = new BufferedReader(new FileReader(getFileName()));
			String line = null;
			while((line = br.readLine()) != null) {
				System.out.println(" - " + line);
			}
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		
	}

	public String getBankName() {
		return bankName;
	}
	public void setBankName(String bankName) {
		this.bankName = bankName;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}
	public int getBalance() {
		return balance;
	}
	public void setBalance(int balance) {
		this.balance = balance;
	}
	@Override
	public String toString() {
		return "[bankName=" + bankName + ", name=" + name + ", accountNumber=" + accountNumber + ", balance="
				+ balance + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(accountNumber);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Customer other = (Customer) obj;
		return Objects.equals(accountNumber, other.accountNumber);
	}

}