package day20;

public class Thread02 {

	public static void main(String[] args) {
		// Runnable 구현 방법
		System.out.println("main () >" + Thread.currentThread().getName());
		
		MyThread2 th = new MyThread2();
		// interface 구현한 스레드 객체는 Thread 실제 객체가 없어서
		// 실행이 안됨
		// Thread 객체를 만들어서 넣어줘야함.
		Thread t = new Thread(th);
		t.start();
		
		// t 스레드에서 실행된 결과에 따라 t2 객체의 값에 반영
		// join() : 스레드가 실행을 마칠때까지 다른 스레드를 대기 상태로 만듬
		
		// sleep() : 일정시간동안 스레드를 중지하고 대기 상태로 만듬
		
		try {
			t.join();
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		Thread t2 = new Thread(new MyThread2());
		t2.start();
		try {
			t2.join();
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		
		System.out.println("main end!!");

	}

}

class MyThread2 implements Runnable {

	@Override
	public void run() {
		// TODO Auto-generated method stub
		for(int i=0; i<=20; i++) {
			System.out.println(i+ ". thread >" + Thread.currentThread().getName());
		}
	}
	
}
